package com.prismui.sample

import android.content.Context
import android.content.SharedPreferences
import android.os.Build
import androidx.compose.runtime.Stable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.setValue
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.prismui.Brightness
import com.prismui.ColorScheme
import com.prismui.ColorStyle
import com.prismui.LiquidGlassQuality
import com.prismui.ThemeMode
import com.prismui.seededColorScheme
import com.prismui.toPureBlack

/** FlClash's LiquidGlassMode. */
enum class LiquidGlassMode { None, Standard, Ultra }

/** How the main pages switch: across, as a pager, or in place, fading. */
enum class TabAnimation { Slide, Fade }

/** FlClash's defaults (lib/common/constant.dart). */
const val DEFAULT_PRIMARY_COLOR = 0xFF007AFF.toInt()
val defaultPrimaryColors = listOf(
    DEFAULT_PRIMARY_COLOR,
    0xFFCB30E0.toInt(), 0xFFFF2D55.toInt(), 0xFFFF383C.toInt(), 0xFFFF8D28.toInt(),
    0xFFFFCC00.toInt(), 0xFF34C759.toInt(), 0xFF8E8E93.toInt(),
)
const val MIN_TEXT_SCALE = 0.8f
const val MAX_TEXT_SCALE = 1.4f

/**
 * Every option of FlClash's theme page, and the sample's own, kept in
 * shared preferences. Reads are snapshot state, so the app restyles at once.
 */
@Stable
class SampleSettings(private val prefs: SharedPreferences) {
    var themeMode by pref(ThemeMode.System, { ThemeMode.valueOf(it) }, { it.name })
    var pureBlack by pref(false, { it.toBoolean() }, { it.toString() })

    /** Null follows the system's accent color. */
    var primaryColor by pref<Int?>(DEFAULT_PRIMARY_COLOR, { it.toIntOrNull() }, { it?.toString() ?: "" })
    var primaryColors by pref(defaultPrimaryColors, { s -> s.split(',').mapNotNull { it.toIntOrNull() } }, { it.joinToString(",") })
    var colorStyle by pref(ColorStyle.Vivid, { ColorStyle.valueOf(it) }, { it.name })
    var floatingBar by pref(true, { it.toBoolean() }, { it.toString() })
    var tabAnimation by pref(TabAnimation.Slide, { TabAnimation.valueOf(it) }, { it.name })
    var liquidGlass by pref(LiquidGlassMode.None, { LiquidGlassMode.valueOf(it) }, { it.name })

    /** Null is the platform's own family. */
    var fontFamily by pref<String?>(null, { it.ifEmpty { null } }, { it ?: "" })
    var textScaleEnabled by pref(false, { it.toBoolean() }, { it.toString() })
    var textScale by pref(1f, { it.toFloat() }, { it.toString() })

    val liquidGlassQuality: LiquidGlassQuality?
        get() = when (liquidGlass) {
            LiquidGlassMode.None -> null
            LiquidGlassMode.Standard -> LiquidGlassQuality.Standard
            LiquidGlassMode.Ultra -> LiquidGlassQuality.Ultra
        }

    val isDefaultColors: Boolean
        get() = primaryColor == DEFAULT_PRIMARY_COLOR && primaryColors == defaultPrimaryColors && colorStyle == ColorStyle.Vivid

    fun resetColors() {
        primaryColors = defaultPrimaryColors
        primaryColor = DEFAULT_PRIMARY_COLOR
        colorStyle = ColorStyle.Vivid
    }

    private fun <T> pref(default: T, read: (String) -> T?, write: (T) -> String) = Pref(default, read, write)

    private inner class Pref<T>(default: T, read: (String) -> T?, private val write: (T) -> String) {
        private var key: String? = null
        private val state = mutableStateOf(default)
        private val reader = read
        private var loaded = false

        operator fun getValue(owner: Any?, property: kotlin.reflect.KProperty<*>): T {
            if (!loaded) {
                loaded = true
                key = property.name
                prefs.getString(property.name, null)?.let { s -> runCatching { reader(s) }.getOrNull()?.let { state.value = it } }
            }
            return state.value
        }

        operator fun setValue(owner: Any?, property: kotlin.reflect.KProperty<*>, value: T) {
            loaded = true
            state.value = value
            prefs.edit().putString(property.name, write(value)).apply()
        }
    }

    companion object {
        fun of(context: Context) = SampleSettings(context.getSharedPreferences("sample_settings", Context.MODE_PRIVATE))
    }
}

/** The system's accent color, which "follow system" seeds from (Android 12+), else the default blue. */
fun systemSeedOf(context: Context): Color =
    if (Build.VERSION.SDK_INT >= 31) Color(context.getColor(android.R.color.system_accent1_500))
    else Color(DEFAULT_PRIMARY_COLOR)

/** FlClash's genColorScheme: the seed (or the system's), the style, and pure black for a dark scheme. */
fun SampleSettings.colorSchemeOf(
    brightness: Brightness,
    systemSeed: Color,
    color: Color? = null,
    pureBlack: Boolean? = null,
): ColorScheme {
    val seed = color ?: primaryColor?.let { Color(it) } ?: systemSeed
    return cachedScheme(seed.toArgb(), brightness, colorStyle, pureBlack ?: this.pureBlack)
}

private val schemes = LinkedHashMap<String, ColorScheme>()

private fun cachedScheme(seed: Int, brightness: Brightness, style: ColorStyle, pureBlack: Boolean): ColorScheme {
    val key = "$seed/$brightness/$style/$pureBlack"
    schemes[key]?.let { return it }
    val s = seededColorScheme(Color(seed), brightness, style).toPureBlack(pureBlack)
    schemes[key] = s
    if (schemes.size > 24) schemes.remove(schemes.keys.first())
    return s
}

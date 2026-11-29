package com.prismui.sample

import android.graphics.Typeface
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.runtime.remember
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalContext
import androidx.compose.ui.text.font.FontFamily
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.prismui.Brightness
import com.prismui.PrismApp
import com.prismui.ThemeData
import com.prismui.UiLocalizations
import com.prismui.ViewScope
import com.prismui.elevated
import java.io.File

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        val settings = SampleSettings.of(applicationContext)
        setContent { SampleApp(settings) }
    }
}

object SampleStrings : UiLocalizations {
    override val back = "Back"
    override val cancel = "Cancel"
    override val clearSearch = "Clear search"
    override val close = "Close"
    override val copy = "Copy"
    override val cut = "Cut"
    override val dialog = "Dialog"
    override val hidePassword = "Hide password"
    override val more = "More"
    override val noSearchResults = "No results"
    override val paste = "Paste"
    override val reset = "Reset"
    override val select = "Select"
    override val search = "Search"
    override val selectAll = "Select all"
    override val showLess = "Show less"
    override val showMore = "Show more"
    override val showPassword = "Show password"
    override val sort = "Sort"
    override val submit = "Submit"
}

val LocalSettings = compositionLocalOf<SampleSettings> { error("No settings") }

/** The system accent "follow system" seeds from. */
val LocalSystemSeed = compositionLocalOf { androidx.compose.ui.graphics.Color(DEFAULT_PRIMARY_COLOR) }

/** A named family of /system/etc/fonts.xml, as FlClash lists them; null is the platform's own. */
fun fontFamilyOf(name: String?): FontFamily? = name?.let { FontFamily(Typeface.create(it, Typeface.NORMAL)) }

/** The named families of /system/etc/fonts.xml, sorted; an unnamed family is a fallback and cannot be picked. */
fun systemFontFamilies(): List<String> = runCatching {
    val xml = File("/system/etc/fonts.xml").readText()
    Regex("""<family\s[^>]*?\bname="([^"]+)"""").findAll(xml).map { it.groupValues[1] }.distinct().sorted().toList()
}.getOrDefault(emptyList())

@Composable
fun SampleApp(settings: SampleSettings) {
    val context = LocalContext.current
    val systemSeed = remember { systemSeedOf(context) }
    val font = remember(settings.fontFamily) { fontFamilyOf(settings.fontFamily) }
    fun themeOf(brightness: Brightness): ThemeData {
        val scheme = settings.colorSchemeOf(brightness, systemSeed)
        return ThemeData(
            colorScheme = scheme,
            fontFamily = font,
            elevatedColorScheme = if (brightness == Brightness.Dark) scheme.elevated else null,
        )
    }
    CompositionLocalProvider(LocalSettings provides settings, LocalSystemSeed provides systemSeed) {
        PrismApp(
            home = { MainScreen() },
            theme = themeOf(Brightness.Light),
            darkTheme = themeOf(Brightness.Dark),
            themeMode = settings.themeMode,
            localizations = SampleStrings,
            textScale = if (settings.textScaleEnabled) settings.textScale else null,
            minTextScale = MIN_TEXT_SCALE,
            maxTextScale = MAX_TEXT_SCALE,
            liquidGlass = settings.liquidGlassQuality,
            builder = { content ->
                val conf = LocalConfiguration.current
                ViewScope(DpSize(conf.screenWidthDp.dp, conf.screenHeightDp.dp), conf.screenWidthDp < 600, content = content)
            },
        )
    }
}

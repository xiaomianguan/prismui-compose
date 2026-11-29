package com.prismui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import com.prismui.hct.DynamicColor
import com.prismui.hct.DynamicScheme
import com.prismui.hct.Hct
import com.prismui.hct.MaterialDynamicColors
import com.prismui.hct.TonalPalette
import com.prismui.hct.Variant
import kotlin.math.min

enum class ColorStyle {
    Vivid, Tinted, Soft, Monochrome;

    internal val variant: Variant
        get() = when (this) {
            Vivid, Tinted -> Variant.Content
            Soft -> Variant.TonalSpot
            Monochrome -> Variant.Monochrome
        }
}

private const val SURFACE_CHROMA = 3.0
private const val PAPER_CHROMA = 1.5
private const val TINT_DIVISOR = 6.0
private const val MAX_TINT_CHROMA = 10.0
private const val PRIMARY_CONTAINER_CHROMA = 48.0
private const val STATUS_CONTAINER_CHROMA = 16.0
private const val DARK_ON_SURFACE_TONE = 97
private const val DARK_CARD_TONE = 15.0
private const val DARK_BLOCK_TONE = 21.0
private const val DARK_INSET_TONE = 27.0
private const val MIN_ACCENT_TONE = 35.0
private const val MAX_ACCENT_TONE = 60.0
private const val DARK_ACCENT_LIFT = 3.0
private const val MIN_DARK_ACCENT_TONE = 50.0
private const val MAX_DARK_ACCENT_TONE = 75.0

internal fun argbColor(argb: Int) = Color(argb)

fun seededColorScheme(
    seedColor: Color,
    brightness: Brightness,
    style: ColorStyle = ColorStyle.Vivid,
): ColorScheme {
    val dark = brightness == Brightness.Dark
    val source = Hct.fromInt(seedColor.toArgb())
    val scheme = dynamicScheme(source, dark, style)
    val primary = scheme.primaryPalette
    val container = TonalPalette.of(primary.hue, min(primary.chroma, PRIMARY_CONTAINER_CHROMA))
    val tint = if (style == ColorStyle.Tinted) min(source.chroma / TINT_DIVISOR, MAX_TINT_CHROMA) else null

    fun neutral(role: DynamicColor, maxChroma: Double, darkTone: Double? = null): Color {
        val palette = role.palette(scheme)
        return Color(
            Hct.from(
                palette.hue,
                tint ?: min(palette.chroma, maxChroma),
                (if (dark) darkTone else null) ?: role.getTone(scheme),
            ).toInt(),
        )
    }

    fun role(color: DynamicColor) = Color(color.getArgb(scheme))

    val paperChroma = if (dark) SURFACE_CHROMA else PAPER_CHROMA
    val accent = when (style) {
        ColorStyle.Vivid, ColorStyle.Tinted -> accent(seedColor, source, dark)
        ColorStyle.Soft, ColorStyle.Monochrome -> null
    }
    val m = MaterialDynamicColors
    val primaryColor = accent?.first ?: role(m.primary)
    return ColorScheme(
        brightness = brightness,
        primary = primaryColor,
        onPrimary = accent?.second ?: role(m.onPrimary),
        surfaceTint = primaryColor,
        primaryContainer = Color(container.get(if (dark) 30 else 90)),
        onPrimaryContainer = Color(container.get(if (dark) 90 else 30)),
        primaryFixed = role(m.primaryFixed),
        primaryFixedDim = role(m.primaryFixedDim),
        onPrimaryFixed = role(m.onPrimaryFixed),
        onPrimaryFixedVariant = role(m.onPrimaryFixedVariant),
        secondary = role(m.secondary),
        onSecondary = role(m.onSecondary),
        secondaryContainer = role(m.secondaryContainer),
        onSecondaryContainer = role(m.onSecondaryContainer),
        secondaryFixed = role(m.secondaryFixed),
        secondaryFixedDim = role(m.secondaryFixedDim),
        onSecondaryFixed = role(m.onSecondaryFixed),
        onSecondaryFixedVariant = role(m.onSecondaryFixedVariant),
        tertiary = role(m.tertiary),
        onTertiary = role(m.onTertiary),
        tertiaryContainer = role(m.tertiaryContainer),
        onTertiaryContainer = role(m.onTertiaryContainer),
        tertiaryFixed = role(m.tertiaryFixed),
        tertiaryFixedDim = role(m.tertiaryFixedDim),
        onTertiaryFixed = role(m.onTertiaryFixed),
        onTertiaryFixedVariant = role(m.onTertiaryFixedVariant),
        error = role(m.error),
        onError = role(m.onError),
        errorContainer = role(m.errorContainer),
        onErrorContainer = role(m.onErrorContainer),
        outline = role(m.outline),
        onSurface = if (dark) Color(m.onSurface.palette(scheme).get(DARK_ON_SURFACE_TONE)) else role(m.onSurface),
        onSurfaceVariant = role(m.onSurfaceVariant),
        inverseSurface = role(m.inverseSurface),
        onInverseSurface = role(m.inverseOnSurface),
        inversePrimary = role(m.inversePrimary),
        shadow = role(m.shadow),
        scrim = role(m.scrim),
        surface = neutral(m.surface, paperChroma),
        surfaceBright = neutral(m.surfaceBright, paperChroma),
        surfaceDim = neutral(m.surfaceDim, SURFACE_CHROMA),
        surfaceContainerLowest = neutral(m.surfaceContainerLowest, SURFACE_CHROMA),
        surfaceContainerLow = neutral(m.surfaceContainerLow, SURFACE_CHROMA),
        surfaceContainer = neutral(m.surfaceContainer, SURFACE_CHROMA, DARK_CARD_TONE),
        surfaceContainerHigh = neutral(m.surfaceContainerHigh, SURFACE_CHROMA, DARK_BLOCK_TONE),
        surfaceContainerHighest = neutral(m.surfaceContainerHighest, SURFACE_CHROMA, DARK_INSET_TONE),
        outlineVariant = neutral(m.outlineVariant, 4.0),
    )
}

private fun accent(seedColor: Color, seed: Hct, dark: Boolean): Pair<Color, Color> {
    val tone = if (dark) {
        (seed.tone + DARK_ACCENT_LIFT).coerceIn(MIN_DARK_ACCENT_TONE, MAX_DARK_ACCENT_TONE)
    } else {
        seed.tone.coerceIn(MIN_ACCENT_TONE, MAX_ACCENT_TONE)
    }
    val primary = if (tone == seed.tone) seedColor else Color(Hct.from(seed.hue, seed.chroma, tone).toInt())
    val onPrimary = if (tone <= MAX_ACCENT_TONE) Colors.White
    else Color(TonalPalette.of(seed.hue, seed.chroma).get(10))
    return primary to onPrimary
}

private var lastScheme: DynamicScheme? = null

// Palettes do not depend on brightness, so a seed's second scheme takes the
// first one's rather than running the content variant's analysis again.
@Synchronized
private fun dynamicScheme(source: Hct, dark: Boolean, style: ColorStyle): DynamicScheme {
    val last = lastScheme
    val scheme = if (last != null && last.sourceColorArgb == source.toInt() && last.variant == style.variant) {
        DynamicScheme(
            sourceColorHct = source,
            variant = last.variant,
            isDark = dark,
            primaryPalette = last.primaryPalette,
            secondaryPalette = last.secondaryPalette,
            tertiaryPalette = last.tertiaryPalette,
            neutralPalette = last.neutralPalette,
            neutralVariantPalette = last.neutralVariantPalette,
        )
    } else {
        when (style) {
            ColorStyle.Vivid, ColorStyle.Tinted -> DynamicScheme.content(source, dark)
            ColorStyle.Soft -> DynamicScheme.tonalSpot(source, dark)
            ColorStyle.Monochrome -> DynamicScheme.monochrome(source, dark)
        }
    }
    lastScheme = scheme
    return scheme
}

private val successPalette by lazy { TonalPalette.fromHct(Hct.fromInt(0xFF4CAF50.toInt())) }
private val warningPalette by lazy { TonalPalette.fromHct(Hct.fromInt(0xFFFF9800.toInt())) }
private fun containerOf(p: TonalPalette) = TonalPalette.of(p.hue, min(p.chroma, STATUS_CONTAINER_CHROMA))
private val successContainerPalette by lazy { containerOf(successPalette) }
private val warningContainerPalette by lazy { containerOf(warningPalette) }

object Colors {
    val Transparent = Color(0x00000000)
    val Black = Color(0xFF000000)
    val Black54 = Color(0x8A000000)
    val White = Color(0xFFFFFFFF)
}

/** Flutter's `Color.withValues(alpha:)`. */
fun Color.withAlpha(alpha: Float): Color = copy(alpha = alpha)

val Color.opacity80 get() = withAlpha(0.8f)
val Color.opacity60 get() = withAlpha(0.6f)
val Color.opacity50 get() = withAlpha(0.5f)
val Color.opacity38 get() = withAlpha(0.38f)
val Color.opacity30 get() = withAlpha(0.3f)
val Color.opacity15 get() = withAlpha(0.15f)
val Color.opacity12 get() = withAlpha(0.12f)
val Color.opacity10 get() = withAlpha(0.1f)
val Color.opacity0 get() = withAlpha(0f)

val Color.tone: Double get() = Hct.fromInt(toArgb()).tone

fun Color.shiftTone(delta: Double): Color {
    val hct = Hct.fromInt(toArgb())
    return Color(Hct.from(hct.hue, hct.chroma, (hct.tone + delta).coerceIn(0.0, 100.0)).toInt())
}

val Color.hex: String
    get() {
        val v = toArgb()
        return "#%02X%02X%02X".format((v shr 16) and 0xFF, (v shr 8) and 0xFF, v and 0xFF)
    }

/** Flutter's `Color.computeLuminance`. */
fun Color.computeLuminance(): Double {
    fun lin(c: Float): Double = if (c <= 0.03928f) c / 12.92 else Math.pow((c + 0.055) / 1.055, 2.4)
    return 0.2126 * lin(red) + 0.7152 * lin(green) + 0.0722 * lin(blue)
}

fun ColorScheme.toPureBlack(isPureBlack: Boolean): ColorScheme {
    if (!isPureBlack || brightness != Brightness.Dark) return this
    val shift = surface.tone
    fun lower(c: Color) = c.shiftTone(-shift)
    return copy(
        surface = Colors.Black,
        surfaceDim = Colors.Black,
        surfaceContainerLowest = Colors.Black,
        surfaceContainerLow = lower(surfaceContainerLow),
        surfaceContainer = lower(surfaceContainer),
        surfaceContainerHigh = lower(surfaceContainerHigh),
        surfaceContainerHighest = lower(surfaceContainerHighest),
        surfaceBright = lower(surfaceBright),
    )
}

/** How far iOS 27 dims behind a sheet, as far as behind an alert. */
val ColorScheme.modalScrim: Color get() = alertScrim

/** How far iOS 27 dims behind an alert. */
val ColorScheme.alertScrim: Color get() = scrim.withAlpha(if (brightness == Brightness.Dark) 0.48f else 0.2f)

/** iOS 27's systemRed, which an alert's destructive action takes. */
val ColorScheme.destructive: Color
    get() = Color(if (brightness == Brightness.Dark) 0xFFFF4245 else 0xFFFF383C)

private fun ColorScheme.toneOf(p: TonalPalette, light: Int, dark: Int) =
    Color(p.get(if (brightness == Brightness.Dark) dark else light))

val ColorScheme.success get() = toneOf(successPalette, 40, 80)
val ColorScheme.onSuccess get() = toneOf(successPalette, 100, 20)
val ColorScheme.successContainer get() = toneOf(successContainerPalette, 90, 30)
val ColorScheme.onSuccessContainer get() = toneOf(successPalette, 30, 90)
val ColorScheme.warning get() = toneOf(warningPalette, 40, 80)
val ColorScheme.onWarning get() = toneOf(warningPalette, 100, 20)
val ColorScheme.warningContainer get() = toneOf(warningContainerPalette, 90, 30)
val ColorScheme.onWarningContainer get() = toneOf(warningPalette, 30, 90)

package com.prismui

import androidx.compose.runtime.Immutable
import androidx.compose.ui.graphics.Color

enum class Brightness { Light, Dark }

/** The color roles every component draws with. */
@Immutable
class ColorScheme(
    val brightness: Brightness,
    val primary: Color,
    val onPrimary: Color,
    primaryContainer: Color? = null,
    onPrimaryContainer: Color? = null,
    primaryFixed: Color? = null,
    primaryFixedDim: Color? = null,
    onPrimaryFixed: Color? = null,
    onPrimaryFixedVariant: Color? = null,
    val secondary: Color,
    val onSecondary: Color,
    secondaryContainer: Color? = null,
    onSecondaryContainer: Color? = null,
    secondaryFixed: Color? = null,
    secondaryFixedDim: Color? = null,
    onSecondaryFixed: Color? = null,
    onSecondaryFixedVariant: Color? = null,
    tertiary: Color? = null,
    onTertiary: Color? = null,
    tertiaryContainer: Color? = null,
    onTertiaryContainer: Color? = null,
    tertiaryFixed: Color? = null,
    tertiaryFixedDim: Color? = null,
    onTertiaryFixed: Color? = null,
    onTertiaryFixedVariant: Color? = null,
    val error: Color,
    val onError: Color,
    errorContainer: Color? = null,
    onErrorContainer: Color? = null,
    val surface: Color,
    val onSurface: Color,
    surfaceDim: Color? = null,
    surfaceBright: Color? = null,
    surfaceContainerLowest: Color? = null,
    surfaceContainerLow: Color? = null,
    surfaceContainer: Color? = null,
    surfaceContainerHigh: Color? = null,
    surfaceContainerHighest: Color? = null,
    onSurfaceVariant: Color? = null,
    outline: Color? = null,
    outlineVariant: Color? = null,
    shadow: Color? = null,
    scrim: Color? = null,
    inverseSurface: Color? = null,
    onInverseSurface: Color? = null,
    inversePrimary: Color? = null,
    surfaceTint: Color? = null,
) {
    // Roles not given fall back to the role they pair with, as in Flutter.
    // (Declared after the constructor so a fallback can read an earlier role.)
    val primaryContainer: Color = primaryContainer ?: primary
    val onPrimaryContainer: Color = onPrimaryContainer ?: onPrimary
    val primaryFixed: Color = primaryFixed ?: primary
    val primaryFixedDim: Color = primaryFixedDim ?: primary
    val onPrimaryFixed: Color = onPrimaryFixed ?: onPrimary
    val onPrimaryFixedVariant: Color = onPrimaryFixedVariant ?: onPrimary
    val secondaryContainer: Color = secondaryContainer ?: secondary
    val onSecondaryContainer: Color = onSecondaryContainer ?: onSecondary
    val secondaryFixed: Color = secondaryFixed ?: secondary
    val secondaryFixedDim: Color = secondaryFixedDim ?: secondary
    val onSecondaryFixed: Color = onSecondaryFixed ?: onSecondary
    val onSecondaryFixedVariant: Color = onSecondaryFixedVariant ?: onSecondary
    val tertiary: Color = tertiary ?: secondary
    val onTertiary: Color = onTertiary ?: onSecondary
    val tertiaryContainer: Color = tertiaryContainer ?: this.tertiary
    val onTertiaryContainer: Color = onTertiaryContainer ?: this.onTertiary
    val tertiaryFixed: Color = tertiaryFixed ?: this.tertiary
    val tertiaryFixedDim: Color = tertiaryFixedDim ?: this.tertiary
    val onTertiaryFixed: Color = onTertiaryFixed ?: this.onTertiary
    val onTertiaryFixedVariant: Color = onTertiaryFixedVariant ?: this.onTertiary
    val errorContainer: Color = errorContainer ?: error
    val onErrorContainer: Color = onErrorContainer ?: onError
    val surfaceDim: Color = surfaceDim ?: surface
    val surfaceBright: Color = surfaceBright ?: surface
    val surfaceContainerLowest: Color = surfaceContainerLowest ?: surface
    val surfaceContainerLow: Color = surfaceContainerLow ?: surface
    val surfaceContainer: Color = surfaceContainer ?: surface
    val surfaceContainerHigh: Color = surfaceContainerHigh ?: surface
    val surfaceContainerHighest: Color = surfaceContainerHighest ?: surface
    val onSurfaceVariant: Color = onSurfaceVariant ?: onSurface
    val outline: Color = outline ?: onSurface
    val outlineVariant: Color = outlineVariant ?: onSurface
    val shadow: Color = shadow ?: Color(0xff000000)
    val scrim: Color = scrim ?: Color(0xff000000)
    val inverseSurface: Color = inverseSurface ?: onSurface
    val onInverseSurface: Color = onInverseSurface ?: surface
    val inversePrimary: Color = inversePrimary ?: onPrimary
    val surfaceTint: Color = surfaceTint ?: primary

    fun copy(
        brightness: Brightness = this.brightness,
        primary: Color = this.primary,
        onPrimary: Color = this.onPrimary,
        primaryContainer: Color = this.primaryContainer,
        onPrimaryContainer: Color = this.onPrimaryContainer,
        primaryFixed: Color = this.primaryFixed,
        primaryFixedDim: Color = this.primaryFixedDim,
        onPrimaryFixed: Color = this.onPrimaryFixed,
        onPrimaryFixedVariant: Color = this.onPrimaryFixedVariant,
        secondary: Color = this.secondary,
        onSecondary: Color = this.onSecondary,
        secondaryContainer: Color = this.secondaryContainer,
        onSecondaryContainer: Color = this.onSecondaryContainer,
        secondaryFixed: Color = this.secondaryFixed,
        secondaryFixedDim: Color = this.secondaryFixedDim,
        onSecondaryFixed: Color = this.onSecondaryFixed,
        onSecondaryFixedVariant: Color = this.onSecondaryFixedVariant,
        tertiary: Color = this.tertiary,
        onTertiary: Color = this.onTertiary,
        tertiaryContainer: Color = this.tertiaryContainer,
        onTertiaryContainer: Color = this.onTertiaryContainer,
        tertiaryFixed: Color = this.tertiaryFixed,
        tertiaryFixedDim: Color = this.tertiaryFixedDim,
        onTertiaryFixed: Color = this.onTertiaryFixed,
        onTertiaryFixedVariant: Color = this.onTertiaryFixedVariant,
        error: Color = this.error,
        onError: Color = this.onError,
        errorContainer: Color = this.errorContainer,
        onErrorContainer: Color = this.onErrorContainer,
        surface: Color = this.surface,
        onSurface: Color = this.onSurface,
        surfaceDim: Color = this.surfaceDim,
        surfaceBright: Color = this.surfaceBright,
        surfaceContainerLowest: Color = this.surfaceContainerLowest,
        surfaceContainerLow: Color = this.surfaceContainerLow,
        surfaceContainer: Color = this.surfaceContainer,
        surfaceContainerHigh: Color = this.surfaceContainerHigh,
        surfaceContainerHighest: Color = this.surfaceContainerHighest,
        onSurfaceVariant: Color = this.onSurfaceVariant,
        outline: Color = this.outline,
        outlineVariant: Color = this.outlineVariant,
        shadow: Color = this.shadow,
        scrim: Color = this.scrim,
        inverseSurface: Color = this.inverseSurface,
        onInverseSurface: Color = this.onInverseSurface,
        inversePrimary: Color = this.inversePrimary,
        surfaceTint: Color = this.surfaceTint,
    ): ColorScheme = ColorScheme(
        brightness = brightness,
        primary = primary,
        onPrimary = onPrimary,
        primaryContainer = primaryContainer,
        onPrimaryContainer = onPrimaryContainer,
        primaryFixed = primaryFixed,
        primaryFixedDim = primaryFixedDim,
        onPrimaryFixed = onPrimaryFixed,
        onPrimaryFixedVariant = onPrimaryFixedVariant,
        secondary = secondary,
        onSecondary = onSecondary,
        secondaryContainer = secondaryContainer,
        onSecondaryContainer = onSecondaryContainer,
        secondaryFixed = secondaryFixed,
        secondaryFixedDim = secondaryFixedDim,
        onSecondaryFixed = onSecondaryFixed,
        onSecondaryFixedVariant = onSecondaryFixedVariant,
        tertiary = tertiary,
        onTertiary = onTertiary,
        tertiaryContainer = tertiaryContainer,
        onTertiaryContainer = onTertiaryContainer,
        tertiaryFixed = tertiaryFixed,
        tertiaryFixedDim = tertiaryFixedDim,
        onTertiaryFixed = onTertiaryFixed,
        onTertiaryFixedVariant = onTertiaryFixedVariant,
        error = error,
        onError = onError,
        errorContainer = errorContainer,
        onErrorContainer = onErrorContainer,
        surface = surface,
        onSurface = onSurface,
        surfaceDim = surfaceDim,
        surfaceBright = surfaceBright,
        surfaceContainerLowest = surfaceContainerLowest,
        surfaceContainerLow = surfaceContainerLow,
        surfaceContainer = surfaceContainer,
        surfaceContainerHigh = surfaceContainerHigh,
        surfaceContainerHighest = surfaceContainerHighest,
        onSurfaceVariant = onSurfaceVariant,
        outline = outline,
        outlineVariant = outlineVariant,
        shadow = shadow,
        scrim = scrim,
        inverseSurface = inverseSurface,
        onInverseSurface = onInverseSurface,
        inversePrimary = inversePrimary,
        surfaceTint = surfaceTint,
    )

    override fun equals(other: Any?): Boolean {
        if (this === other) return true
        if (other !is ColorScheme) return false
        return brightness == other.brightness &&
            primary == other.primary &&
            onPrimary == other.onPrimary &&
            primaryContainer == other.primaryContainer &&
            onPrimaryContainer == other.onPrimaryContainer &&
            primaryFixed == other.primaryFixed &&
            primaryFixedDim == other.primaryFixedDim &&
            onPrimaryFixed == other.onPrimaryFixed &&
            onPrimaryFixedVariant == other.onPrimaryFixedVariant &&
            secondary == other.secondary &&
            onSecondary == other.onSecondary &&
            secondaryContainer == other.secondaryContainer &&
            onSecondaryContainer == other.onSecondaryContainer &&
            secondaryFixed == other.secondaryFixed &&
            secondaryFixedDim == other.secondaryFixedDim &&
            onSecondaryFixed == other.onSecondaryFixed &&
            onSecondaryFixedVariant == other.onSecondaryFixedVariant &&
            tertiary == other.tertiary &&
            onTertiary == other.onTertiary &&
            tertiaryContainer == other.tertiaryContainer &&
            onTertiaryContainer == other.onTertiaryContainer &&
            tertiaryFixed == other.tertiaryFixed &&
            tertiaryFixedDim == other.tertiaryFixedDim &&
            onTertiaryFixed == other.onTertiaryFixed &&
            onTertiaryFixedVariant == other.onTertiaryFixedVariant &&
            error == other.error &&
            onError == other.onError &&
            errorContainer == other.errorContainer &&
            onErrorContainer == other.onErrorContainer &&
            surface == other.surface &&
            onSurface == other.onSurface &&
            surfaceDim == other.surfaceDim &&
            surfaceBright == other.surfaceBright &&
            surfaceContainerLowest == other.surfaceContainerLowest &&
            surfaceContainerLow == other.surfaceContainerLow &&
            surfaceContainer == other.surfaceContainer &&
            surfaceContainerHigh == other.surfaceContainerHigh &&
            surfaceContainerHighest == other.surfaceContainerHighest &&
            onSurfaceVariant == other.onSurfaceVariant &&
            outline == other.outline &&
            outlineVariant == other.outlineVariant &&
            shadow == other.shadow &&
            scrim == other.scrim &&
            inverseSurface == other.inverseSurface &&
            onInverseSurface == other.onInverseSurface &&
            inversePrimary == other.inversePrimary &&
            surfaceTint == other.surfaceTint
    }

    override fun hashCode(): Int {
        var h = brightness.hashCode()
        h = 31 * h + primary.hashCode()
        h = 31 * h + onPrimary.hashCode()
        h = 31 * h + primaryContainer.hashCode()
        h = 31 * h + onPrimaryContainer.hashCode()
        h = 31 * h + primaryFixed.hashCode()
        h = 31 * h + primaryFixedDim.hashCode()
        h = 31 * h + onPrimaryFixed.hashCode()
        h = 31 * h + onPrimaryFixedVariant.hashCode()
        h = 31 * h + secondary.hashCode()
        h = 31 * h + onSecondary.hashCode()
        h = 31 * h + secondaryContainer.hashCode()
        h = 31 * h + onSecondaryContainer.hashCode()
        h = 31 * h + secondaryFixed.hashCode()
        h = 31 * h + secondaryFixedDim.hashCode()
        h = 31 * h + onSecondaryFixed.hashCode()
        h = 31 * h + onSecondaryFixedVariant.hashCode()
        h = 31 * h + tertiary.hashCode()
        h = 31 * h + onTertiary.hashCode()
        h = 31 * h + tertiaryContainer.hashCode()
        h = 31 * h + onTertiaryContainer.hashCode()
        h = 31 * h + tertiaryFixed.hashCode()
        h = 31 * h + tertiaryFixedDim.hashCode()
        h = 31 * h + onTertiaryFixed.hashCode()
        h = 31 * h + onTertiaryFixedVariant.hashCode()
        h = 31 * h + error.hashCode()
        h = 31 * h + onError.hashCode()
        h = 31 * h + errorContainer.hashCode()
        h = 31 * h + onErrorContainer.hashCode()
        h = 31 * h + surface.hashCode()
        h = 31 * h + onSurface.hashCode()
        h = 31 * h + surfaceDim.hashCode()
        h = 31 * h + surfaceBright.hashCode()
        h = 31 * h + surfaceContainerLowest.hashCode()
        h = 31 * h + surfaceContainerLow.hashCode()
        h = 31 * h + surfaceContainer.hashCode()
        h = 31 * h + surfaceContainerHigh.hashCode()
        h = 31 * h + surfaceContainerHighest.hashCode()
        h = 31 * h + onSurfaceVariant.hashCode()
        h = 31 * h + outline.hashCode()
        h = 31 * h + outlineVariant.hashCode()
        h = 31 * h + shadow.hashCode()
        h = 31 * h + scrim.hashCode()
        h = 31 * h + inverseSurface.hashCode()
        h = 31 * h + onInverseSurface.hashCode()
        h = 31 * h + inversePrimary.hashCode()
        h = 31 * h + surfaceTint.hashCode()
        return h
    }

    companion object {
        fun fromSeed(
            seedColor: Color,
            brightness: Brightness = Brightness.Light,
            style: ColorStyle = ColorStyle.Soft,
        ): ColorScheme = seededColorScheme(seedColor, brightness, style)

        fun lerp(a: ColorScheme, b: ColorScheme, t: Float): ColorScheme {
            if (a === b) return a
            return ColorScheme(
            brightness = if (t < 0.5f) a.brightness else b.brightness,
            primary = androidx.compose.ui.graphics.lerp(a.primary, b.primary, t),
            onPrimary = androidx.compose.ui.graphics.lerp(a.onPrimary, b.onPrimary, t),
            primaryContainer = androidx.compose.ui.graphics.lerp(a.primaryContainer, b.primaryContainer, t),
            onPrimaryContainer = androidx.compose.ui.graphics.lerp(a.onPrimaryContainer, b.onPrimaryContainer, t),
            primaryFixed = androidx.compose.ui.graphics.lerp(a.primaryFixed, b.primaryFixed, t),
            primaryFixedDim = androidx.compose.ui.graphics.lerp(a.primaryFixedDim, b.primaryFixedDim, t),
            onPrimaryFixed = androidx.compose.ui.graphics.lerp(a.onPrimaryFixed, b.onPrimaryFixed, t),
            onPrimaryFixedVariant = androidx.compose.ui.graphics.lerp(a.onPrimaryFixedVariant, b.onPrimaryFixedVariant, t),
            secondary = androidx.compose.ui.graphics.lerp(a.secondary, b.secondary, t),
            onSecondary = androidx.compose.ui.graphics.lerp(a.onSecondary, b.onSecondary, t),
            secondaryContainer = androidx.compose.ui.graphics.lerp(a.secondaryContainer, b.secondaryContainer, t),
            onSecondaryContainer = androidx.compose.ui.graphics.lerp(a.onSecondaryContainer, b.onSecondaryContainer, t),
            secondaryFixed = androidx.compose.ui.graphics.lerp(a.secondaryFixed, b.secondaryFixed, t),
            secondaryFixedDim = androidx.compose.ui.graphics.lerp(a.secondaryFixedDim, b.secondaryFixedDim, t),
            onSecondaryFixed = androidx.compose.ui.graphics.lerp(a.onSecondaryFixed, b.onSecondaryFixed, t),
            onSecondaryFixedVariant = androidx.compose.ui.graphics.lerp(a.onSecondaryFixedVariant, b.onSecondaryFixedVariant, t),
            tertiary = androidx.compose.ui.graphics.lerp(a.tertiary, b.tertiary, t),
            onTertiary = androidx.compose.ui.graphics.lerp(a.onTertiary, b.onTertiary, t),
            tertiaryContainer = androidx.compose.ui.graphics.lerp(a.tertiaryContainer, b.tertiaryContainer, t),
            onTertiaryContainer = androidx.compose.ui.graphics.lerp(a.onTertiaryContainer, b.onTertiaryContainer, t),
            tertiaryFixed = androidx.compose.ui.graphics.lerp(a.tertiaryFixed, b.tertiaryFixed, t),
            tertiaryFixedDim = androidx.compose.ui.graphics.lerp(a.tertiaryFixedDim, b.tertiaryFixedDim, t),
            onTertiaryFixed = androidx.compose.ui.graphics.lerp(a.onTertiaryFixed, b.onTertiaryFixed, t),
            onTertiaryFixedVariant = androidx.compose.ui.graphics.lerp(a.onTertiaryFixedVariant, b.onTertiaryFixedVariant, t),
            error = androidx.compose.ui.graphics.lerp(a.error, b.error, t),
            onError = androidx.compose.ui.graphics.lerp(a.onError, b.onError, t),
            errorContainer = androidx.compose.ui.graphics.lerp(a.errorContainer, b.errorContainer, t),
            onErrorContainer = androidx.compose.ui.graphics.lerp(a.onErrorContainer, b.onErrorContainer, t),
            surface = androidx.compose.ui.graphics.lerp(a.surface, b.surface, t),
            onSurface = androidx.compose.ui.graphics.lerp(a.onSurface, b.onSurface, t),
            surfaceDim = androidx.compose.ui.graphics.lerp(a.surfaceDim, b.surfaceDim, t),
            surfaceBright = androidx.compose.ui.graphics.lerp(a.surfaceBright, b.surfaceBright, t),
            surfaceContainerLowest = androidx.compose.ui.graphics.lerp(a.surfaceContainerLowest, b.surfaceContainerLowest, t),
            surfaceContainerLow = androidx.compose.ui.graphics.lerp(a.surfaceContainerLow, b.surfaceContainerLow, t),
            surfaceContainer = androidx.compose.ui.graphics.lerp(a.surfaceContainer, b.surfaceContainer, t),
            surfaceContainerHigh = androidx.compose.ui.graphics.lerp(a.surfaceContainerHigh, b.surfaceContainerHigh, t),
            surfaceContainerHighest = androidx.compose.ui.graphics.lerp(a.surfaceContainerHighest, b.surfaceContainerHighest, t),
            onSurfaceVariant = androidx.compose.ui.graphics.lerp(a.onSurfaceVariant, b.onSurfaceVariant, t),
            outline = androidx.compose.ui.graphics.lerp(a.outline, b.outline, t),
            outlineVariant = androidx.compose.ui.graphics.lerp(a.outlineVariant, b.outlineVariant, t),
            shadow = androidx.compose.ui.graphics.lerp(a.shadow, b.shadow, t),
            scrim = androidx.compose.ui.graphics.lerp(a.scrim, b.scrim, t),
            inverseSurface = androidx.compose.ui.graphics.lerp(a.inverseSurface, b.inverseSurface, t),
            onInverseSurface = androidx.compose.ui.graphics.lerp(a.onInverseSurface, b.onInverseSurface, t),
            inversePrimary = androidx.compose.ui.graphics.lerp(a.inversePrimary, b.inversePrimary, t),
            surfaceTint = androidx.compose.ui.graphics.lerp(a.surfaceTint, b.surfaceTint, t),
            )
        }
    }
}

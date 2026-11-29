package com.prismui.sample

import android.graphics.BlurMaskFilter
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.tween
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.awaitEachGesture
import androidx.compose.foundation.gestures.awaitFirstDown
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.text.input.InputTransformation
import androidx.compose.foundation.text.input.TextFieldBuffer
import androidx.compose.foundation.text.input.rememberTextFieldState
import androidx.compose.foundation.text.input.setTextAndPlaceCursorAtEnd
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberUpdatedState
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Brush
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.text.TextStyle
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.animation.Curves
import com.prismui.hct.Hct
import com.prismui.navigation.NavigatorState
import kotlin.math.abs
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

private const val TRACK_HEIGHT = 20f
private const val THUMB_RADIUS = 14f
private const val THUMB_RING = 3f

// The corner follows the grid's cells, which a larger one would cut away.
private const val PAD_CORNER = AppCorner.sm

private enum class PaletteMode { Grid, Spectrum, Sliders }

/** Flutter's HSVColor: hue in degrees, saturation and value in 0..1. */
data class Hsv(val hue: Float, val saturation: Float, val value: Float) {
    fun toColor(): Color = Color(android.graphics.Color.HSVToColor(floatArrayOf(hue.coerceIn(0f, 360f), saturation, value)))

    companion object {
        fun of(color: Color): Hsv {
            val out = FloatArray(3)
            android.graphics.Color.colorToHSV(color.toArgb(), out)
            return Hsv(out[0], out[1], out[2])
        }
    }
}

/** Flutter's HSLColor, at full opacity. */
private fun hslToColor(hue: Float, saturation: Float, lightness: Float): Color {
    val c = (1 - abs(2 * lightness - 1)) * saturation
    val h = hue / 60f
    val x = c * (1 - abs(h % 2 - 1))
    val (r, g, b) = when {
        h < 1 -> Triple(c, x, 0f)
        h < 2 -> Triple(x, c, 0f)
        h < 3 -> Triple(0f, c, x)
        h < 4 -> Triple(0f, x, c)
        h < 5 -> Triple(x, 0f, c)
        else -> Triple(c, 0f, x)
    }
    val m = lightness - c / 2
    return Color(r + m, g + m, b + m)
}

private fun hslOf(color: Color): Pair<Float, Float> {
    val r = color.red; val g = color.green; val b = color.blue
    val mx = max(r, max(g, b)); val mn = min(r, min(g, b))
    val d = mx - mn
    val l = (mx + mn) / 2
    val hue = when {
        d == 0f -> 0f
        mx == r -> 60f * (((g - b) / d) % 6)
        mx == g -> 60f * ((b - r) / d + 2)
        else -> 60f * ((r - g) / d + 4)
    }.let { if (it < 0) it + 360 else it }
    return hue to l
}

private fun isLight(color: Color) = ThemeData.estimateBrightnessForColor(color) == Brightness.Dark

/** The six hex digits of a color, no '#'. */
private fun digitsOf(color: Color) = "%06X".format(color.toArgb() and 0xFFFFFF)

/**
 * FlClash's custom color sheet: the color previewed on both themes with
 * its hex digits, over a [Palette]. [onConfirmed] runs once the sheet closes.
 */
fun showCustomColorSheet(
    nav: NavigatorState,
    colorScheme: ColorScheme,
    initial: Color,
    onConfirmed: (Int) -> Unit,
) {
    nav.showSnapSheet<Unit>(colorScheme.modalScrim, detents = listOf(0.9)) { scroll ->
        var color by remember { mutableStateOf(initial) }
        val scrollState = rememberScrollState()
        Column(Modifier.fillMaxSize()) {
            SheetToolBar(appBar = {
                AppBar(
                    title = { Text("Custom color") },
                    actions = listOf({
                        TonalButtonTheme {
                          Box(Modifier.padding(end = ListInsets.current.margin.dp)) {
                            IconButton(
                                tooltip = "Confirm",
                                onPressed = {
                                    val picked = color.toArgb()
                                    nav.pop()
                                    onConfirmed(picked)
                                },
                                icon = { com.prismui.icons.GlyphIcon(AppGlyphs.check) },
                            )
                          }
                        }
                    }),
                )
            })
            val m = ListInsets.current.margin
            Box(
                Modifier.weight(1f).fillMaxWidth()
                    .sheetScroll(scroll) { scrollState.value > 0 }
                    .verticalScroll(scrollState),
            ) {
                Padded(EdgeInsets(m, 8f, m, 20f + bottomInset)) {
                    FlutterColumn(stretch = true) {
                        CustomColorPreview(color) { color = it }
                        SizedBoxExact(heightDp = infoSectionSpacing) {}
                        Palette(color) { color = it }
                    }
                }
            }
        }
    }
}

@Composable
private fun CustomColorPreview(color: Color, onChanged: (Color) -> Unit) {
    val settings = LocalSettings.current
    val seed = LocalSystemSeed.current
    val level = raisedSurfaceLevel
    val cs = Theme.colorScheme
    val glass = settings.liquidGlass != LiquidGlassMode.None
    @Composable
    fun screen(brightness: Brightness) {
        Box(Modifier.size((96 * 0.75f).dp, (128 * 0.75f).dp).clipShape(AppShape.md)) {
            MiniScreen(settings.colorSchemeOf(brightness, seed, color = color), settings.floatingBar, liquidGlass = glass)
        }
    }
    Surface(color = level.colorOf(cs), shape = AppShape.xl) {
        SurfaceScope(level) {
            Row(
                Modifier.padding(ListInsets.current.leading.dp),
                horizontalArrangement = Arrangement.spacedBy(12.dp),
                verticalAlignment = Alignment.CenterVertically,
            ) {
                screen(Brightness.Light)
                screen(Brightness.Dark)
                Box(Modifier.weight(1f)) { HexColorField(color, onChanged) }
            }
        }
    }
}

/** Picks a color as iOS's picker does: from a grid, a spectrum, or HSB sliders. */
@Composable
fun Palette(color: Color, onChanged: (Color) -> Unit) {
    var mode by remember { mutableStateOf(PaletteMode.Grid) }
    // A gray drops its hue and black its saturation; the sliders keep the ones
    // they were dragged to until the color comes from elsewhere.
    var hsv by remember { mutableStateOf(Hsv.of(color)) }
    if (hsv.toColor().toArgb() != color.toArgb()) hsv = Hsv.of(color)
    FlutterColumn(stretch = true) {
        SegmentedControl(
            segments = listOf(PaletteMode.Grid to "Grid", PaletteMode.Spectrum to "Spectrum", PaletteMode.Sliders to "Sliders"),
            value = mode,
            onChanged = { mode = it },
        )
        SizedBoxExact(heightDp = 16f) {}
        Box(Modifier.fillMaxWidth().animateContentSize(tween(250, easing = { Curves.easeOutCubic.transform(it.toDouble()).toFloat() }), Alignment.TopCenter)) {
            when (mode) {
                PaletteMode.Grid -> ColorGrid(color, onChanged)
                PaletteMode.Spectrum -> Spectrum(color, onChanged)
                PaletteMode.Sliders -> HsvSliders(hsv) { hsv = it; onChanged(it.toColor()) }
            }
        }
    }
}

// iOS's columns run from sky blue round through red to green.
private val gridHues = listOf(230.0, 262.0, 285.0, 310.0, 340.0, 20.0, 40.0, 60.0, 80.0, 100.0, 120.0, 145.0)
private val gridTones = listOf(25.0, 33.0, 41.0, 49.0, 57.0, 65.0, 73.0, 81.0, 89.0)
private val gridRows: List<List<Color>> by lazy {
    listOf(List(gridHues.size) { c -> Color(Hct.from(0.0, 0.0, 100.0 - c * 100.0 / (gridHues.size - 1)).toInt()) }) +
        gridTones.map { tone -> gridHues.map { hue -> Color(Hct.from(hue, 200.0, tone).toInt()) } }
}

/** Claims the pointer on contact, so a drag on the pad picks colors and moves nothing else. */
private fun Modifier.pickArea(onPicked: (Offset, Size) -> Unit): Modifier = pointerInput(Unit) {
    val size = Size(size.width.toFloat(), size.height.toFloat())
    fun pick(p: Offset) = onPicked(Offset(p.x.coerceIn(0f, size.width), p.y.coerceIn(0f, size.height)), size)
    awaitEachGesture {
        val down = awaitFirstDown()
        down.consume()
        pick(down.position)
        while (true) {
            val event = awaitPointerEvent()
            val change = event.changes.firstOrNull { it.id == down.id } ?: break
            if (!change.pressed) break
            change.consume()
            pick(change.position)
        }
    }
}

@Composable
private fun ColorGrid(color: Color, onPicked: (Color) -> Unit) {
    val rows = gridRows
    val columns = gridHues.size
    val pick by rememberUpdatedState(onPicked)
    Canvas(
        Modifier.fillMaxWidth().aspectRatio(columns.toFloat() / rows.size).pickArea { p, s ->
            val column = floor(p.x / s.width * columns).toInt().coerceIn(0, columns - 1)
            val row = floor(p.y / s.height * rows.size).toInt().coerceIn(0, rows.size - 1)
            pick(rows[row][column])
        },
    ) {
        val cw = size.width / columns
        val ch = size.height / rows.size
        clipPath(AppShape.all(PAD_CORNER).getOuterPath(Rect(Offset.Zero, size), density)) {
            // Without anti-aliasing the cells meet on whole pixels, with no seam between them.
            val paint = android.graphics.Paint().apply { isAntiAlias = false }
            var selectedCell: Rect? = null
            for (r in rows.indices) for (c in 0 until columns) {
                val cell = Rect(c * cw, r * ch, (c + 1) * cw, (r + 1) * ch)
                paint.color = rows[r][c].toArgb()
                drawContext.canvas.nativeCanvas.drawRect(cell.left, cell.top, cell.right, cell.bottom, paint)
                if (rows[r][c].toArgb() == color.toArgb()) selectedCell = cell
            }
            selectedCell?.let { cell ->
                val ring = THUMB_RING * density
                val r = cell.deflate(ring / 2)
                drawPath(
                    AppShape.all(AppCorner.xs).getOuterPath(r, density),
                    if (isLight(color)) Color.White else Color.Black,
                    style = Stroke(ring),
                )
            }
        }
    }
}

private val spectrumHues = (0..360 step 60).map { hslToColor((it % 360).toFloat(), 1f, 0.5f) }

@Composable
private fun Spectrum(color: Color, onPicked: (Color) -> Unit) {
    // White and black carry no hue, so the thumb stays where it was dragged.
    var picked by remember { mutableStateOf<Pair<Offset, Int>?>(null) }
    val position = picked?.takeIf { it.second == color.toArgb() }?.first ?: hslOf(color).let { (h, l) -> Offset(h / 360f, 1 - l) }
    val pick by rememberUpdatedState(onPicked)
    Canvas(
        Modifier.fillMaxWidth().aspectRatio(6f / 5f).pickArea { p, s ->
            val f = Offset(p.x / s.width, p.y / s.height)
            val c = hslToColor((f.x * 360).coerceIn(0f, 359.99f), 1f, 1 - f.y)
            picked = f to c.toArgb()
            pick(c)
        },
    ) {
        val shape = AppShape.all(PAD_CORNER).getOuterPath(Rect(Offset.Zero, size), density)
        drawPath(shape, Brush.horizontalGradient(spectrumHues))
        drawPath(
            shape,
            Brush.verticalGradient(
                0f to Color.White, 0.5f to Color(0x00FFFFFF), 0.5f to Color(0x00000000), 1f to Color.Black,
            ),
        )
        paintColorThumb(Offset(position.x * size.width, position.y * size.height), THUMB_RADIUS * density, color)
    }
}

/** A white disc ringing [color], with a soft shadow below. */
private fun DrawScope.paintColorThumb(center: Offset, radius: Float, color: Color) {
    val canvas = drawContext.canvas.nativeCanvas
    val shadow = android.graphics.Paint(android.graphics.Paint.ANTI_ALIAS_FLAG).apply {
        this.color = Color.Black.copy(alpha = 0.28f).toArgb()
        maskFilter = BlurMaskFilter((2.5f * density - 0.5f) / 0.57735f, BlurMaskFilter.Blur.NORMAL)
    }
    canvas.drawCircle(center.x, center.y + density, radius, shadow)
    drawCircle(Color.White, radius, center)
    drawCircle(color, radius - THUMB_RING * density, center)
}

private val sliderHues = (0..360 step 60).map { Hsv((it % 360).toFloat(), 1f, 1f).toColor() }

@Composable
private fun HsvSliders(hsv: Hsv, onChanged: (Hsv) -> Unit) {
    val cs = Theme.colorScheme
    val color = hsv.toColor()
    val level = raisedSurfaceLevel
    Surface(color = level.colorOf(cs), shape = AppShape.xl) {
        SurfaceScope(level) {
            Padded(EdgeInsets(16f, 16f, 16f, 20f)) {
                FlutterColumn(spacing = 20f, stretch = true) {
                    LabeledSlider("Hue", "${hsv.hue.roundToInt()}°") {
                        GradientSlider(hsv.hue, 360f, hsv.copy(saturation = 1f, value = 1f).toColor(), sliderHues) { onChanged(hsv.copy(hue = it)) }
                    }
                    LabeledSlider("Saturation", "${(hsv.saturation * 100).roundToInt()}%") {
                        GradientSlider(hsv.saturation, 1f, color, listOf(hsv.copy(saturation = 0f).toColor(), hsv.copy(saturation = 1f).toColor())) {
                            onChanged(hsv.copy(saturation = it))
                        }
                    }
                    LabeledSlider("Brightness", "${(hsv.value * 100).roundToInt()}%") {
                        GradientSlider(hsv.value, 1f, color, listOf(hsv.copy(value = 0f).toColor(), hsv.copy(value = 1f).toColor())) {
                            onChanged(hsv.copy(value = it))
                        }
                    }
                }
            }
        }
    }
}

@Composable
private fun LabeledSlider(label: String, value: String, slider: @Composable () -> Unit) {
    val cs = Theme.colorScheme
    FlutterColumn(spacing = 10f, stretch = true) {
        Row(Modifier.fillMaxWidth()) {
            Box(Modifier.weight(1f)) { Text(label, style = AppTextStyle.Subheadline.of(emphasized = true), color = cs.onSurfaceVariant) }
            Text(value, style = AppTextStyle.Subheadline.of().toTabular, color = cs.onSurfaceVariant)
        }
        slider()
    }
}

@Composable
private fun GradientSlider(value: Float, max: Float, thumbColor: Color, colors: List<Color>, onChanged: (Float) -> Unit) {
    val outline = Theme.colorScheme.outlineVariant
    val shape = remember(colors, outline, thumbColor) { GradientSliderShape(colors, outline, thumbColor) }
    Slider(value = value, onChanged = onChanged, modifier = Modifier.fillMaxWidth(), min = 0f, max = max, shape = shape)
}

private class GradientSliderShape(val colors: List<Color>, val outline: Color, val thumbColor: Color) : SliderShape() {
    override val height = THUMB_RADIUS * 2

    // The thumb travels between the pill's end caps so it never overhangs them.
    override val thumbInset = THUMB_RADIUS

    override fun DrawScope.paint(sizeDp: Size, value: Float, activation: Float, enabled: Boolean, divisions: Int?, rtl: Boolean) {
        val d = density
        // The slider hands the size in dp.
        val size = Size(sizeDp.width * d, sizeDp.height * d)
        val track = TRACK_HEIGHT * d
        val thumb = THUMB_RADIUS * d
        val top = (size.height - track) / 2
        val rect = Rect(0f, top, size.width, top + track)
        val path = AppShape.full.getOuterPath(rect, d)
        drawPath(path, Brush.horizontalGradient(colors, startX = thumb, endX = size.width - thumb))
        drawPath(path, outline.copy(alpha = outline.alpha * 0.6f), style = Stroke(1f * d))
        val travel = size.width - thumb * 2
        val t = if (rtl) 1 - value else value
        paintColorThumb(Offset(thumb + travel * t, size.height / 2), thumb + activation * 2 * d, thumbColor)
    }
}

/** The six hex digits of an sRGB color, kept in step with [color] while not halfway through typing one. */
@Composable
fun HexColorField(color: Color, onChanged: (Color) -> Unit) {
    val state = rememberTextFieldState(digitsOf(color))
    LaunchedEffect(color) {
        val parsed = state.text.toString().takeIf { it.length == 6 }?.toIntOrNull(16)
        if (parsed != (color.toArgb() and 0xFFFFFF)) state.setTextAndPlaceCursorAtEnd(digitsOf(color))
    }
    val filter = remember {
        object : InputTransformation {
            override fun TextFieldBuffer.transformInput() {
                val clean = toString().filter { it.isDigit() || it.lowercaseChar() in 'a'..'f' }.uppercase().take(6)
                if (clean != toString()) replace(0, length, clean)
            }
        }
    }
    FilledInputTheme(contentPadding = EdgeInsets.symmetric(horizontal = 16f, vertical = 12f)) {
        TextField(
            state = state,
            decoration = InputDecoration(hintText = "Hex", prefixText = "#"),
            style = TextStyle(fontFeatureSettings = "tnum"),
            inputTransformation = filter,
            onChanged = { text ->
                if (text.length == 6) text.toIntOrNull(16)?.let { onChanged(Color(0xFF000000.toInt() or it)) }
            },
        )
    }
}

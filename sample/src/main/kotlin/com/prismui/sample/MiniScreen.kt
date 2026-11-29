package com.prismui.sample

import android.graphics.BlurMaskFilter
import android.graphics.LinearGradient
import android.graphics.Paint
import android.graphics.Path
import android.graphics.RectF
import android.graphics.Region
import android.graphics.Shader
import androidx.compose.foundation.Canvas
import androidx.compose.foundation.gestures.detectTapGestures
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.requiredSize
import androidx.compose.foundation.layout.wrapContentHeight
import androidx.compose.ui.Alignment
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.draw.drawWithContent
import androidx.compose.ui.layout.layout
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.asAndroidPath
import androidx.compose.ui.graphics.drawscope.DrawScope
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.nativeCanvas
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.unit.dp
import com.prismui.*
import kotlin.math.sin

/** The pages a [MiniScreen] sketches, after FlClash's own. */
private enum class MiniPage { Dashboard, Proxies, Profiles, Tools }

const val MINI_DESTINATIONS = 4

/** Where a [MiniScreen]'s bar and page lie, in units of a twentieth of its width. */
private class MiniGeometry(val width: Float, val height: Float, floatingBar: Boolean) {
    val unit = width / 20
    val margin = unit * 1.5f
    private val barHeight = if (floatingBar) unit * 3.2f else unit * 3.6f
    val pageBottom = if (floatingBar) 0f else barHeight
    val bar: RectF = if (floatingBar) RectF(margin, height - margin - barHeight, width - margin, height - margin)
    else RectF(0f, height - barHeight, width, height)
}

/**
 * FlClash's MiniScreen: a phone-shaped sketch of the home page drawn in
 * [colorScheme]. With [previous], the page is caught [progress] of the way
 * through a switch from it, moved as [tabAnimation] moves the pages.
 */
@Composable
fun MiniScreen(
    colorScheme: ColorScheme,
    floatingBar: Boolean,
    modifier: Modifier = Modifier,
    liquidGlass: Boolean = false,
    selected: Int = 0,
    previous: Int? = null,
    progress: Float = 1f,
    tabAnimation: TabAnimation = TabAnimation.Slide,
    onSelect: ((Int) -> Unit)? = null,
) {
    var m = modifier.fillMaxSize()
    if (onSelect != null) {
        m = m.pointerInput(floatingBar) {
            detectTapGestures { p ->
                val g = MiniGeometry(size.width.toFloat(), size.height.toFloat(), floatingBar)
                if (g.bar.contains(p.x, p.y)) {
                    val i = ((p.x - g.bar.left) / g.bar.width() * MINI_DESTINATIONS).toInt().coerceIn(0, MINI_DESTINATIONS - 1)
                    onSelect(i)
                }
            }
        }
    }
    Canvas(m) {
        MiniScreenPainter(colorScheme, floatingBar, liquidGlass, selected, previous, progress, tabAnimation, density)
            .paint(this, size.width, size.height)
    }
}

/** FlClash's MiniSplitScreen: [light] with [dark] over its right, cut on a diagonal. */
@Composable
fun MiniSplitScreen(light: @Composable () -> Unit, dark: @Composable () -> Unit) {
    Box(Modifier.fillMaxSize()) {
        light()
        Box(
            Modifier.fillMaxSize().drawWithContent {
                val w = size.width
                val h = size.height
                val path = androidx.compose.ui.graphics.Path().apply {
                    moveTo(w * 0.7f, 0f); lineTo(w, 0f); lineTo(w, h); lineTo(w * 0.3f, h); close()
                }
                clipPath(path) { this@drawWithContent.drawContent() }
            },
        ) { dark() }
    }
}

/**
 * FlClash's MiniScreenThumb: the foot of a 96×128 [MiniScreen], where the
 * options differ, 30 tall, with a small corner.
 */
@Composable
fun MiniScreenThumb(screen: @Composable () -> Unit) {
    val h = 30f
    val w = h * 96f / 66f
    val fullH = w * 128f / 96f
    Box(Modifier.size(w.dp, h.dp).clipShape(AppShape.sm).clipToBounds()) {
        Box(Modifier.wrapContentHeight(Alignment.Bottom, unbounded = true).requiredSize(w.dp, fullH.dp)) { screen() }
    }
}

private fun Modifier.layoutOffsetY(dy: Float): Modifier = layout { measurable, constraints ->
    val p = measurable.measure(constraints.copy(minHeight = 0, maxHeight = androidx.compose.ui.unit.Constraints.Infinity))
    layout(p.width, p.height) { p.place(0, (dy * density).toInt()) }
}

/** Clips to [shape], measured at layout. */
fun Modifier.clipShape(shape: com.prismui.foundation.ShapeBorder): Modifier = drawWithContent {
    val p = shape.getOuterPath(Rect(0f, 0f, size.width, size.height), density)
    clipPath(p) { this@drawWithContent.drawContent() }
}

/** A sigma, as Flutter's MaskFilter.blur takes it, as Android's blur radius. */
private fun blurOf(sigma: Float): BlurMaskFilter? =
    if (sigma <= 0.5f) null else BlurMaskFilter((sigma - 0.5f) / 0.57735f, BlurMaskFilter.Blur.NORMAL)

private class MiniScreenPainter(
    val cs: ColorScheme,
    val floatingBar: Boolean,
    val liquidGlass: Boolean,
    val selected: Int,
    val previous: Int?,
    val progress: Float,
    val tabAnimation: TabAnimation,
    val density: Float,
) {
    private val glass get() = floatingBar && liquidGlass

    fun paint(scope: DrawScope, width: Float, height: Float) {
        val canvas = scope.drawContext.canvas.nativeCanvas
        val g = MiniGeometry(width, height, floatingBar)
        paintPages(canvas, g, null)
        val unit = g.unit
        val dock = SurfaceLevel.floatingOf(cs).colorOf(cs)
        val shadowColor = cs.shadow.copy(alpha = 0.12f)
        val shadowBlur = unit
        val shadowDy = unit * 0.3f
        when {
            glass -> paintGlassBar(canvas, g, shadowColor, shadowBlur, shadowDy)
            floatingBar -> {
                // BoxShadow: the shape offset and blurred by its radius, under the fill.
                canvas.drawPath(pill(RectF(g.bar).apply { offset(0f, shadowDy) }), paintOf(shadowColor).apply { maskFilter = BlurMaskFilter(shadowBlur, BlurMaskFilter.Blur.NORMAL) })
                canvas.drawPath(pill(g.bar), paintOf(dock))
            }
            else -> canvas.drawRect(g.bar, paintOf(dock))
        }
        paintDestinations(canvas, g.bar, unit)
    }

    private fun paintPages(canvas: android.graphics.Canvas, g: MiniGeometry, blur: BlurMaskFilter?) {
        canvas.drawRect(0f, 0f, g.width, g.height, paintOf(SurfaceLevel.Page.colorOf(cs)))
        canvas.save()
        canvas.clipRect(0f, 0f, g.width, g.height)
        val prev = previous
        when {
            prev == null -> paintPage(canvas, g, selected, 0f, 1f, blur)
            tabAnimation == TabAnimation.Fade -> {
                paintPage(canvas, g, prev, 0f, 1 - progress, blur)
                paintPage(canvas, g, selected, 0f, progress, blur)
            }
            else -> {
                val direction = if (prev > selected) -1 else 1
                paintPage(canvas, g, prev, -direction * g.width * progress, 1f, blur)
                paintPage(canvas, g, selected, direction * g.width * (1 - progress), 1f, blur)
            }
        }
        canvas.restore()
    }

    /** The page frosted under a tint, ringed with light, casting its shadow only outside. */
    private fun paintGlassBar(canvas: android.graphics.Canvas, g: MiniGeometry, shadow: Color, shadowBlur: Float, shadowDy: Float) {
        val bar = g.bar
        val unit = g.unit
        val path = pill(bar)
        val style = LiquidGlassStyle.pill(cs)
        canvas.save()
        canvas.clipPath(path, Region.Op.DIFFERENCE)
        canvas.drawPath(pill(RectF(bar).apply { offset(0f, shadowDy) }), paintOf(shadow).apply { maskFilter = BlurMaskFilter(shadowBlur, BlurMaskFilter.Blur.NORMAL) })
        canvas.restore()
        canvas.save()
        canvas.clipPath(path)
        paintPages(canvas, g, blurOf(unit * 0.4f))
        val rimWidth = unit * 0.15f
        canvas.drawPath(path, paintOf(style.tint))
        val inner = RectF(bar).apply { inset(rimWidth / 2, rimWidth / 2) }
        val white = Color.White
        canvas.drawPath(
            pill(inner),
            Paint(Paint.ANTI_ALIAS_FLAG).apply {
                this.style = Paint.Style.STROKE
                strokeWidth = rimWidth
                shader = LinearGradient(
                    bar.left, bar.top, bar.right, bar.bottom,
                    intArrayOf(
                        white.copy(alpha = style.rim).toArgb(),
                        white.copy(alpha = style.rim * 0.15f).toArgb(),
                        white.copy(alpha = style.rim * 0.5f).toArgb(),
                    ),
                    null, Shader.TileMode.CLAMP,
                )
            },
        )
        canvas.restore()
    }

    private fun paintPage(canvas: android.graphics.Canvas, g: MiniGeometry, index: Int, offset: Float, opacity: Float, blur: BlurMaskFilter?) {
        val alpha = (opacity * 255).toInt().coerceIn(0, 255)
        if (alpha == 0) return
        val content = RectF(offset + g.margin, g.margin, offset + g.width - g.margin, g.height - g.pageBottom)
        if (alpha < 255) canvas.saveLayerAlpha(null, alpha) else canvas.save()
        canvas.clipRect(content)
        PageSketch(canvas, cs, g.unit, content, blur, density).paint(MiniPage.entries[index % MiniPage.entries.size])
        canvas.restore()
    }

    private fun paintDestinations(canvas: android.graphics.Canvas, bar: RectF, unit: Float) {
        val cell = bar.width() / MINI_DESTINATIONS
        val dark = cs.brightness == Brightness.Dark
        val indicator = if (glass) cs.onSurface.copy(alpha = if (dark) 0.14f else 0.08f)
        else SurfaceLevel.floatingOf(cs).next.colorOf(cs)
        for (i in 0 until MINI_DESTINATIONS) {
            val cx = bar.left + cell * i + cell / 2
            val cy = bar.centerY()
            val iy = cy - unit * 0.4f
            val isSelected = i == selected
            if (isSelected) {
                val r = if (floatingBar) centered(cx, cy, cell - unit * 0.5f, bar.height() - unit * 0.5f)
                else centered(cx, iy, unit * 2.8f, unit * 1.5f)
                canvas.drawPath(pill(r), paintOf(indicator))
            }
            val ink = if (isSelected) cs.primary else cs.onSurfaceVariant
            canvas.drawCircle(cx, iy, unit * 0.45f, paintOf(ink))
            canvas.drawPath(pill(centered(cx, cy + unit * 0.8f, unit * 1.7f, unit * 0.35f)), paintOf(if (isSelected) ink else ink.copy(alpha = ink.alpha * 0.6f)))
        }
    }
}

private fun centered(cx: Float, cy: Float, w: Float, h: Float) = RectF(cx - w / 2, cy - h / 2, cx + w / 2, cy + h / 2)

private fun paintOf(color: Color, blur: BlurMaskFilter? = null) = Paint(Paint.ANTI_ALIAS_FLAG).apply {
    this.color = color.toArgb()
    maskFilter = blur
}

/** A stadium: AppShape.full, whose corners take all of the short side. */
private fun pill(r: RectF): Path = Path().apply {
    val rad = minOf(r.width(), r.height()) / 2
    addRoundRect(r, rad, rad, Path.Direction.CW)
}

/** One page of a [MiniScreen], laid out in units from the top left of [content]. */
private class PageSketch(
    val canvas: android.graphics.Canvas,
    val cs: ColorScheme,
    val unit: Float,
    val content: RectF,
    val blur: BlurMaskFilter?,
    val density: Float,
) {
    val width = content.width() / unit
    val card = SurfaceLevel.Card.colorOf(cs)
    val inset = SurfaceLevel.Inset.colorOf(cs)
    val text = cs.onSurface.copy(alpha = 0.72f)
    val line = cs.onSurfaceVariant.copy(alpha = 0.4f)
    val faint = cs.onSurfaceVariant.copy(alpha = 0.16f)

    fun paint(page: MiniPage) {
        when (page) {
            MiniPage.Dashboard -> dashboard(header(1))
            MiniPage.Proxies -> proxies(header(2))
            MiniPage.Profiles -> profiles(header(2))
            MiniPage.Tools -> tools(header(0))
        }
    }

    private fun rect(x: Float, y: Float, w: Float, h: Float) =
        RectF(content.left + x * unit, content.top + y * unit, content.left + (x + w) * unit, content.top + (y + h) * unit)

    /** AppShape.all(AppCorner.fit(extent units)), as a path around [r]. */
    private fun shapePath(r: RectF, extent: Float): Path {
        val corner = AppCorner.fit(unit * extent / density)
        return AppShape.all(corner).getOuterPath(Rect(r.left, r.top, r.right, r.bottom), density).asAndroidPath()
    }

    private fun block(r: RectF, color: Color, extent: Float = 5f) = canvas.drawPath(shapePath(r, extent), paintOf(color, blur))
    private fun pill(x: Float, y: Float, w: Float, h: Float, color: Color) = canvas.drawPath(pill(rect(x, y, w, h)), paintOf(color, blur))
    private fun dot(x: Float, y: Float, radius: Float, color: Color) =
        canvas.drawCircle(content.left + x * unit, content.top + y * unit, radius * unit, paintOf(color, blur))

    /** The title and the bar's round buttons; returns where the body starts. */
    private fun header(actions: Int): Float {
        pill(0f, 0.45f, 7f, 1.1f, text)
        for (i in 0 until actions) {
            val x = width - 1 - i * 2.4f
            dot(x, 1f, 1f, card)
            dot(x, 1f, 0.3f, line)
        }
        return 2.8f
    }

    private fun dashboard(top: Float) {
        var y = top
        val status = rect(0f, y, width, 6.2f)
        val buttonX = width - 3
        val buttonY = y + 3.1f
        block(status, card)
        canvas.save()
        canvas.clipPath(shapePath(status, 5f))
        canvas.drawCircle(content.left + buttonX * unit, content.top + buttonY * unit, unit * 4.6f, paintOf(cs.primary.copy(alpha = 0.1f), blur))
        canvas.restore()
        dot(buttonX, buttonY, 1.8f, cs.primary)
        for (dx in listOf(-0.675f, 0.325f)) pill(buttonX + dx, buttonY - 0.6f, 0.35f, 1.2f, cs.onPrimary)
        pill(1f, y + 0.9f, 3f, 0.7f, line)
        dot(1.9f, y + 3, 0.9f, inset)
        pill(3.5f, y + 2.3f, 5f, 0.9f, text)
        pill(3.5f, y + 3.5f, 2.4f, 0.7f, inset)
        pill(1f, y + 4.8f, 2.4f, 0.7f, line)
        pill(4.6f, y + 4.8f, 3.6f, 0.7f, line)
        y += 6.2f + GAP

        block(rect(0f, y, width, 5.8f), card)
        pill(1f, y + 0.9f, 4.5f, 0.7f, line)
        val tileWidth = (width - 2.6f) / 2
        for (i in 0 until 2) {
            val x = 1 + i * (tileWidth + 0.6f)
            val tile = rect(x, y + 2.1f, tileWidth, 2.9f)
            block(tile, inset, extent = 2.9f)
            pill(x + 0.6f, y + 2.65f, 2.4f, 0.7f, line)
            speedGraph(tile, i * 1.7f, if (i == 0) cs.primary.copy(alpha = 0.5f) else cs.primary)
        }
        y += 5.8f + GAP

        block(rect(0f, y, width, 4.4f), card)
        pill(1f, y + 0.9f, 4f, 0.7f, line)
        val segment = (width - 2.6f) / 3
        for (i in 0 until 3) {
            val x = 1 + i * (segment + 0.3f)
            pill(x, y + 2.1f, segment, 1.6f, if (i == 0) cs.primary else inset)
            dot(x + segment / 2, y + 2.9f, 0.3f, if (i == 0) cs.onPrimary else line)
        }
        y += 4.4f + GAP

        block(rect(0f, y, width, 3f), card)
        dot(1.9f, y + 1.5f, 0.9f, cs.primary)
        pill(3.4f, y + 1.1f, 2.4f, 0.8f, line)
        pill(width - 3.6f, y + 0.8f, 2.6f, 1.4f, cs.primary)
        dot(width - 1.7f, y + 1.5f, 0.55f, cs.onPrimary)
        y += 3 + GAP

        for (i in 0 until 3) {
            block(rect(0f, y, width, 4.5f), card)
            pill(1f, y + 0.9f, 3.5f + i % 2, 0.7f, line)
            y += 4.5f + GAP
        }
    }

    private fun speedGraph(tile: RectF, phase: Float, color: Color) {
        val steps = 16
        val path = Path()
        for (i in 0..steps) {
            val x = tile.left + tile.width() * i / steps
            val y = tile.top + tile.height() * 0.68f + sin(i * 0.9f + phase) * unit * 0.35f
            if (i == 0) path.moveTo(x, y) else path.lineTo(x, y)
        }
        val area = Path(path).apply { lineTo(tile.right, tile.bottom); lineTo(tile.left, tile.bottom); close() }
        canvas.save()
        canvas.clipPath(shapePath(tile, 2.9f))
        canvas.drawPath(area, paintOf(color.copy(alpha = color.alpha * 0.2f), blur))
        canvas.drawPath(path, paintOf(color, blur).apply { style = Paint.Style.STROKE; strokeWidth = unit * 0.15f })
        canvas.restore()
    }

    private fun proxies(top: Float) {
        var y = top
        for (i in 0 until 9) {
            block(rect(0f, y, width, 2.6f), card)
            dot(1.5f, y + 1.3f, 0.8f, inset)
            pill(3f, y + 0.6f, 3f + i % 3, 0.7f, line)
            pill(3f, y + 1.55f, 4f, 0.5f, faint)
            pill(width - 4.4f, y + 1.05f, 1.8f, 0.5f, faint)
            dot(width - 1.3f, y + 1.3f, 0.55f, inset)
            y += 2.6f + GAP
        }
    }

    private fun profiles(top: Float) {
        var y = top
        for (i in 0 until 3) {
            block(rect(0f, y, width, 2.8f), card)
            pill(1f, y + 0.7f, 3.4f - i * 0.6f, 0.75f, line)
            pill(4.8f - i * 0.6f, y + 0.72f, 2.6f, 0.7f, cs.primary.copy(alpha = 0.16f))
            pill(1f, y + 1.7f, 3f, 0.5f, faint)
            pill(width - 4.1f, y + 1.15f, 1.6f, 0.5f, faint)
            if (i == 0) dot(width - 1.4f, y + 1.4f, 0.6f, cs.primary)
            y += 2.8f + GAP
        }
    }

    private fun tools(top: Float) {
        val rowHeight = 2.4f
        var y = top
        for (rows in listOf(4, 7)) {
            pill(0.8f, y + 0.2f, 1.6f + rows * 0.15f, 0.5f, faint)
            y += 1.3f
            block(rect(0f, y, width, rows * rowHeight), card)
            for (i in 0 until rows) {
                val row = y + i * rowHeight
                dot(1.3f, row + rowHeight / 2, 0.45f, line)
                pill(2.6f, row + 0.85f, 4f + (i * 3 + rows) % 4, 0.7f, line)
                if (i < rows - 1) canvas.drawRect(rect(2.6f, row + rowHeight - 0.03f, width - 3.4f, 0.06f), paintOf(faint, blur))
            }
            y += rows * rowHeight + GAP * 2
        }
    }

    companion object {
        const val GAP = 0.6f
    }
}

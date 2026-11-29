package com.prismui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.State
import androidx.compose.runtime.remember
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.Matrix
import androidx.compose.ui.graphics.Path
import androidx.compose.ui.graphics.StrokeCap
import androidx.compose.ui.graphics.StrokeJoin
import androidx.compose.ui.graphics.drawscope.Stroke
import androidx.compose.ui.graphics.drawscope.clipPath
import androidx.compose.ui.graphics.drawscope.clipRect
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.unit.dp
import com.prismui.animation.Easings
import com.prismui.animation.animateTween
import com.prismui.foundation.roundedSuperellipsePath
import kotlin.math.ceil
import kotlin.math.exp
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

/** One share of a [ProportionBar]. */
@Immutable
data class ProportionSegment(val value: Int, val color: Color)

/**
 * Shares of a whole as one pill, each segment as wide as its part, on the
 * track alone while no part comes to a whole percent of it.
 */
@Composable
fun ProportionBar(segments: List<ProportionSegment>, modifier: Modifier = Modifier) {
    val duration = motionDuration(commonDuration)
    val total = segments.sumOf { max(0, it.value) }
    // Whole percents, so the drift between two polls does not replay the
    // animation every time.
    val percents = segments.map {
        if (total == 0) 0.0 else Math.rint(max(0, it.value) * 100.0 / total)
    }
    val track = SurfaceLevel.Inset.colorOf(Theme.colorScheme)
    val empty = percents.all { it == 0.0 }
    val gaps = ArrayList<State<Double>>()
    val flexes = ArrayList<State<Double>>()
    if (!empty) {
        for (i in segments.indices) {
            if (i > 0) {
                val shown = percents[i] > 0 && percents.take(i).any { it > 0 }
                gaps += animateTween(if (shown) PROPORTION_GAP else 0.0, duration, Easings.standard)
            }
            flexes += animateTween(percents[i], duration, Easings.standard)
        }
    }
    // A childless ColoredBox takes the least width it may, so the track alone
    // shows only where the parent stretches it; the Row takes the full width.
    Canvas((if (empty) modifier else modifier.fillMaxWidth()).height(PROPORTION_HEIGHT.dp).exactSizeDp(heightDp = PROPORTION_HEIGHT.toFloat())) {
        val clip = roundedSuperellipsePath(Rect(Offset.Zero, size), AppRadius.full.scaled(density))
        clipPath(clip) {
            if (empty) {
                drawRect(track)
                return@clipPath
            }
            // RenderFlex: the gaps are inflexible, the segments share the rest
            // by their flex; a zero flex is laid out loose and takes no room.
            val gapPx = gaps.map { (it.value * density).toFloat() }
            val flex = flexes.map { (it.value * 100).roundToInt() }
            val totalFlex = flex.sum()
            val free = max(0f, size.width - gapPx.sum())
            var x = 0f
            for (i in segments.indices) {
                if (i > 0) x += gapPx[i - 1]
                val w = if (flex[i] > 0 && totalFlex > 0) free * flex[i] / totalFlex else 0f
                if (w > 0f) drawRect(segments[i].color, Offset(x, 0f), Size(w, size.height))
                x += w
            }
        }
    }
}

private const val PROPORTION_GAP = 2.0
private const val PROPORTION_HEIGHT = 8

/** A rolling, smoothed line over its baseline, filled faintly below. */
@Composable
fun LineChart(
    values: List<Double>,
    revision: Int,
    capacity: Int,
    minScale: Double,
    color: Color,
    baselineRatio: Double,
    modifier: Modifier = Modifier,
) {
    require(capacity > 1)
    require(minScale > 0)
    val length = capacity + ChartSeries.radius + 1
    val holder = remember { arrayOfNulls<Any>(3) }
    val prev = holder[0] as ChartSeries?
    val prevRevision = holder[1] as Int?
    val prevCapacity = holder[2] as Int?
    val series = if (prev == null || prevRevision == null || prevCapacity == null) {
        ChartSeries.of(values, length)
    } else {
        val appended = revision - prevRevision
        when {
            capacity != prevCapacity || appended < 0 || appended > values.size -> ChartSeries.of(values, length)
            appended > 0 -> prev.append(values.subList(values.size - appended, values.size))
            else -> prev
        }
    }
    holder[0] = series
    holder[1] = revision
    holder[2] = capacity
    Canvas(modifier.fillMaxSize().graphicsLayer()) {
        val stroke = 2f * density
        val step = size.width / (capacity - 1)
        val baseline = size.height * baselineRatio.toFloat()
        val heights = series.heights
        val slopes = ChartSeries.slopesOf(heights)
        val firstX = size.width - (heights.size - 1) * step
        // Built in logical px like Flutter, so the curve keeps its shape.
        var x = firstX
        var y = -heights[0].toFloat()
        val curve = Path().apply { moveTo(x, y) }
        var minY = y
        for (i in 1 until heights.size) {
            val nextX = x + step
            val nextY = -heights[i].toFloat()
            curve.cubicTo(
                x + step / 3, y - slopes[i - 1].toFloat() / 3,
                nextX - step / 3, nextY + slopes[i].toFloat() / 3,
                nextX, nextY,
            )
            x = nextX
            y = nextY
        }
        minY = curve.getBounds().top
        val top = max(minScale.toFloat(), -minY)
        val yScale = (baseline - stroke) / top
        val m = Matrix().apply {
            translate(0f, baseline)
            scale(1f, yScale)
        }
        curve.transform(m)
        val area = Path().apply {
            addPath(curve)
            lineTo(x, size.height)
            lineTo(firstX, size.height)
            close()
        }
        clipRect {
            drawPath(area, color.copy(alpha = color.alpha * 0.14f))
            drawPath(curve, color, style = Stroke(width = stroke, cap = StrokeCap.Round, join = StrokeJoin.Round))
        }
    }
}

private class ChartSeries private constructor(val values: List<Double>) {
    val heights: List<Double> = List(values.size) { blurAt(values, it) }

    fun append(samples: List<Double>): ChartSeries {
        val next = values + samples
        return ChartSeries(next.subList(next.size - values.size, next.size))
    }

    companion object {
        private const val SIGMA = 1.5
        val radius = ceil(SIGMA * 2.5).toInt()
        private val kernel = DoubleArray(radius + 1) { d -> exp(-d * d / (2 * SIGMA * SIGMA)) }

        fun of(window: List<Double>, length: Int): ChartSeries {
            val count = min(window.size, length)
            val out = MutableList(length) { 0.0 }
            for (i in 0 until count) out[length - count + i] = window[window.size - count + i]
            return ChartSeries(out)
        }

        private fun blurAt(values: List<Double>, i: Int): Double {
            var sum = 0.0
            var weight = 0.0
            val from = max(i - radius, 0)
            val to = min(i + radius, values.size - 1)
            for (j in from..to) {
                val w = kernel[kotlin.math.abs(j - i)]
                sum += w * values[j]
                weight += w
            }
            return sum / weight
        }

        /** Catmull-Rom slopes, clamped so no control point and no curve dips below 0. */
        fun slopesOf(values: List<Double>): List<Double> {
            val last = values.size - 1
            return List(values.size) { i ->
                if (i == 0 || i == last) 0.0
                else ((values[i + 1] - values[i - 1]) / 2).coerceIn(-3 * values[i], 3 * values[i])
            }
        }
    }
}

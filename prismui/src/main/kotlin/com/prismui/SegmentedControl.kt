package com.prismui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxHeight
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.offset
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.drawBehind
import androidx.compose.ui.geometry.Offset
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.layout.layout
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import androidx.compose.ui.unit.dp
import com.prismui.animation.Curves
import com.prismui.animation.animateTween
import kotlin.math.ceil
import kotlin.math.roundToInt

/** Button sizes shared by tonal buttons and sized segmented controls. */
enum class TonalButtonSize(val button: Float, val icon: Float) {
    Bar(44f, 24f),
    Docked(BottomInsetScope.dockedSearchHeight, 24f),
    Section(36f, 20f),
    Compact(32f, 20f),
}

private const val SLIDE_DURATION = 250L
private val slideCurve = Curves.easeOutCubic

/** A row of segments with a sliding thumb under the chosen one. */
@Composable
fun <T> SegmentedControl(
    segments: List<Pair<T, String>>,
    value: T,
    onChanged: (T) -> Unit,
    modifier: Modifier = Modifier,
    /** Stands as tall as this button size, each segment as wide as its label. */
    size: TonalButtonSize? = null,
    /** Shares the width equally at [size]'s height. */
    stretches: Boolean = false,
) {
    require(!stretches || size != null) { "only a sized control stretches" }
    val cs = Theme.colorScheme
    val count = segments.size
    val index = segments.indexOfFirst { it.first == value }
    val labelStyle = if (size == TonalButtonSize.Compact) AppTextStyle.Footnote else AppTextStyle.Subheadline
    val regular = labelStyle.of(emphasized = false).let { if (size == null) it else it.toTabular }
    val emphasized = labelStyle.of(emphasized = true).let { if (size == null) it else it.toTabular }
    val inset = if (size == null) 4f else 2f
    val labelInset = if (size == TonalButtonSize.Compact) 10 else 14
    val measure = rememberMeasure()
    val widths: List<Int>? = if (size != null && !stretches) {
        segments.map { (_, label) -> ceil(measure.textSize(label, emphasized).width).toInt() + 2 * labelInset }
    } else null
    val shares = widths ?: List(count) { 1 }
    val whole = shares.sum()
    val density = LocalDensity.current.density
    val level = raisedSurfaceLevel

    val spanLeft = if (index >= 0) animateTween(shares.take(index).sum().toDouble() / whole, motionDuration(SLIDE_DURATION), slideCurve) else null
    val spanWidth = if (index >= 0) animateTween(shares[index].toDouble() / whole, motionDuration(SLIDE_DURATION), slideCurve) else null

    val heightDp = size?.button ?: viewSwitcherHeight
    val exact = remember { ExactSize() }
    // Container(padding: inset, shape: full) → Stack(thumb, Row of Expanded segments).
    Layout(
        modifier = modifier.exactSize(exact).drawBehind {
            drawPath(AppShape.full.getOuterPath(Rect(Offset.Zero, this.size), density), level.colorOf(cs))
            if (spanLeft != null && spanWidth != null) {
                val i = inset * density
                val ew = if (exact.width >= 0) exact.width else this.size.width
                val innerW = ew - 2 * i
                val l = i + (innerW * spanLeft.value).toFloat()
                val w = (innerW * spanWidth.value).toFloat()
                val rect = Rect(l, i, l + w, this.size.height - i)
                drawPath(AppShape.full.getOuterPath(rect, density), cs.primary)
            }
        },
        content = {
            segments.forEachIndexed { _, (option, label) ->
                val selected = option == value
                PressSurface(
                    fill = Colors.Transparent,
                    shape = AppShape.full,
                    look = if (selected) PressLook.None else PressLook.Ink,
                    ringStandsOff = selected,
                    selected = selected,
                    childFills = true,
                    onPressed = if (selected) ({}) else ({ onChanged(option) }),
                ) {
                    ExactAlign {
                        AnimatedDefaultTextStyle(
                            (if (selected) emphasized else regular).copy(color = if (selected) cs.onPrimary else cs.onSurfaceVariant),
                            motionDuration(SLIDE_DURATION),
                        ) { Text(label, maxLines = 1, overflow = TextOverflow.Ellipsis) }
                    }
                }
            }
        },
    ) { ms, c ->
        val i = inset * density
        val ew = if (widths != null) (whole + 2 * inset) * density else c.maxWidth.toFloat()
        val eh = heightDp * density
        exact.width = ew
        exact.height = eh
        val innerW = ew - 2 * i
        val innerH = eh - 2 * i
        var x = i
        val placed = ms.mapIndexed { idx, m ->
            val sw = innerW * shares[idx] / whole
            val p = m.measureExact(ExactConstraints.tight(sw, innerH))
            val at = x
            x += sw
            p to at
        }
        layout(ew.roundToInt().coerceIn(c.minWidth, c.maxWidth), eh.roundToInt()) {
            for ((p, at) in placed) placeExact(p, at, i)
        }
    }
}

/** Takes the parent's full size without counting toward it. */
fun Modifier.matchParentSizeCompat(): Modifier = this.then(
    Modifier.layout { measurable, constraints ->
        val p = measurable.measure(Constraints.fixed(constraints.maxWidth.coerceAtLeast(0).let { if (it == Constraints.Infinity) 0 else it }, constraints.maxHeight.let { if (it == Constraints.Infinity) 0 else it }))
        layout(0, 0) { p.place(0, 0) }
    },
)

package com.prismui

import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.PaddingValues
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.LazyListState
import androidx.compose.foundation.lazy.itemsIndexed
import androidx.compose.foundation.lazy.rememberLazyListState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.IntOffset
import com.prismui.animation.AnimationController
import com.prismui.animation.AnimationStatus
import com.prismui.animation.Curves
import com.prismui.animation.CurvedAnimation
import com.prismui.animation.DoubleAnimation
import kotlin.math.roundToInt

private const val KEYED_DEFAULT_DURATION = 300L

// Rows sized towards zero all fit the viewport, so each one is laid out.
private const val MAX_ANIMATED_CHANGES = 50

private enum class RowPhase { Settled, Entering, Leaving }

private class KeyedEntry<T>(val key: Any, var item: T) {
    var phase = RowPhase.Settled
}

/**
 * A lazily built vertical list that diffs [items] by key: removed items
 * collapse out, inserted items grow in, and items whose key survives slide
 * from their previous slot to the new one.
 */
@Composable
fun <T> KeyedAnimatedList(
    items: List<T>,
    keyOf: (T) -> Any,
    modifier: Modifier = Modifier,
    state: LazyListState = rememberLazyListState(),
    separator: (@Composable () -> Unit)? = null,
    contentPadding: PaddingValues = PaddingValues(),
    durationMillis: Long = KEYED_DEFAULT_DURATION,
    itemContent: @Composable (T) -> Unit,
) {
    val scope = rememberCoroutineScope()
    val entries = remember { mutableStateOf(items.map { KeyedEntry(keyOf(it), it) }) }
    val previous = remember { arrayOf<List<T>>(items) }
    // One controller drives every row entering or leaving in an update.
    val transition = remember { AnimationController(scope, 0.0, durationMillis) }
    val entering = remember { CurvedAnimation(transition, Curves.easeOutCubic) }
    val leaving = remember { CurvedAnimation(ReverseAnimation(transition), Curves.easeInCubic) }
    transition.durationMillis = durationMillis

    fun settle() {
        val kept = entries.value.filter { it.phase != RowPhase.Leaving }
        kept.forEach { it.phase = RowPhase.Settled }
        entries.value = kept
    }
    DisposableEffect(Unit) {
        val l: (AnimationStatus) -> Unit = { if (it == AnimationStatus.Completed) settle() }
        transition.addStatusListener(l)
        onDispose { transition.removeStatusListener(l); transition.dispose() }
    }

    if (previous[0] !== items) {
        previous[0] = items
        if (transition.isAnimating) { transition.stop(); settle() }
        val old = entries.value
        val oldByKey = old.associateBy { it.key }
        val newKeys = items.map(keyOf).toSet()
        val inserted = newKeys.count { it !in oldByKey }
        val removed = old.count { it.key !in newKeys }
        if (inserted + removed > MAX_ANIMATED_CHANGES) {
            transition.stop()
            entries.value = items.map { KeyedEntry(keyOf(it), it) }
        } else {
            val removedBefore = HashMap<Any, List<KeyedEntry<T>>>()
            var pending = ArrayList<KeyedEntry<T>>()
            for (e in old) {
                if (e.key in newKeys) {
                    if (pending.isNotEmpty()) { removedBefore[e.key] = pending; pending = ArrayList() }
                } else {
                    e.phase = RowPhase.Leaving
                    pending.add(e)
                }
            }
            val next = ArrayList<KeyedEntry<T>>()
            for (item in items) {
                val k = keyOf(item)
                removedBefore[k]?.let { next.addAll(it) }
                val existing = oldByKey[k]
                if (existing == null) next.add(KeyedEntry(k, item).also { it.phase = RowPhase.Entering })
                else { existing.item = item; next.add(existing) }
            }
            next.addAll(pending)
            entries.value = next
            if (next.any { it.phase != RowPhase.Settled }) transition.forward(from = 0.0)
        }
    }

    val list = entries.value
    LazyColumn(modifier = modifier, state = state, contentPadding = contentPadding) {
        itemsIndexed(list, key = { _, e -> e.key }) { index, e ->
            val animation: DoubleAnimation? = when (e.phase) {
                RowPhase.Settled -> null
                RowPhase.Entering -> entering
                RowPhase.Leaving -> leaving
            }
            RowPresence(
                animation,
                Modifier.animateItem(
                    fadeInSpec = null,
                    fadeOutSpec = null,
                    placementSpec = tween(durationMillis.toInt(), easing = { Curves.easeOutCubic.transform(it.toDouble()).toFloat() }),
                ),
            ) {
                if (separator != null && index < list.size - 1) {
                    FlutterColumn(crossAxisAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                        itemContent(e.item)
                        separator()
                    }
                } else itemContent(e.item)
            }
        }
    }
}

/** ClipRect → Align(topCenter, heightFactor: value) → Fade, for a row coming or going. */
@Composable
private fun RowPresence(animation: DoubleAnimation?, modifier: Modifier, content: @Composable () -> Unit) {
    val exact = remember { ExactSize() }
    Layout(
        content = { ExactBox(Modifier.graphicsLayer { alpha = (animation?.value ?: 1.0).toFloat().coerceIn(0f, 1f) }) { content() } },
        // A settled row's focus ring reaches past its bounds.
        modifier = modifier.exactSize(exact).then(if (animation != null) Modifier.clipToBounds() else Modifier),
    ) { ms, c ->
        val p = ms.first().measureExact(ExactConstraints.take(c).loosen())
        val f = (animation?.value ?: 1.0).coerceIn(0.0, 1.0).toFloat()
        val cw = p.exactWidth(p.width)
        val h = p.exactHeight(p.height) * f
        val w = maxOf(cw, c.minWidth.toFloat())
        exact.width = w
        exact.height = h
        layout(w.roundToInt(), h.roundToInt()) { placeExact(p, (w - cw) / 2, 0f) }
    }
}

@Suppress("unused") private val unusedOffset = IntOffset.Zero

package com.prismui

import androidx.compose.foundation.Canvas
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.DisposableEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Rect
import androidx.compose.ui.graphics.TransformOrigin
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.input.pointer.PointerEventPass
import androidx.compose.ui.input.pointer.pointerInput
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.platform.TextToolbar
import androidx.compose.ui.platform.TextToolbarStatus
import androidx.compose.ui.semantics.Role
import androidx.compose.ui.semantics.contentDescription
import androidx.compose.ui.semantics.role
import androidx.compose.ui.semantics.semantics
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Constraints
import com.prismui.animation.Curves
import com.prismui.animation.CurvedAnimation
import com.prismui.animation.AnimationController
import com.prismui.animation.SpringCurve
import com.prismui.animation.SpringDescription
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.navigation.NavigatorState
import com.prismui.navigation.Route
import kotlin.math.ceil
import androidx.compose.foundation.gestures.detectTapGestures
import kotlinx.coroutines.launch
import kotlinx.coroutines.cancelChildren
import kotlin.math.max
import kotlin.math.min
import kotlin.math.roundToInt

// Measured on UIEditMenuInteraction of iOS 27 (iPhone 17 Pro).
private const val BAR_HEIGHT = 44f
private const val BAR_INSET = 4f
private const val CELL_PADDING = 16f
private const val CELL_PRESS_INSET = 2f
private const val CELL_PRESS_HEIGHT = 32f
private const val SEPARATOR_HEIGHT = 18f
private const val CHEVRON_SIZE = 36f
private const val MARGIN = 16f
private const val LINE_GAP = 15f
private const val CLOSED_SCALE = 0.2f
private const val CARD_WIDTH = 250f
private const val CARD_ROW_HEIGHT = 42f
private const val CARD_INSET = 8f
private const val CARD_ROW_PADDING = 12f
private val CARD_CORNER = AppCorner.md + CARD_INSET

private val openCurve = SpringCurve(SpringDescription(1.0, 522.9, 38.87), 0.405)
private val unfoldCurve = SpringCurve(SpringDescription(1.0, 300.0, 30.0), 0.45)
private val pressOnly = StateOverlay(hovered = false, pressed = true)

/**
 * The menu a touch selection opens, a capsule of labels beside the selection
 * that unfolds into a card when they do not all fit. [selection] is in the
 * navigator's coordinates. Picking an item only runs it; the selection's
 * owner decides what follows.
 */
class EditMenuRoute(items: List<PopupMenuItem>, selection: Rect) : Route<Unit>() {
    override val opaque = false
    override val transitionDurationMillis = 405L
    override val reverseTransitionDurationMillis = 150L

    var items by mutableStateOf(items)
    var selection by mutableStateOf(selection)

    internal fun dismiss() { if (isCurrent) navigator.pop() }

    @Composable
    override fun BuildPage() = EditMenu(this)
}

@Composable
private fun EditMenu(route: EditMenuRoute) {
    val scope = rememberCoroutineScope()
    val unfold = remember { AnimationController(scope, 0.0, 450L) }
    val unfolded = remember { CurvedAnimation(unfold, unfoldCurve) }
    val opened = remember { CurvedAnimation(route.controller, openCurve, Curves.easeIn) }
    DisposableEffect(Unit) { onDispose { unfold.dispose() } }
    var lastItems by remember { mutableStateOf(route.items) }
    if (lastItems !== route.items) { lastItems = route.items; unfold.value = 0.0 }
    val cs = Theme.colorScheme
    val style = AppTextStyle.Subheadline.of()
    val measure = rememberMeasure()
    val items = route.items
    val widths = items.map { ceil(measure.textSize(it.label, style).width) + 2 * CELL_PADDING }
    val padding = mediaPadding
    val insets = viewInsets
    Box(
        Modifier.fillMaxSize().pointerInput(Unit) {
            // A touch anywhere else closes the menu and still reaches what it lands on.
            awaitPointerEventScope {
                while (true) {
                    val e = awaitPointerEvent(PointerEventPass.Final)
                    if (e.changes.any { it.pressed && !it.previousPressed && !it.isConsumed }) route.dismiss()
                }
            }
        },
    ) {
        SurfaceScope(SurfaceLevel.floatingOf(cs)) {
            val exact = remember { ExactSize() }
            Layout(
                modifier = Modifier.fillMaxSize(),
                content = {
                    MenuPane(route, opened, unfolded, unfold, widths, style)
                },
            ) { ms, c ->
                val d = density
                val wDp = c.maxWidth / d
                val hDp = c.maxHeight / d
                val area = Rect(MARGIN, padding.top, max(wDp - MARGIN, MARGIN), max(hDp - max(padding.bottom, insets.bottom), padding.top))
                val geo = menuGeometry(route.selection, area, widths, items.size)
                val o = opened.value.toFloat()
                val u = unfolded.value.toFloat()
                val width = lerp(geo.barWidth, geo.cardWidth, u)
                val height = lerp(BAR_HEIGHT, geo.cardHeight, u)
                val left = lerp(geo.barLeft, geo.cardLeft, u)
                val top = lerp(geo.barTop, geo.cardTop, u)
                val p = ms.first().measure(Constraints.fixed((width * d).roundToInt(), (height * d).roundToInt()))
                exact.width = c.maxWidth.toFloat()
                layout(c.maxWidth, c.maxHeight) {
                    p.placeWithLayer((left * d).roundToInt(), (top * d).roundToInt()) {
                        val s = CLOSED_SCALE + (1 - CLOSED_SCALE) * o
                        scaleX = s
                        scaleY = s
                        transformOrigin = TransformOrigin(0.5f, if (geo.below) 0f else 1f)
                        alpha = o.coerceIn(0f, 1f)
                    }
                }
            }
        }
    }
}

private class MenuGeometry(
    val barWidth: Float, val barLeft: Float, val barTop: Float, val below: Boolean,
    val cardWidth: Float, val cardHeight: Float, val cardLeft: Float, val cardTop: Float, val count: Int,
)

private fun fittingCells(widths: List<Float>, maxWidth: Float): Int {
    val total = widths.sum() + 2 * BAR_INSET
    if (total <= maxWidth) return widths.size
    var used = 2 * BAR_INSET + CHEVRON_SIZE
    var count = 0
    for (w in widths) {
        if (used + w > maxWidth) break
        used += w
        count++
    }
    return max(count, 1)
}

private fun clampTo(v: Float, low: Float, high: Float) = max(low, min(v, max(low, high)))
private fun lerp(a: Float, b: Float, t: Float) = a + (b - a) * t

private fun menuGeometry(selection: Rect, area: Rect, widths: List<Float>, itemCount: Int): MenuGeometry {
    val count = fittingCells(widths, area.width)
    val fits = count == widths.size
    val barWidth = if (fits) widths.sum() + 2 * BAR_INSET
    else min(area.width, widths.take(count).sum() + 2 * BAR_INSET + CHEVRON_SIZE)
    val topBelow = selection.bottom + LINE_GAP
    val topAbove = selection.top - LINE_GAP - BAR_HEIGHT
    val wantsBelow = selection.center.y < area.center.y
    val below = if (wantsBelow) topBelow + BAR_HEIGHT <= area.bottom || topAbove < area.top
    else topAbove < area.top && topBelow + BAR_HEIGHT <= area.bottom
    val barTop = clampTo(if (below) topBelow else topAbove, area.top, area.bottom - BAR_HEIGHT)
    val barLeft = clampTo(selection.center.x - barWidth / 2, area.left, area.right - barWidth)
    val cardHeight = min(itemCount * CARD_ROW_HEIGHT + 2 * CARD_INSET, area.height)
    val cardWidth = min(CARD_WIDTH, area.width)
    val cardLeft = clampTo(selection.center.x - cardWidth / 2, area.left, area.right - cardWidth)
    val cardTop = clampTo(barTop, area.top, area.bottom - cardHeight)
    return MenuGeometry(barWidth, barLeft, barTop, below, cardWidth, cardHeight, cardLeft, cardTop, count)
}

@Composable
private fun MenuPane(
    route: EditMenuRoute,
    opened: CurvedAnimation,
    unfolded: CurvedAnimation,
    unfold: AnimationController,
    widths: List<Float>,
    style: androidx.compose.ui.text.TextStyle,
) {
    val cs = Theme.colorScheme
    val u = unfolded.value.toFloat()
    val corner = lerp(BAR_HEIGHT / 2, CARD_CORNER, u)
    val pane: @Composable (@Composable () -> Unit) -> Unit = if (LocalLiquidGlass.current.enabled) ({ child ->
        LiquidGlass(
            LiquidGlassStyle.editMenu(cs),
            borderRadius = com.prismui.foundation.CornerRadii.all(corner),
            shadows = listOf(com.prismui.foundation.BoxShadow(cs.shadow.copy(alpha = 0.04f), androidx.compose.ui.geometry.Offset(0f, 2f), 8f)),
            hold = true,
        ) { child() }
    }) else ({ child ->
        Surface(
            color = SurfaceLevel.floatingOf(cs).colorOf(cs),
            shadowColor = cs.shadow.copy(alpha = 0.6f),
            elevation = 3f,
            shape = AppShape.all(corner),
        ) { child() }
    })
    pane {
        Box(Modifier.fillMaxSize()) {
            val items = route.items
            val count = fittingCells(widths, Float.POSITIVE_INFINITY).let { _ ->
                // The bar shows what fits the pane's own width.
                widths.size
            }
            @Suppress("UNUSED_VARIABLE") val unusedCount = count
            if (u < 1f) {
                Box(Modifier.graphicsLayer { alpha = (1 - u).coerceIn(0f, 1f) }) {
                    MenuBar(items, widths, style, onUnfold = { unfold.forward() })
                }
            }
            if (u > 0f) {
                Box(Modifier.graphicsLayer { alpha = u.coerceIn(0f, 1f) }) { MenuCard(items) }
            }
        }
    }
    @Suppress("UNUSED_VARIABLE") val unusedOpened = opened
}

/** The capsule: as many labels as fit, a chevron to unfold the rest. */
@Composable
private fun MenuBar(items: List<PopupMenuItem>, widths: List<Float>, style: androidx.compose.ui.text.TextStyle, onUnfold: () -> Unit) {
    val cs = Theme.colorScheme
    val divider = DividerDefaults.color()
    val strings = UiStrings.current
    Layout(
        content = {
            items.forEachIndexed { i, item ->
                // The highlight is smaller than the cell, the target is not.
                ExactBox(Modifier.pointerInput(item) { detectTapGestures { item.onPressed?.invoke() } }) {
                    ExactAlign {
                        Padded(EdgeInsets(CELL_PRESS_INSET, 0f, CELL_PRESS_INSET, 0f)) {
                            SizedBoxExact(heightDp = CELL_PRESS_HEIGHT) {
                                PressRegion(onTap = { item.onPressed?.invoke() }, canRequestFocus = false, shape = AppShape.full, overlay = pressOnly) {
                                    ExactAlign { Text(item.label, style = style, maxLines = 1) }
                                }
                            }
                        }
                    }
                }
            }
            items.forEach { _ -> Canvas(Modifier) { drawRect(divider) } }
            Box(Modifier.semantics { role = Role.Button; contentDescription = strings.more }) {
                SizedBoxExact(widthDp = CHEVRON_SIZE, heightDp = CHEVRON_SIZE) {
                    PressRegion(
                        onTap = onUnfold,
                        canRequestFocus = false,
                        excludeFromSemantics = true,
                        shape = AppShape.circle,
                        fill = cs.onSurface.copy(alpha = 0.05f),
                        overlay = pressOnly,
                    ) { ExactAlign { GlyphIcon(Glyphs.chevronForward, size = 18f) } }
                }
            }
        },
    ) { ms, c ->
        val d = density
        val inset = BAR_INSET * d
        val maxW = c.maxWidth.toFloat()
        // The pane is laid out at whole pixels; a total within one of it still fits.
        val count = fittingCells(widths, (maxW + 1f) / d)
        val h = c.maxHeight.toFloat()
        val cells = ms.take(items.size).mapIndexed { i, m ->
            if (i < count) m.measureExact(ExactConstraints.tight(widths[i] * d, h)) else null
        }
        val seps = ms.subList(items.size, items.size * 2).map { it.measure(Constraints.fixed(1, (SEPARATOR_HEIGHT * d).roundToInt())) }
        val chevron = if (count < items.size) ms[items.size * 2].measure(Constraints()) else null
        layout(c.maxWidth, c.maxHeight) {
            var x = inset
            cells.forEachIndexed { i, p ->
                if (p == null) return@forEachIndexed
                if (i > 0) placeExact(seps[i], x - 0.5f, (h - SEPARATOR_HEIGHT * d) / 2)
                placeExact(p, x, 0f)
                x += widths[i] * d
            }
            if (chevron != null) placeExact(chevron, maxW - inset - chevron.width, (h - chevron.height) / 2)
        }
    }
}

/** The unfolded card: every item a row with its glyph. */
@Composable
private fun MenuCard(items: List<PopupMenuItem>) {
    val style = AppTextStyle.Body.of()
    Padded(EdgeInsets.all(CARD_INSET)) {
        FlutterColumn(stretch = true) {
            for (item in items) {
                SizedBoxExact(heightDp = CARD_ROW_HEIGHT) {
                    PressRegion(onTap = { item.onPressed?.invoke() }, canRequestFocus = false, shape = AppShape.all(AppCorner.md), overlay = pressOnly) {
                        Padded(EdgeInsets(CARD_ROW_PADDING, 0f, CARD_ROW_PADDING, 0f)) {
                            ExpandedRow(
                                leading = {
                                    val g = item.glyph
                                    if (g != null) FlutterRow(spacing = 12f) { GlyphIcon(g, size = 20f) }
                                },
                                spacing = if (item.glyph != null) 12f else 0f,
                                expanded = { Text(item.label, style = style, maxLines = 1, overflow = TextOverflow.Ellipsis) },
                            ) {}
                        }
                    }
                }
            }
        }
    }
}

/**
 * The selection menu of every text field in place of the platform's toolbar:
 * iOS's edit menu, pushed on [navigator] as a route.
 */
class PrismTextToolbar(private val navigator: NavigatorState, private val strings: () -> UiLocalizations) : TextToolbar {
    private var route: EditMenuRoute? = null

    override val status: TextToolbarStatus
        get() = if (route != null) TextToolbarStatus.Shown else TextToolbarStatus.Hidden

    override fun showMenu(
        rect: Rect,
        onCopyRequested: (() -> Unit)?,
        onPasteRequested: (() -> Unit)?,
        onCutRequested: (() -> Unit)?,
        onSelectAllRequested: (() -> Unit)?,
    ) {
        val s = strings()
        val items = buildList {
            onCutRequested?.let { add(PopupMenuItem(s.cut, glyph = Glyphs.cut, onPressed = it)) }
            onCopyRequested?.let { add(PopupMenuItem(s.copy, glyph = Glyphs.copy, onPressed = it)) }
            onPasteRequested?.let { add(PopupMenuItem(s.paste, glyph = Glyphs.paste, onPressed = it)) }
            onSelectAllRequested?.let { add(PopupMenuItem(s.selectAll, glyph = Glyphs.selectAll, onPressed = it)) }
        }
        val selection = rect.let { Rect(it.left / densityOf(), it.top / densityOf(), it.right / densityOf(), it.bottom / densityOf()) }
        if (items.isEmpty()) { hide(); return }
        val r = route
        if (r != null && r.isActive) {
            r.items = items
            r.selection = selection
            return
        }
        val next = EditMenuRoute(items, selection)
        route = next
        navigator.push(next)
        navigator.scope.launch {
            next.completer.await()
            if (route === next) route = null
        }
    }

    override fun hide() {
        val r = route ?: return
        route = null
        if (r.isCurrent) navigator.pop() else if (r.isActive) navigator.removeRoute(r)
    }

    internal var density = 1f
    private fun densityOf() = density
}

/**
 * Compose's text context menu (toolbar flavor) as the edit menu: the field's
 * cut, copy, paste and select all, pushed on [navigator] beside the selection
 * for as long as Compose shows the menu.
 */
class PrismTextContextMenuProvider(
    private val navigator: NavigatorState,
    private val strings: () -> UiLocalizations,
) : androidx.compose.foundation.text.contextmenu.provider.TextContextMenuProvider {
    internal var coordinates: androidx.compose.ui.layout.LayoutCoordinates? = null
    internal var density = 1f

    override suspend fun showTextContextMenu(
        dataProvider: androidx.compose.foundation.text.contextmenu.provider.TextContextMenuDataProvider,
    ) {
        val coords = coordinates ?: return
        var route: EditMenuRoute? = null
        val closed = kotlinx.coroutines.CompletableDeferred<Unit>()
        val session = object : androidx.compose.foundation.text.contextmenu.data.TextContextMenuSession {
            override fun close() { closed.complete(Unit) }
        }
        fun itemsOf(data: androidx.compose.foundation.text.contextmenu.data.TextContextMenuData): List<PopupMenuItem> {
            val s = strings()
            val keys = androidx.compose.foundation.text.contextmenu.data.TextContextMenuKeys
            return data.components.mapNotNull { c ->
                val item = c as? androidx.compose.foundation.text.contextmenu.data.TextContextMenuItem ?: return@mapNotNull null
                val run = { item.onClick(session) }
                when (c.key) {
                    keys.CutKey -> PopupMenuItem(s.cut, glyph = Glyphs.cut, onPressed = run)
                    keys.CopyKey -> PopupMenuItem(s.copy, glyph = Glyphs.copy, onPressed = run)
                    keys.PasteKey -> PopupMenuItem(s.paste, glyph = Glyphs.paste, onPressed = run)
                    keys.SelectAllKey -> PopupMenuItem(s.selectAll, glyph = Glyphs.selectAll, onPressed = run)
                    SelectWordKey -> PopupMenuItem(s.select, glyph = Glyphs.selectAll, onPressed = run)
                    else -> null
                }
            }.let { list ->
                // Flutter lists select before select all.
                val word = list.firstOrNull { it.label == s.select }
                if (word == null) list else (list - word).let { rest ->
                    val all = rest.indexOfFirst { it.label == s.selectAll }
                    if (all < 0) rest + word else rest.take(all) + word + rest.drop(all)
                }
            }
        }
        fun boundsDp(): Rect {
            val b = dataProvider.contentBounds(coords)
            val d = density
            return Rect(b.left / d, b.top / d, b.right / d, b.bottom / d)
        }
        try {
            kotlinx.coroutines.coroutineScope {
                launch {
                    androidx.compose.runtime.snapshotFlow { itemsOf(dataProvider.data()) to boundsDp() }.collect { (items, bounds) ->
                        val r = route
                        if (items.isEmpty()) { closed.complete(Unit); return@collect }
                        if (r == null) {
                            val next = EditMenuRoute(items, bounds)
                            route = next
                            navigator.push(next)
                            launch { next.completer.await(); closed.complete(Unit) }
                        } else {
                            r.items = items
                            r.selection = bounds
                        }
                    }
                }
                closed.await()
                coroutineContext[kotlinx.coroutines.Job]?.cancelChildren()
            }
        } catch (_: kotlinx.coroutines.CancellationException) {
        } finally {
            val r = route
            if (r != null) {
                if (r.isCurrent) navigator.pop() else if (r.isActive) navigator.removeRoute(r)
            }
        }
    }
}

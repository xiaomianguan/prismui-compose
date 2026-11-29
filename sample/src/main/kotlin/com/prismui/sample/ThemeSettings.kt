package com.prismui.sample

import androidx.compose.animation.Crossfade
import androidx.compose.animation.animateContentSize
import androidx.compose.animation.core.Animatable
import androidx.compose.animation.core.CubicBezierEasing
import androidx.compose.animation.core.animateFloatAsState
import androidx.compose.animation.core.tween
import androidx.compose.foundation.isSystemInDarkTheme
import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.BoxWithConstraints
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.aspectRatio
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.layout.widthIn
import androidx.compose.ui.draw.drawBehind
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.alpha
import androidx.compose.ui.draw.scale
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.platform.LocalDensity
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.Density
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.animation.Curves
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.navigation.navigator
import kotlinx.coroutines.launch
import kotlin.math.floor
import kotlin.math.max
import kotlin.math.roundToInt

/** FlClash's ThemeView: every option of its theme page, in its order. */
@Composable
fun ThemeSettingsPage() {
    PageScaffold(
        "Theme",
        bodyPadding = EdgeInsets(0f, appBarInset, 0f, 32f + bottomInset),
        spacing = infoSectionSpacing,
    ) {
        ThemeLivePreview()
        ThemeModeItem()
        PureBlackItem()
        PrimaryColorItem()
        NavigationBarItem()
        TabAnimationItem()
        LiquidGlassItem()
        FontFamilyItem()
        TextScaleItem()
    }
}

private class PreviewChoice<T>(val value: T, val label: String, val pictogram: @Composable () -> Unit)

/** A header and a group of rows, each led by a sketch of what it picks. */
@Composable
private fun <T> PreviewChoiceGroup(info: Info, choices: List<PreviewChoice<T>>, value: T, onChanged: (T) -> Unit) {
    FlutterColumn(stretch = true) {
        InfoHeader(info)
        Padded(ListInsets.current.page(top = infoSectionContentGap)) {
            ListGroup(choices.size) { i ->
                val c = choices[i]
                val selected = c.value == value
                DecorationListItem(
                    title = { Text(c.label) },
                    leading = { c.pictogram() },
                    isSelected = selected,
                    trailing = if (selected) ({ SelectionCheck() }) else null,
                    onPressed = { onChanged(c.value) },
                )
            }
        }
    }
}

/** The brightness the app now shows. */
@Composable
private fun shownBrightness(mode: ThemeMode): Brightness = when (mode) {
    ThemeMode.Light -> Brightness.Light
    ThemeMode.Dark -> Brightness.Dark
    ThemeMode.System -> if (isSystemInDarkTheme()) Brightness.Dark else Brightness.Light
}

private val SampleSettings.glassOn get() = liquidGlass != LiquidGlassMode.None

/** The home page as the settings will draw it; its destinations can be tapped to try the tab animation. */
@Composable
private fun ThemeLivePreview() {
    val s = LocalSettings.current
    val seed = LocalSystemSeed.current
    val target = s.colorSchemeOf(shownBrightness(s.themeMode), seed)
    val scope = rememberCoroutineScope()
    // The scheme eases to each new one, as a TweenAnimationBuilder does.
    var from by remember { mutableStateOf(target) }
    var to by remember { mutableStateOf(target) }
    val schemeT = remember { Animatable(1f) }
    LaunchedEffect(target) {
        if (target === to) return@LaunchedEffect
        from = ColorScheme.lerp(from, to, schemeT.value)
        to = target
        schemeT.snapTo(0f)
        schemeT.animateTo(1f, tween(300))
    }
    val scheme = if (schemeT.value >= 1f) to else ColorScheme.lerp(from, to, schemeT.value)

    var selected by remember { mutableIntStateOf(0) }
    var previous by remember { mutableStateOf<Int?>(null) }
    val slide = remember { Animatable(1f) }
    fun select(index: Int) {
        if (index == selected) return
        val fade = s.tabAnimation == TabAnimation.Fade
        previous = selected
        selected = index
        scope.launch {
            slide.snapTo(0f)
            slide.animateTo(
                1f,
                tween(
                    (if (fade) fadeTabDuration else kTabScrollDuration).toInt(),
                    easing = { (if (fade) Curves.easeInOut else Curves.easeOut).transform(it.toDouble()).toFloat() },
                ),
            )
            if (selected == index) previous = null
        }
    }
    // A new animation shows itself at once.
    var lastAnimation by remember { mutableStateOf(s.tabAnimation) }
    if (lastAnimation != s.tabAnimation) {
        lastAnimation = s.tabAnimation
        LaunchedEffect(lastAnimation) { select((selected + 1) % MINI_DESTINATIONS) }
    }

    val cs = Theme.colorScheme
    val phoneWidth = 168f
    val corner = AppCorner.fit(phoneWidth)
    Padded(EdgeInsets.symmetric(horizontal = ListInsets.current.margin)) {
        Surface(Modifier.fillMaxWidth(), color = raisedSurfaceLevel.colorOf(cs), shape = AppShape.xxl) {
            Box(Modifier.fillMaxWidth().padding(vertical = 24.dp), contentAlignment = Alignment.Center) {
                Box(Modifier.width(phoneWidth.dp).aspectRatio(9f / 17f).clipShape(AppShape.all(corner))) {
                    Crossfade(s.floatingBar to s.glassOn, animationSpec = tween(300), label = "bar") { (floating, glass) ->
                        MiniScreen(
                            scheme, floating,
                            liquidGlass = glass,
                            selected = selected,
                            previous = previous,
                            progress = if (previous == null) 1f else slide.value,
                            tabAnimation = s.tabAnimation,
                            onSelect = ::select,
                        )
                    }
                }
            }
        }
    }
}

@Composable
private fun ThemeModeItem() {
    val s = LocalSettings.current
    val seed = LocalSystemSeed.current
    val light: @Composable () -> Unit = { MiniScreen(s.colorSchemeOf(Brightness.Light, seed), s.floatingBar, liquidGlass = s.glassOn) }
    val dark: @Composable () -> Unit = { MiniScreen(s.colorSchemeOf(Brightness.Dark, seed), s.floatingBar, liquidGlass = s.glassOn) }
    PreviewChoiceGroup(
        Info("Theme mode", AppGlyphs.sun),
        listOf(
            PreviewChoice(ThemeMode.System, "Auto") { MiniScreenThumb { MiniSplitScreen(light, dark) } },
            PreviewChoice(ThemeMode.Light, "Light") { MiniScreenThumb(light) },
            PreviewChoice(ThemeMode.Dark, "Dark") { MiniScreenThumb(dark) },
        ),
        s.themeMode,
    ) { s.themeMode = it }
}

@Composable
private fun PureBlackItem() {
    val s = LocalSettings.current
    val seed = LocalSystemSeed.current
    fun preview(pure: Boolean): @Composable () -> Unit = {
        MiniScreenThumb { MiniScreen(s.colorSchemeOf(Brightness.Dark, seed, pureBlack = pure), s.floatingBar, liquidGlass = s.glassOn) }
    }
    PreviewChoiceGroup(
        Info("Pure black mode", AppGlyphs.pureBlack),
        listOf(PreviewChoice(false, "Standard", preview(false)), PreviewChoice(true, "Pure black", preview(true))),
        s.pureBlack,
    ) { s.pureBlack = it }
}

@Composable
private fun NavigationBarItem() {
    val s = LocalSettings.current
    val cs = Theme.colorScheme
    PreviewChoiceGroup(
        Info("Bottom bar", AppGlyphs.layers),
        listOf(
            PreviewChoice(true, "Floating") { MiniScreenThumb { MiniScreen(cs, true, liquidGlass = s.glassOn) } },
            PreviewChoice(false, "Docked") { MiniScreenThumb { MiniScreen(cs, false) } },
        ),
        s.floatingBar,
    ) { s.floatingBar = it }
}

@Composable
private fun TabAnimationItem() {
    val s = LocalSettings.current
    val cs = Theme.colorScheme
    fun switching(animation: TabAnimation): @Composable () -> Unit = {
        MiniScreenThumb {
            MiniScreen(cs, s.floatingBar, liquidGlass = s.glassOn, selected = 1, previous = 0, progress = 0.55f, tabAnimation = animation)
        }
    }
    PreviewChoiceGroup(
        Info("Tab animation", AppGlyphs.motion),
        listOf(
            PreviewChoice(TabAnimation.Slide, "Slide", switching(TabAnimation.Slide)),
            PreviewChoice(TabAnimation.Fade, "Fade", switching(TabAnimation.Fade)),
        ),
        s.tabAnimation,
    ) { s.tabAnimation = it }
}

@Composable
private fun LiquidGlassItem() {
    val s = LocalSettings.current
    val cs = Theme.colorScheme
    // Floating either way, as a docked bar stays a fill, over the list page.
    fun preview(glass: Boolean): @Composable () -> Unit = { MiniScreenThumb { MiniScreen(cs, true, liquidGlass = glass, selected = 1) } }
    PreviewChoiceGroup(
        Info("Liquid Glass", AppGlyphs.liquidGlass),
        listOf(
            PreviewChoice(LiquidGlassMode.None, "None", preview(false)),
            PreviewChoice(LiquidGlassMode.Standard, "Standard", preview(true)),
            PreviewChoice(LiquidGlassMode.Ultra, "Ultra", preview(true)),
        ),
        s.liquidGlass,
    ) { s.liquidGlass = it }
}

@Composable
private fun ResetButton(onPressed: () -> Unit) {
    TonalButtonTheme(size = TonalButtonSize.Section) {
        ElasticPress {
            IconButton(tooltip = "Reset", onPressed = onPressed, icon = { GlyphIcon(AppGlyphs.reset) })
        }
    }
}

/** dialogs.showMessage: a destructive confirmation, true when confirmed. */
private fun confirm(nav: com.prismui.navigation.NavigatorState, cs: ColorScheme, message: String, confirmText: String, then: () -> Unit) {
    val result = showFloatingDialog<Boolean>(nav, cs) {
        AlertDialog(
            title = "Tip",
            destructive = true,
            actions = listOf(
                { TextButton({ nav.pop(false) }) { Text("Cancel") } },
                { TextButton({ nav.pop(true) }) { Text(confirmText) } },
            ),
        ) { Text(message) }
    }
    result.invokeOnCompletion { if (it == null && result.getCompleted() == true) then() }
}

@Composable
private fun PrimaryColorItem() {
    val s = LocalSettings.current
    val nav = navigator
    val cs = Theme.colorScheme
    val seed = LocalSystemSeed.current

    fun delete(color: Int) = confirm(nav, cs, "Are you sure you want to delete this Color?", "Delete") {
        val colors = s.primaryColors - color
        s.primaryColors = colors
        if (s.primaryColor == color) s.primaryColor = if (DEFAULT_PRIMARY_COLOR in colors) DEFAULT_PRIMARY_COLOR else null
    }

    fun add() = showCustomColorSheet(nav, cs, s.primaryColor?.let { Color(it) } ?: seed) { color ->
        if (color !in s.primaryColors) s.primaryColors = s.primaryColors + color
        s.primaryColor = color
    }

    fun edit(color: Int) = showCustomColorSheet(nav, cs, Color(color)) { edited ->
        val index = s.primaryColors.indexOf(color)
        if (edited == color || index == -1) return@showCustomColorSheet
        val colors = s.primaryColors.toMutableList()
        if (edited in colors) colors.removeAt(index) else colors[index] = edited
        s.primaryColors = colors
        if (s.primaryColor == color) s.primaryColor = edited
    }

    FlutterColumn(stretch = true) {
        InfoHeader(
            Info("Theme color", AppGlyphs.palette),
            actions = if (s.isDefaultColors) emptyList() else listOf({
                ResetButton { confirm(nav, cs, "Are you sure you want to reset?", "Reset") { s.resetColors() } }
            }),
        )
        Padded(ListInsets.current.page(top = infoSectionContentGap)) {
            FlutterColumn(spacing = 8f, stretch = true) {
                ColorSwatches(
                    colors = listOf<Int?>(null) + s.primaryColors,
                    selected = s.primaryColor,
                    systemColor = seed,
                    onSelect = { s.primaryColor = it },
                    onEdit = ::edit,
                    onDelete = ::delete,
                    onAdd = ::add,
                )
                ListGroup(1) {
                    OptionsListItem(
                        title = "Color style",
                        options = ColorStyle.entries,
                        value = s.colorStyle,
                        label = { it.name },
                    ) { s.colorStyle = it }
                }
            }
        }
    }
}

/** FlClash's ListItem.options: a row whose value opens a menu of the others. */
@Composable
fun <T> OptionsListItem(title: String, options: List<T>, value: T, label: (T) -> String, onChanged: (T) -> Unit) {
    var openMenu by remember { mutableStateOf<(() -> Unit)?>(null) }
    val cs = Theme.colorScheme
    DecorationListItem(
        title = { Text(title) },
        // As an iOS pop-up row does, a tap anywhere on the row opens the menu out of its value.
        onPressed = { openMenu?.invoke() },
        trailing = {
            PopupAnchor(
                targetBuilder = { open ->
                    openMenu = open
                    TextButton(
                        onPressed = open,
                        style = ButtonStyle.from(foregroundColor = cs.onSurfaceVariant, textStyle = listTitleStyle, padding = EdgeInsets.symmetric(horizontal = 8f)),
                    ) {
                        Row(horizontalArrangement = Arrangement.spacedBy(4.dp), verticalAlignment = Alignment.CenterVertically) {
                            Box(Modifier.widthInMax(160f)) { PopupValueText(label(value), alignment = Alignment.CenterEnd) }
                            GlyphIcon(Glyphs.picker)
                        }
                    }
                },
                popupBuilder = {
                    PopupMenu(options.map { o -> PopupMenuItem(label(o), checked = o == value, onPressed = { onChanged(o) }) })
                },
            )
        },
    )
}

private fun Modifier.widthInMax(dp: Float) = widthIn(max = dp.dp)

private const val SWATCH = 44f
private const val SWATCH_DOT = 32f
private const val SWATCH_RING = 2.5f
private const val SWATCH_MIN_GAP = 6f
private const val SWATCH_BADGE = 20f
private val easeOutBack = CubicBezierEasing(0.175f, 0.885f, 0.32f, 1.275f)

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun ColorSwatches(
    colors: List<Int?>,
    selected: Int?,
    systemColor: Color,
    onSelect: (Int?) -> Unit,
    onEdit: (Int) -> Unit,
    onDelete: (Int) -> Unit,
    onAdd: () -> Unit,
) {
    val cs = Theme.colorScheme
    val level = raisedSurfaceLevel
    // Lines the dots, not their rings, up with the rows' text.
    val inset = 16f - (SWATCH - SWATCH_DOT) / 2
    Surface(color = level.colorOf(cs), shape = AppShape.xl) {
        SurfaceScope(level) {
            BoxWithConstraints(Modifier.fillMaxWidth().padding(inset.dp)) {
                val width = maxWidth.value
                val columns = max(1, floor((width + SWATCH_MIN_GAP) / (SWATCH + SWATCH_MIN_GAP)).toInt())
                val gap = if (columns > 1) floor((width - columns * SWATCH) / (columns - 1)) else 0f
                FlowRow(
                    horizontalArrangement = Arrangement.spacedBy(gap.dp),
                    verticalArrangement = Arrangement.spacedBy(gap.dp),
                ) {
                    for (color in colors) {
                        val swatch: @Composable () -> Unit = {
                            ColorSwatch(color?.let { Color(it) }, systemColor, color == selected) { onSelect(color) }
                        }
                        if (color == null) swatch()
                        else ContextMenuRegion(
                            menuItems = listOf(
                                PopupMenuItem("Edit", glyph = AppGlyphs.edit, onPressed = { onEdit(color) }),
                                PopupMenuItem("Delete", glyph = AppGlyphs.delete, danger = true, onPressed = { onDelete(color) }),
                            ),
                        ) { swatch() }
                    }
                    AddColorButton(onAdd)
                }
            }
        }
    }
}

@Composable
private fun ColorSwatch(color: Color?, systemColor: Color, selected: Boolean, onPressed: () -> Unit) {
    val fill = color ?: systemColor
    val check = if (ThemeData.estimateBrightnessForColor(fill) == Brightness.Dark) Color.White else Color.Black
    val ring by animateFloatAsState(if (selected) 1f else 0f, tween(200), label = "ring")
    val checkScale by animateFloatAsState(if (selected) 1f else 0f, tween(200, easing = easeOutBack), label = "check")
    Box(Modifier.size(SWATCH.dp)) {
        PressSurface(
            fill = Color.Transparent,
            shape = AppShape.circle,
            ringStandsOff = selected,
            selected = selected,
            childFills = true,
            onPressed = onPressed,
        ) {
            Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                Box(Modifier.fillMaxSize().alpha(ring).drawRing(fill, SWATCH_RING))
                Surface(Modifier.size(SWATCH_DOT.dp), color = fill, shape = AppShape.circle) {}
                if (color == null) Box(Modifier.align(Alignment.BottomEnd)) { EyedropperBadge() }
                Box(Modifier.scale(checkScale)) { GlyphIcon(AppGlyphs.check, size = 18f, fill = 1f, color = check) }
            }
        }
    }
}

/** A ring of [width] dp inside the box, as a circle's border side paints. */
private fun Modifier.drawRing(color: Color, width: Float) = drawBehind {
    val w = width * density
    drawCircle(color, size.minDimension / 2 - w / 2, style = androidx.compose.ui.graphics.drawscope.Stroke(w))
}

@Composable
private fun EyedropperBadge() {
    val cs = Theme.colorScheme
    val gap = 2f
    Surface(Modifier.size(SWATCH_BADGE.dp), color = surfaceLevel.colorOf(cs), shape = AppShape.circle) {
        Box(Modifier.padding(gap.dp)) {
            Surface(Modifier.fillMaxSize(), color = raisedSurfaceLevel.colorOf(cs), shape = AppShape.circle) {
                Box(contentAlignment = Alignment.Center) {
                    GlyphIcon(AppGlyphs.eyedropper, size = SWATCH_BADGE - gap * 2 - 4, color = cs.onSurface)
                }
            }
        }
    }
}

@Composable
private fun AddColorButton(onPressed: () -> Unit) {
    val cs = Theme.colorScheme
    Tooltip(message = "Add") {
        Box(Modifier.size(SWATCH.dp)) {
            PressSurface(fill = Color.Transparent, shape = AppShape.circle, childFills = true, onPressed = onPressed) {
                Box(Modifier.fillMaxSize(), contentAlignment = Alignment.Center) {
                    Surface(Modifier.size(SWATCH_DOT.dp), color = raisedSurfaceLevel.colorOf(cs), shape = AppShape.circle) {
                        Box(contentAlignment = Alignment.Center) { GlyphIcon(AppGlyphs.add, size = 20f, color = cs.onSurfaceVariant) }
                    }
                }
            }
        }
    }
}

@Composable
private fun FontFamilyItem() {
    val s = LocalSettings.current
    val cs = Theme.colorScheme
    val font = remember(s.fontFamily) { fontFamilyOf(s.fontFamily) }
    val push = rememberPush()
    val preview: @Composable () -> Unit = {
        Padded(EdgeInsets(ListInsets.current.leading, listRowVerticalPadding, 12f, listRowVerticalPadding)) {
            Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                Text("Aa", style = AppTextStyle.Headline.of().copy(fontFamily = font ?: AppTextStyle.Headline.of().fontFamily))
                Box(Modifier.weight(1f)) {
                    Text(
                        s.fontFamily ?: "Default",
                        maxLines = 1,
                        overflow = TextOverflow.Ellipsis,
                        style = AppTextStyle.Subheadline.of().let { if (font != null) it.copy(fontFamily = font) else it },
                        color = cs.onSurfaceVariant,
                    )
                }
                GlyphIcon(AppGlyphs.chevronForward, color = cs.onSurfaceVariant)
            }
        }
    }
    val cardColor = raisedSurfaceLevel.colorOf(cs)
    val card: @Composable (() -> Unit) -> Unit = { onTap ->
        PressSurface(fill = cardColor, shape = AppShape.lg, childFills = true, clipsChild = true, onPressed = onTap) { preview() }
    }
    FlutterColumn(stretch = true) {
        InfoHeader(Info("Font family", AppGlyphs.font))
        Padded(ListInsets.current.page(top = infoSectionContentGap)) {
            if (isMobileView) {
                OpenContainer<Unit>(
                    closedContent = { open -> card(open) },
                    openContent = { FontFamilyPage() },
                    closedShape = AppShape.lg,
                )
            } else card { push { FontFamilyPage() } }
        }
    }
}

/** FlClash's FontFamilyView: the platform's family, then each named one installed. */
@Composable
fun FontFamilyPage() {
    val s = LocalSettings.current
    val installed = remember { systemFontFamilies() }
    val sections = listOf<Pair<String?, List<String?>>>(null to listOf(null)) +
        (if (installed.isEmpty()) emptyList() else listOf("Installed fonts" to installed))
    PageScaffold("Font family", padded = false) {
        sections.forEachIndexed { si, (title, items) ->
            ListSection(count = items.size, title = title, atTop = si == 0, last = si == sections.lastIndex) { i ->
                val family = items[i]
                val selected = family == s.fontFamily
                val font = remember(family) { fontFamilyOf(family) }
                DecorationListItem(
                    title = {
                        Text(family ?: "Default", style = if (font != null) listTitleStyle.copy(fontFamily = font) else null)
                    },
                    isSelected = selected,
                    trailing = if (selected) ({ SelectionCheck() }) else null,
                    onPressed = { s.fontFamily = family },
                )
            }
        }
    }
}

private const val TEXT_SCALE_STEP = 0.05f

@Composable
private fun TextScaleItem() {
    val s = LocalSettings.current
    val cs = Theme.colorScheme
    var draft by remember { mutableStateOf<Float?>(null) }
    val systemScale = LocalConfiguration.current.fontScale.coerceIn(MIN_TEXT_SCALE, MAX_TEXT_SCALE)
    val scale = draft ?: if (s.textScaleEnabled) s.textScale else systemScale
    val percent = "${(scale * 100).roundToInt()}%"
    val level = raisedSurfaceLevel
    val divisions = ((MAX_TEXT_SCALE - MIN_TEXT_SCALE) / TEXT_SCALE_STEP).roundToInt()
    val density = LocalDensity.current
    FlutterColumn(stretch = true) {
        InfoHeader(
            Info("Text scaling", AppGlyphs.textSize),
            actions = if (s.textScaleEnabled && s.textScale != 1f) listOf({ ResetButton { draft = null; s.textScale = 1f } }) else emptyList(),
        )
        Padded(ListInsets.current.page(top = infoSectionContentGap)) {
            FlutterColumn(spacing = 8f, stretch = true) {
                SegmentedControl(
                    segments = listOf(false to "Follow system", true to "Custom"),
                    value = s.textScaleEnabled,
                    onChanged = { draft = null; s.textScaleEnabled = it },
                )
                Surface(color = level.colorOf(cs), shape = AppShape.lg) {
                    val lead = ListInsets.current.leading
                    Padded(EdgeInsets(lead, lead, lead, infoSectionContentGap)) {
                        FlutterColumn(stretch = true) {
                            Row(horizontalArrangement = Arrangement.spacedBy(12.dp)) {
                                Box(
                                    Modifier.weight(1f).animateContentSize(
                                        tween(200, easing = { Curves.easeOutCubic.transform(it.toDouble()).toFloat() }),
                                        Alignment.TopStart,
                                    ),
                                ) {
                                    CompositionLocalProvider(LocalDensity provides Density(density.density, scale)) {
                                        FlutterColumn(spacing = 4f) {
                                            Text("Aa", style = AppTextStyle.Title3.of())
                                            Text("Text in the app will look like this", style = AppTextStyle.Subheadline.of(), color = cs.onSurfaceVariant)
                                        }
                                    }
                                }
                                Surface(color = level.next.colorOf(cs), shape = AppShape.full) {
                                    Padded(EdgeInsets.symmetric(horizontal = 10f, vertical = 4f)) {
                                        Text(percent, style = AppTextStyle.Subheadline.of(emphasized = true).toTabular, color = cs.onSurfaceVariant)
                                    }
                                }
                            }
                            SizedBoxExact(heightDp = 8f) {}
                            CompositionLocalProvider(LocalDensity provides Density(density.density, 1f)) {
                                Row(horizontalArrangement = Arrangement.spacedBy(12.dp), verticalAlignment = Alignment.CenterVertically) {
                                    Text("A", style = AppTextStyle.Footnote.of(), color = cs.onSurfaceVariant)
                                    Box(Modifier.weight(1f)) {
                                        Slider(
                                            value = scale,
                                            onChanged = if (s.textScaleEnabled) ({ draft = it }) else null,
                                            onChangeEnd = { draft = null; s.textScale = it },
                                            min = MIN_TEXT_SCALE,
                                            max = MAX_TEXT_SCALE,
                                            divisions = divisions,
                                            label = percent,
                                        )
                                    }
                                    Text("A", style = AppTextStyle.Title2.of(), color = cs.onSurfaceVariant)
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

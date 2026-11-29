package com.prismui.sample

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.layout.width
import androidx.compose.foundation.rememberScrollState
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.icons.Glyph
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.navigation.navigator
import com.prismui.sample.demos.*

/** A page with a large title bar and a back button when it can pop: the frame of every page here. */
@Composable
fun PageScaffold(
    title: String,
    padded: Boolean = true,
    itemCount: Int = 0,
    itemContent: (@Composable (Int) -> Unit)? = null,
    onReorderItem: ((Int, Int) -> Unit)? = null,
    itemKey: ((Int) -> Any)? = null,
    slivers: (androidx.compose.foundation.lazy.LazyListScope.(PrismListRegistry) -> Unit)? = null,
    actions: List<@Composable () -> Unit> = emptyList(),
    /** In place of the padding [padded] picks, for a body whose children set their own margins. */
    bodyPadding: EdgeInsets? = null,
    spacing: Float? = null,
    content: @Composable () -> Unit = {},
) {
    val nav = navigator
    val canPop = !(com.prismui.navigation.currentRoute?.isFirst ?: true)
    PrismScaffold(
        barHeight = scaffoldBarHeight(false),
        bar = {
            ScaffoldBar(isCompact = false) {
                AppBar(
                    leading = if (canPop) ({
                        TonalButtonTheme {
                            Box(contentAlignment = Alignment.Center) {
                                IconButton(onPressed = { nav.pop() }, icon = { GlyphIcon(Glyphs.backFor(Theme.data.platform)) })
                            }
                        }
                    }) else null,
                    title = { Text(title) },
                    actions = actions,
                )
            }
        },
        body = {
            val m = ListInsets.current.margin
            val side = if (padded) 16f else m
            val padding = EdgeInsets(m, contentTopPadding, m, bottomInset + 16f)
            when {
                slivers != null -> PrismLazyColumn(padding = padding, content = slivers)
                itemContent != null && onReorderItem != null ->
                    PrismReorderableListView(itemCount, onReorderItem, padding = padding, key = itemKey, itemBuilder = itemContent)
                itemContent != null -> PrismListView(itemCount, padding = padding, itemContent = itemContent)
                else -> Padded(
                    bodyPadding ?: EdgeInsets(side, contentTopPadding, side, bottomInset + 16f),
                    Modifier.prismVerticalScroll(rememberScrollState()),
                ) {
                    FlutterColumn(spacing = spacing ?: if (padded) 12f else 0f, stretch = bodyPadding != null) { content() }
                }
            }
        },
    )
}

private class Demo(val title: String, val glyph: Glyph, val page: @Composable () -> Unit)

private val demoGroups: List<Pair<String, List<Demo>>> = listOf(
    "Basic" to listOf(
        Demo("Buttons", AppGlyphs.toggleOn) { ButtonsPage() },
        Demo("Controls", AppGlyphs.sliders) { ControlsPage() },
        Demo("Text fields", AppGlyphs.textShort) { FieldsPage() },
        Demo("Status", AppGlyphs.status) { StatusPage() },
    ),
    "Lists" to listOf(
        Demo("Lists", AppGlyphs.appsList) { ListsPage() },
        Demo("Sections", AppGlyphs.layers) { SectionsPage() },
        Demo("Long list", AppGlyphs.logs) { LongListPage() },
        Demo("Reorder", AppGlyphs.dragHandle) { ReorderPage() },
        Demo("Collapsible groups", AppGlyphs.nodeGroup) { GroupsPage() },
    ),
    "Overlays" to listOf(
        Demo("Dialogs & sheets", AppGlyphs.compose) { DialogsPage() },
        Demo("Popups & menus", AppGlyphs.moreCircle) { PopupsPage() },
        Demo("Banners", AppGlyphs.info) { BannersPage() },
    ),
    "Navigation & data" to listOf(
        Demo("Navigation", AppGlyphs.swap) { NavigationPage() },
        Demo("Data", AppGlyphs.dataUsage) { DataPage() },
        Demo("Bar presence", AppGlyphs.sparkle) { PresencePage(1) },
    ),
)

@Composable
private fun RowGlyph(glyph: Glyph) = GlyphIcon(glyph, color = Theme.colorScheme.primary)

@Composable
private fun Chevron() = GlyphIcon(Glyphs.chevronForward, size = 18f, color = Theme.colorScheme.onSurfaceVariant)

@Composable
fun HomeTab() {
    val push = rememberPush()
    PageScaffold("Prism UI", padded = false) {
        demoGroups.forEachIndexed { g, (title, demos) ->
            ListSection(count = demos.size, title = title, atTop = g == 0, last = g == demoGroups.lastIndex) { i ->
                val d = demos[i]
                DecorationListItem(
                    title = { Text(d.title) },
                    leading = { RowGlyph(d.glyph) },
                    trailing = { Chevron() },
                    onPressed = { push(d.page) },
                )
            }
        }
    }
}

@OptIn(ExperimentalLayoutApi::class)
@Composable
private fun GlyphGrid(glyphs: List<Pair<String, Glyph>>) {
    val cs = Theme.colorScheme
    Surface(color = raisedSurfaceLevel.colorOf(cs), shape = AppShape.xl) {
        FlowRow(
            Modifier.fillMaxWidth().padding(8.dp),
            horizontalArrangement = Arrangement.SpaceEvenly,
        ) {
            for ((name, glyph) in glyphs) {
                Column(Modifier.width(76.dp).padding(vertical = 10.dp), horizontalAlignment = Alignment.CenterHorizontally) {
                    GlyphIcon(glyph, size = 28f, color = cs.onSurface)
                    Box(Modifier.padding(top = 6.dp)) {
                        Text(name, style = AppTextStyle.Caption2.of(), color = cs.onSurfaceVariant, maxLines = 1, overflow = TextOverflow.Ellipsis)
                    }
                }
            }
        }
    }
}

private val prismGlyphs: List<Pair<String, Glyph>> = listOf(
    "arrowBack" to Glyphs.arrowBack, "chevronBack" to Glyphs.chevronBack, "chevronForward" to Glyphs.chevronForward,
    "chevronDown" to Glyphs.chevronDown, "picker" to Glyphs.picker, "caretDown" to Glyphs.caretDown,
    "close" to Glyphs.close, "clearField" to Glyphs.clearField, "check" to Glyphs.check, "more" to Glyphs.more,
    "dragHandle" to Glyphs.dragHandle, "sort" to Glyphs.sort, "search" to Glyphs.search, "pin" to Glyphs.pin,
    "eye" to Glyphs.eye, "eyeOff" to Glyphs.eyeOff, "copy" to Glyphs.copy, "cut" to Glyphs.cut,
    "paste" to Glyphs.paste, "selectAll" to Glyphs.selectAll,
)

@Composable
fun IconsTab() {
    PageScaffold("Icons") {
        InfoHeader(Info("Prism glyphs (${prismGlyphs.size})", AppGlyphs.iconTile), padding = EdgeInsets.Zero)
        GlyphGrid(prismGlyphs)
        InfoHeader(Info("App glyphs (${AppGlyphs.all.size})", AppGlyphs.puzzle), padding = EdgeInsets.Zero)
        GlyphGrid(AppGlyphs.all)
    }
}

private fun hex(c: Color) = "#%06X".format(c.toArgb() and 0xFFFFFF)

@Composable
fun ColorsTab() {
    val cs = Theme.colorScheme
    val groups = listOf(
        "Primary" to listOf(
            "primary" to (cs.primary to cs.onPrimary), "primaryContainer" to (cs.primaryContainer to cs.onPrimaryContainer),
            "inversePrimary" to (cs.inversePrimary to cs.inverseSurface),
        ),
        "Secondary & tertiary" to listOf(
            "secondary" to (cs.secondary to cs.onSecondary), "secondaryContainer" to (cs.secondaryContainer to cs.onSecondaryContainer),
            "tertiary" to (cs.tertiary to cs.onTertiary), "tertiaryContainer" to (cs.tertiaryContainer to cs.onTertiaryContainer),
        ),
        "Error" to listOf(
            "error" to (cs.error to cs.onError), "errorContainer" to (cs.errorContainer to cs.onErrorContainer),
        ),
        "Surface" to listOf(
            "surface" to (cs.surface to cs.onSurface), "surfaceDim" to (cs.surfaceDim to cs.onSurface),
            "surfaceBright" to (cs.surfaceBright to cs.onSurface),
            "surfaceContainerLowest" to (cs.surfaceContainerLowest to cs.onSurface),
            "surfaceContainerLow" to (cs.surfaceContainerLow to cs.onSurface),
            "surfaceContainer" to (cs.surfaceContainer to cs.onSurface),
            "surfaceContainerHigh" to (cs.surfaceContainerHigh to cs.onSurface),
            "surfaceContainerHighest" to (cs.surfaceContainerHighest to cs.onSurface),
            "inverseSurface" to (cs.inverseSurface to cs.onInverseSurface),
        ),
        "Lines" to listOf(
            "onSurfaceVariant" to (cs.onSurfaceVariant to cs.surface), "outline" to (cs.outline to cs.surface),
            "outlineVariant" to (cs.outlineVariant to cs.onSurface),
        ),
        "Surface levels" to SurfaceLevel.entries.map { "SurfaceLevel.${it.name}" to (it.colorOf(cs) to cs.onSurface) },
    )
    PageScaffold("Colors", padded = false) {
        groups.forEachIndexed { g, (title, roles) ->
            ListSection(count = roles.size, title = title, atTop = g == 0, last = g == groups.lastIndex) { i ->
                val (name, pair) = roles[i]
                val (fill, on) = pair
                DecorationListItem(
                    title = { Text(name) },
                    subtitle = { Text(hex(fill)) },
                    leading = {
                        Surface(Modifier.size(36.dp), color = fill, shape = AppShape.sm) {
                            Box(contentAlignment = Alignment.Center) { Text("Aa", style = AppTextStyle.Footnote.of(true), color = on) }
                        }
                    },
                )
            }
        }
    }
}

@Composable
fun TextStylesTab() {
    val cs = Theme.colorScheme
    PageScaffold("Text styles", padded = false) {
        val styles = AppTextStyle.entries
        ListSection(count = styles.size, title = "AppTextStyle", atTop = true) { i ->
            val s = styles[i]
            DecorationListItem(
                title = { Text(s.name, style = s.of()) },
                subtitle = { Text("${s.size.toInt()} / ${s.leading.toInt()} · ${s.weight.weight}") },
            )
        }
        ListSection(count = styles.size, title = "Emphasized", last = true) { i ->
            val s = styles[i]
            DecorationListItem(
                title = { Text(s.name, style = s.of(emphasized = true)) },
                subtitle = { Text("${s.size.toInt()} / ${s.leading.toInt()} · ${s.emphasizedWeight.weight}", color = cs.onSurfaceVariant) },
            )
        }
    }
}

@Composable
fun SettingsTab() {
    val push = rememberPush()
    val s = LocalSettings.current
    val cs = Theme.colorScheme
    PageScaffold("Settings", padded = false) {
        ListGroup(1) {
            DecorationListItem(
                title = { Text("Prism Sample", style = AppTextStyle.Title3.of(true)) },
                subtitle = { Text("A Jetpack Compose port of prism_ui") },
                leading = {
                    Surface(Modifier.size(52.dp), color = cs.primary, shape = AppShape.lg) {
                        Box(contentAlignment = Alignment.Center) { GlyphIcon(AppGlyphs.sparkle, size = 28f, color = cs.onPrimary) }
                    }
                },
            )
        }
        val mode = when (s.themeMode) { ThemeMode.System -> "Auto"; ThemeMode.Light -> "Light"; ThemeMode.Dark -> "Dark" }
        ListSection(count = 1, title = "Appearance") {
            DecorationListItem(
                title = { Text("Theme") },
                subtitle = { Text(mode) },
                leading = { RowGlyph(AppGlyphs.palette) },
                trailing = { Chevron() },
                onPressed = { push { ThemeSettingsPage() } },
            )
        }
        ListSection(count = 1, title = "Other", last = true) {
            DecorationListItem(
                title = { Text("About") },
                leading = { RowGlyph(AppGlyphs.info) },
                trailing = { Chevron() },
                onPressed = { push { AboutPage() } },
            )
        }
    }
}

@Composable
fun AboutPage() {
    val rows = listOf(
        "Version" to "0.1.3",
        "Library" to "prismui (Compose)",
        "Ported from" to "prism_ui (Flutter)",
        "Layout after" to "miuix example",
        "Theme page after" to "FlClash",
        "Glyphs" to "FlClash AppGlyphs, GPL-3.0",
    )
    PageScaffold("About", padded = false) {
        ListSection(count = rows.size, atTop = true, last = true) { i ->
            DecorationListItem(
                title = { Text(rows[i].first) },
                trailing = { Text(rows[i].second, color = Theme.colorScheme.onSurfaceVariant) },
            )
        }
    }
}

/** A row of text and a value, for small facts. */
@Composable
fun FactRow(label: String, value: String) {
    Row(Modifier.fillMaxWidth(), horizontalArrangement = Arrangement.SpaceBetween) {
        Text(label)
        Text(value, color = Theme.colorScheme.onSurfaceVariant)
    }
}

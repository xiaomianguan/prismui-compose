package com.prismui.showcase

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalConfiguration
import androidx.compose.ui.unit.DpSize
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.navigation.navigator
import com.prismui.showcase.pages.ButtonsPage
import com.prismui.showcase.pages.ControlsPage
import com.prismui.showcase.pages.ListsPage
import com.prismui.showcase.pages.FieldsPage
import com.prismui.showcase.pages.DialogsPage
import com.prismui.showcase.pages.PopupsPage
import com.prismui.showcase.pages.DataPage
import com.prismui.showcase.pages.BannersPage
import com.prismui.showcase.pages.NavigationPage
import com.prismui.showcase.pages.StatusPage
import com.prismui.showcase.pages.SectionsPage
import com.prismui.showcase.pages.LongListPage

/** Every showcase page by route; mirrors the Flutter showcase's table. */
val showcasePages: Map<String, Pair<String, @Composable () -> Unit>> = linkedMapOf(
    "/buttons" to ("Buttons" to { ButtonsPage() }),
    "/controls" to ("Controls" to { ControlsPage() }),
    "/lists" to ("Lists" to { ListsPage() }),
    "/fields" to ("Fields" to { FieldsPage() }),
    "/dialogs" to ("Dialogs" to { DialogsPage() }),
    "/popups" to ("Popups" to { PopupsPage() }),
    "/data" to ("Data" to { DataPage() }),
    "/banners" to ("Banners" to { BannersPage() }),
    "/navigation" to ("Navigation" to { NavigationPage() }),
    "/status" to ("Status" to { StatusPage() }),
    "/sections" to ("Sections" to { SectionsPage() }),
    "/longlist" to ("Long list" to { LongListPage() }),
    "/reorder" to ("Reorder" to { com.prismui.showcase.pages.ReorderPage() }),
    "/groups" to ("Groups" to { com.prismui.showcase.pages.GroupsPage() }),
    "/presence" to ("Presence" to { com.prismui.showcase.pages.PresencePage(1) }),
)

object ShowcaseStrings : UiLocalizations {
    override val back = "Back"
    override val cancel = "Cancel"
    override val clearSearch = "Clear search"
    override val close = "Close"
    override val copy = "Copy"
    override val cut = "Cut"
    override val dialog = "Dialog"
    override val hidePassword = "Hide password"
    override val more = "More"
    override val noSearchResults = "No results"
    override val paste = "Paste"
    override val reset = "Reset"
    override val select = "Select"
    override val search = "Search"
    override val selectAll = "Select all"
    override val showLess = "Show less"
    override val showMore = "Show more"
    override val showPassword = "Show password"
    override val sort = "Sort"
    override val submit = "Submit"
}

@Composable
fun ShowcaseApp(initialPage: String) {
    val scheme = ColorScheme.fromSeed(ShowcaseSettings.seed, ShowcaseSettings.brightness, ShowcaseSettings.style)
    val theme = ThemeData(colorScheme = scheme)
    PrismApp(
        home = { showcasePages[initialPage]?.second?.invoke() ?: HomePage() },
        theme = theme,
        darkTheme = theme,
        themeMode = if (ShowcaseSettings.brightness == Brightness.Dark) ThemeMode.Dark else ThemeMode.Light,
        localizations = ShowcaseStrings,
        liquidGlass = ShowcaseSettings.glass,
        remoteFocus = ShowcaseSettings.remote,
        builder = { content ->
            val conf = LocalConfiguration.current
            androidx.compose.runtime.CompositionLocalProvider(com.prismui.LocalIllustrationPicks provides ShowcaseSettings.picks) {
                ViewScope(DpSize(conf.screenWidthDp.dp, conf.screenHeightDp.dp), conf.screenWidthDp < 600, content = content)
            }
        },
    )
}

/**
 * A component page: a floating app bar with the title and a back button over
 * a scrolling body, as both showcases lay it out.
 */
@Composable
fun ShowcaseScaffold(
    title: String,
    padded: Boolean = true,
    itemCount: Int = 0,
    itemContent: (@Composable (Int) -> Unit)? = null,
    /** Lays the rows out as a reorderable list, which hands its moves here. */
    onReorderItem: ((Int, Int) -> Unit)? = null,
    itemKey: ((Int) -> Any)? = null,
    /** Lays the body out as a lazy list of these slivers instead. */
    slivers: (androidx.compose.foundation.lazy.LazyListScope.(PrismListRegistry) -> Unit)? = null,
    actions: List<@Composable () -> Unit> = emptyList(),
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
            val side = if (padded) 16f else ListInsets.current.margin
            if (slivers != null) {
                val m = ListInsets.current.margin
                PrismLazyColumn(padding = EdgeInsets(m, contentTopPadding, m, bottomInset + 16f), content = slivers)
            } else if (itemContent != null && onReorderItem != null) {
                val m = ListInsets.current.margin
                PrismReorderableListView(itemCount, onReorderItem, padding = EdgeInsets(m, contentTopPadding, m, bottomInset + 16f), key = itemKey, itemBuilder = itemContent)
            } else if (itemContent != null) {
                val m = ListInsets.current.margin
                PrismListView(itemCount, padding = EdgeInsets(m, contentTopPadding, m, bottomInset + 16f), itemContent = itemContent)
            } else Padded(
                EdgeInsets(side, contentTopPadding, side, bottomInset + 16f),
                Modifier.prismVerticalScroll(rememberScrollState()),
            ) {
                FlutterColumn(spacing = if (padded) 12f else 0f) { content() }
            }
        },
    )
}

@Composable
fun HomePage() {
    val nav = navigator
    val mobile = isMobileView
    val entries = showcasePages.entries.toList()
    ShowcaseScaffold("Prism UI", padded = false) {
        ListSection(count = entries.size, title = "Components", atTop = true, footer = "Compose prismui ", last = true) { i ->
            DecorationListItem(
                title = { Text(entries[i].value.first) },
                trailing = { GlyphIcon(Glyphs.chevronForward, size = 18f) },
                onPressed = { pushPage(nav, mobile, entries[i].value.second) },
            )
        }
    }
}

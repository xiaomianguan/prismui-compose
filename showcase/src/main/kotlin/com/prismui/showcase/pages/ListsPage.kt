package com.prismui.showcase.pages

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.rememberScrollState
import androidx.compose.foundation.verticalScroll
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import com.prismui.*
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun ListsPage() {
    var wifi by remember { mutableStateOf(true) }
    var selected by remember { mutableIntStateOf(1) }
    var sorting by remember { mutableStateOf(false) }
    val chevron: @Composable () -> Unit = { GlyphIcon(Glyphs.chevronForward, size = 18f) }
    ShowcaseScaffold("Lists", padded = false) {
                    ListSection(
                        count = 3,
                        title = "General",
                        atTop = true,
                        footer = "Settings that apply to the whole app, in light and dark.",
                    ) { i ->
                        when (i) {
                            0 -> DecorationListItem(title = { Text("About") }, trailing = chevron, onPressed = {})
                            1 -> DecorationListItem(
                                leading = { GlyphIcon(Glyphs.search) },
                                title = { Text("Search") },
                                trailing = { Text("Everywhere") },
                                onPressed = {},
                            )
                            else -> DecorationListItem(
                                title = { Text("Wi-Fi") },
                                subtitle = { Text("Connected to Home") },
                                trailing = { Switch(wifi, { wifi = it }) },
                                onPressed = { wifi = !wifi },
                            )
                        }
                    }
                    val names = listOf("Inbox", "Drafts", "Archive")
                    ListSection(
                        count = 3,
                        title = "Actions",
                        actions = listOf(IconButtonData(Glyphs.sort, {}), IconButtonData(Glyphs.more, {})),
                    ) { i ->
                        SelectedDecorationListItem(
                            isSelected = selected == i,
                            onSelected = { selected = i },
                            onPressed = { selected = i },
                            title = { Text(names[i]) },
                        )
                    }
                    ListSection(count = 2, footer = "A section without a title.", last = true) { i ->
                        if (i == 0) DecorationListItem(title = { Text("Disabled row") })
                        else DecorationListItem(
                            invalid = true,
                            title = { Text("Invalid row") },
                            subtitle = { Text("Something is wrong here") },
                            onPressed = {},
                        )
                    }
                    ListSection(count = 1, title = "Sorting") {
                        DecorationListItem(title = { Text("Sort rows") }, trailing = { Switch(sorting, { sorting = it }) })
                    }
                    SortModeScope(sorting) {
                        val sortNames = listOf("Alpha", "Beta", "Gamma")
                        ListSection(count = 3) { i ->
                            SortableItem(i) {
                                DecorationListItem(title = { Text(sortNames[i]) }, trailing = { DisclosureIndicator() }, onPressed = {})
                            }
                        }
                    }
                    ListHeader("Header", caption = "With a caption under it")
                    ListSection(count = 1, last = true) {
                        ContextMenuRegion(
                            menuItems = listOf(
                                PopupMenuItem("Copy", glyph = Glyphs.copy, onPressed = {}),
                                PopupMenuItem("Pin", glyph = Glyphs.pin, onPressed = {}),
                            ),
                        ) { DecorationListItem(title = { Text("Long press me") }, onPressed = {}) }
                    }
    }
}

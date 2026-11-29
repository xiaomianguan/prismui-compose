package com.prismui.showcase.pages

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.prismui.*
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun NavigationPage() {
    var index by remember { mutableIntStateOf(0) }
    ShowcaseScaffold("Navigation") {
        Text("Navigation bar")
        RemovePadding(top = true, bottom = true) {
            NavigationBar(
                destinations = listOf(
                    NavigationDestination({ GlyphIcon(Glyphs.search) }, "Search"),
                    NavigationDestination({ GlyphIcon(Glyphs.pin) }, "Pinned"),
                    NavigationDestination({ GlyphIcon(Glyphs.copy) }, "Library"),
                    NavigationDestination({ GlyphIcon(Glyphs.more) }, "More"),
                ),
                selectedIndex = index,
                onDestinationSelected = { index = it },
            )
        }
        Text("Navigation dock")
        NavigationDock(
            destinations = listOf(
                NavigationDockDestination(Glyphs.search, "Search"),
                NavigationDockDestination(Glyphs.pin, "Pinned"),
                NavigationDockDestination(Glyphs.copy, "Library"),
                NavigationDockDestination(Glyphs.more, "More"),
            ),
            selectedIndex = index,
            onSelected = { index = it },
        )
        Text("Sidebar")
        SizedBoxExact(heightDp = 300f) {
            androidx.compose.foundation.layout.Row {
                NavigationSidebar(
                    destinations = listOf(
                        SidebarDestination(Glyphs.search, "Search"),
                        SidebarDestination(Glyphs.pin, "Pinned"),
                        SidebarDestination(Glyphs.copy, "Library"),
                    ),
                    selectedIndex = index,
                    expanded = true,
                    onSelected = { index = it },
                    onToggle = {},
                )
                // Cannot widen in place: its toggle opens the pane over the page.
                NavigationSidebar(
                    destinations = listOf(
                        SidebarDestination(Glyphs.search, "Search"),
                        SidebarDestination(Glyphs.pin, "Pinned"),
                        SidebarDestination(Glyphs.copy, "Library"),
                    ),
                    selectedIndex = index,
                    expanded = false,
                    onSelected = { index = it },
                )
            }
        }
        Text("Tab view")
        val tabs = rememberTabController(3)
        SegmentedControl(listOf(0 to "One", 1 to "Two", 2 to "Three"), tabs.index, { tabs.animateTo(it) })
        SizedBoxExact(heightDp = 120f) {
            TabBarView(tabs, pages = listOf("First page", "Second page", "Third page").map { name ->
                @Composable { ExactAlign(Modifier.fillMaxSize()) { Text(name, style = AppTextStyle.Title2.of()) } }
            })
        }
    }
}

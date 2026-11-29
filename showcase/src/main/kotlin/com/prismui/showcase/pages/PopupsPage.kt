package com.prismui.showcase.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.prismui.*
import com.prismui.icons.Glyphs
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun PopupsPage() {
    var sort by remember { mutableStateOf("Name") }
    fun items() = listOf(
        PopupMenuItem("Copy", glyph = Glyphs.copy, onPressed = {}),
        PopupMenuItem("Pin", glyph = Glyphs.pin, detail = "3", onPressed = {}),
        PopupMenuItem(
            "Sort by", glyph = Glyphs.sort,
            subItems = listOf("Name", "Date", "Size").map { s -> PopupMenuItem(s, checked = sort == s, onPressed = { sort = s }) },
        ),
        PopupMenuItem("Delete", glyph = Glyphs.close, danger = true, section = PopupMenuSection(), onPressed = {}),
    )
    ShowcaseScaffold("Popups") {
        ExpandedRow(expanded = { Text("A menu from an icon button:") }) {
            TonalButtonTheme {
                AppBarActionButton(IconButtonData(Glyphs.more, onPressed = {}, menuItems = { items() }))
            }
        }
        PopupAnchor(
            targetBuilder = { open -> FilledButton(onPressed = open) { Text("Sort: $sort") } },
            popupBuilder = { PopupMenu(items()) },
            placement = PopupPlacement.OverAnchorStart,
        )
    }
}

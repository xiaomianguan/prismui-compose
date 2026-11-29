package com.prismui.showcase.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import com.prismui.*
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun SectionsPage() {
    var items by remember { mutableStateOf(listOf(1, 2)) }
    var next by remember { mutableIntStateOf(3) }
    ShowcaseScaffold("Sections", padded = false) {
        FlutterColumn(stretch = true) {
            CollapsibleSection("Recent", 3) { i ->
                DecorationListItem(title = { Text("Recent item ${i + 1}") }, onPressed = {})
            }
            CollapsibleSection("Archived", 2, initiallyExpanded = false) { i ->
                DecorationListItem(title = { Text("Archived item ${i + 1}") }, onPressed = {})
            }
            CollapsibleSection("Pinned", 1, collapsible = false) {
                DecorationListItem(title = { Text("Pinned item") }, onPressed = {})
            }
        }
        AnimatedSection(
            items = items.map { i -> Entry(i) { DecorationListItem(title = { Text("Entry $i") }, onPressed = {}) } },
            title = "Animated",
            footer = "Entries grow in and collapse out.",
        )
        Padded(com.prismui.EdgeInsets(16f, 0f, 16f, 0f)) {
            FlutterRow(spacing = 8f) {
                FilledButton(onPressed = { items = items + next; next++ }) { Text("Add") }
                OutlinedButton(onPressed = { if (items.isNotEmpty()) items = items.drop(1) }) { Text("Remove") }
            }
        }
    }
}

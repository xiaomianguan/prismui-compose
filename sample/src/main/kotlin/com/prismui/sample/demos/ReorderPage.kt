package com.prismui.sample.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.mutableStateListOf
import androidx.compose.runtime.remember
import com.prismui.*
import com.prismui.sample.PageScaffold

/** A long list sorted by dragging its rows, which lift out of the lazy list. */
@Composable
fun ReorderPage() {
    val rows = remember { mutableStateListOf<String>().apply { for (i in 1..30) add("Row $i") } }
    SortModeScope(sorting = true) {
        PageScaffold(
            "Reorder",
            itemCount = rows.size,
            onReorderItem = { from, to -> rows.add(to, rows.removeAt(from)) },
            itemKey = { rows[it] },
            itemContent = { i ->
                CompositionLocalProvider(LocalItemPosition provides ItemPosition.get(i, rows.size)) {
                    SortableItem(i) {
                        DecorationListItem(title = { Text(rows[i]) }, trailing = { DisclosureIndicator() }, onPressed = {})
                    }
                }
            },
        )
    }
}

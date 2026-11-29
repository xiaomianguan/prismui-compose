package com.prismui.sample.demos

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.prismui.*
import com.prismui.sample.PageScaffold

@Composable
fun LongListPage() {
    PageScaffold("Long list", itemCount = 40, itemContent = { i ->
        CompositionLocalProvider(LocalItemPosition provides ItemPosition.get(i, 40)) {
            DecorationListItem(
                title = { Text("Row ${i + 1}") },
                subtitle = if (i % 3 == 0) ({ Text("With a subtitle") }) else null,
                onPressed = {},
            )
        }
    })
}

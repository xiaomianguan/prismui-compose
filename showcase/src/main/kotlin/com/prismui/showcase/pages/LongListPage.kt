package com.prismui.showcase.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import com.prismui.*
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun LongListPage() {
    ShowcaseScaffold("Long list", itemCount = 40, itemContent = { i ->
        CompositionLocalProvider(LocalItemPosition provides ItemPosition.get(i, 40)) {
            DecorationListItem(
                title = { Text("Row ${i + 1}") },
                subtitle = if (i % 3 == 0) ({ Text("With a subtitle") }) else null,
                onPressed = {},
            )
        }
    })
}

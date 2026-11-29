package com.prismui.showcase.pages

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun StatusPage() {
    ShowcaseScaffold("Status") {
        NullStatus(
            illustration = Illustration.search,
            modifier = Modifier.fillMaxWidth().height(560.dp).exactSizeDp(heightDp = 560f),
            label = "Nothing here yet",
            description = "Items you add will show up in this list.",
            action = { FilledButton(onPressed = {}) { Text("Add item") } },
        )
    }
}

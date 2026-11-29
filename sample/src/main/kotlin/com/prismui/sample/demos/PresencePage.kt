package com.prismui.sample.demos

import androidx.compose.runtime.Composable
import com.prismui.*
import com.prismui.icons.Glyphs
import com.prismui.sample.PageScaffold

/**
 * A bar action that the next page's, in the same slot, takes over: its glyph
 * swaps with a swell as the page pushes, and the action holds still.
 */
@Composable
fun PresencePage(depth: Int) {
    val push = rememberPush()
    PageScaffold(
        "Presence $depth",
        actions = listOf({
            BarItemPresence {
                TonalButtonTheme {
                    AppBarActionButton(IconButtonData(glyph = if (depth % 2 == 1) Glyphs.pin else Glyphs.copy, tooltip = "Next", onPressed = { push { PresencePage(depth + 1) } }))
                }
            }
        }),
    ) { Text("Page $depth. Its action pushes the next.") }
}

package com.prismui.showcase.pages

import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.key
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.showcase.ShowcaseScaffold
import kotlin.math.sin

/** Fixed samples so both showcases draw the same chart. */
private val chartValues = List(40) { i -> (sin(i / 3.0) + 1) * 20 + (i % 7) * 3.0 }

@Composable
fun DataPage() {
    val cs = Theme.colorScheme
    ShowcaseScaffold("Data") {
        Text("Proportion bar")
        ProportionBar(listOf(ProportionSegment(50, cs.primary), ProportionSegment(30, cs.tertiary), ProportionSegment(20, cs.error)))
        ProportionBar(listOf(ProportionSegment(0, Color.Black)))
        ProportionBar(listOf(ProportionSegment(1, cs.primary), ProportionSegment(0, cs.tertiary), ProportionSegment(3, cs.secondary)))
        Text("Line chart")
        LineChart(chartValues, 0, 30, 10.0, cs.primary, 0.9, Modifier.fillMaxWidth().height(120.dp).exactSizeDp(heightDp = 120f))
        LineChart(listOf(0.0, 0.0, 1.0, 0.0, 0.0), 0, 20, 10.0, cs.error, 0.5, Modifier.fillMaxWidth().height(80.dp).exactSizeDp(heightDp = 80f))
        Text("Table")
        androidx.compose.foundation.layout.BoxWithConstraints {
            val columns = listOf(
                TableColumn("name", "Name", flex = 1f),
                TableColumn("size", "Size", width = 80f, end = true),
                TableColumn("kind", "Kind", width = 100f),
            )
            val widths = tableColumnWidths(columns, maxWidth.value)
            @Composable
            fun row(cells: List<String>, header: Boolean = false) = TableCells(
                columns, widths, 40f, 8f,
                cells = cells.map { c ->
                    @Composable { Text(c, style = if (header) AppTextStyle.Footnote.of(emphasized = true) else AppTextStyle.Subheadline.of()) }
                },
            )
            FlutterColumn(crossAxisAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                row(listOf("Name", "Size", "Kind"), header = true)
                row(listOf("report.pdf", "1.2 MB", "Document"))
                row(listOf("photo.jpg", "840 KB", "Image"))
            }
        }
    }
}

@Composable
fun BannersPage() {
    var stacked by remember { mutableStateOf(false) }
    key(stacked) {
        BannerHost(stacked = stacked, topInset = 0f) {
            val host = LocalBannerHost.current
            fun show(text: String, level: BannerLevel) = host?.show(text, level)
            ShowcaseScaffold("Banners") {
                ExpandedRow(expanded = { Text("Stacked") }) {
                    Switch(stacked, { stacked = it })
                }
                FilledButton(onPressed = { show("Saved to your library", BannerLevel.Info) }) { Text("Info") }
                FilledButton(onPressed = { show("Upload finished", BannerLevel.Success) }) { Text("Success") }
                FilledButton(onPressed = {
                    show("Storage almost full. Free up some space to keep syncing your files.", BannerLevel.Warning)
                }) { Text("Warning") }
                FilledButton(onPressed = { show("Could not connect", BannerLevel.Error) }) { Text("Error") }
            }
        }
    }
}

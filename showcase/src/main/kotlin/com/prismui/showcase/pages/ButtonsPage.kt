package com.prismui.showcase.pages

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.ExperimentalLayoutApi
import androidx.compose.foundation.layout.FlowRow
import androidx.compose.foundation.layout.Row
import androidx.compose.runtime.Composable
import androidx.compose.ui.unit.dp
import com.prismui.AppTextStyle
import com.prismui.Card
import com.prismui.OpenContainer
import com.prismui.OpenContainerTransition
import com.prismui.AppShape
import com.prismui.FlutterRow
import com.prismui.Wrap
import com.prismui.EdgeInsets
import com.prismui.FilledButton
import com.prismui.FilledIconButton
import com.prismui.IconButton
import com.prismui.OutlinedButton
import com.prismui.Text
import com.prismui.TextButton
import com.prismui.Theme
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.showcase.ShowcaseScaffold

@OptIn(ExperimentalLayoutApi::class)
@Composable
fun ButtonsPage() {
    val tap = {}
    val cs = Theme.colorScheme
    ShowcaseScaffold("Buttons") {
        Text("Label buttons", style = AppTextStyle.Headline.of())
        Wrap(spacing = 8f, runSpacing = 8f) {
            FilledButton(onPressed = tap) { Text("Filled") }
            OutlinedButton(onPressed = tap) { Text("Outlined") }
            TextButton(onPressed = tap) { Text("Text") }
        }
        Wrap(spacing = 8f, runSpacing = 8f) {
            FilledButton(onPressed = tap, icon = { GlyphIcon(Glyphs.check) }) { Text("Done") }
            OutlinedButton(onPressed = tap, icon = { GlyphIcon(Glyphs.copy) }) { Text("Copy") }
            TextButton(onPressed = tap, icon = { GlyphIcon(Glyphs.search) }) { Text("Search") }
        }
        Wrap(spacing = 8f, runSpacing = 8f) {
            FilledButton(onPressed = null) { Text("Disabled") }
            OutlinedButton(onPressed = null) { Text("Disabled") }
            TextButton(onPressed = null) { Text("Disabled") }
        }
        Text("Icon buttons", style = AppTextStyle.Headline.of())
        Wrap(spacing = 8f) {
            IconButton(onPressed = tap, icon = { GlyphIcon(Glyphs.close) })
            IconButton(onPressed = tap, icon = { GlyphIcon(Glyphs.more) })
            IconButton(onPressed = tap, isSelected = true, icon = { GlyphIcon(Glyphs.pin) })
            FilledIconButton(onPressed = tap, icon = { GlyphIcon(Glyphs.check) })
            IconButton(onPressed = null, icon = { GlyphIcon(Glyphs.eye) })
        }
        Text("Glyphs", style = AppTextStyle.Headline.of())
        Wrap(spacing = 12f, runSpacing = 12f) {
            for (g in listOf(
                Glyphs.arrowBack, Glyphs.chevronBack, Glyphs.chevronForward,
                Glyphs.chevronDown, Glyphs.picker, Glyphs.caretDown, Glyphs.close,
                Glyphs.clearField, Glyphs.check, Glyphs.more, Glyphs.dragHandle,
                Glyphs.sort, Glyphs.search, Glyphs.pin, Glyphs.eye, Glyphs.eyeOff,
                Glyphs.copy, Glyphs.cut, Glyphs.paste, Glyphs.selectAll,
                Glyphs.sidebar(0f),
            )) GlyphIcon(g, color = cs.onSurface)
        }
        Wrap(spacing = 12f, runSpacing = 12f) {
            for (f in listOf(0f, 0.25f, 0.5f, 0.75f, 1f)) GlyphIcon(Glyphs.clearField, fill = f, color = cs.primary)
            for (f in listOf(0f, 0.5f, 1f)) GlyphIcon(Glyphs.paste, fill = f, color = cs.primary)
        }
        Text("Cards", style = AppTextStyle.Headline.of())
        Card(onPressed = tap, padding = EdgeInsets.all(16f)) { Text("A pressable card") }
        OpenContainer<Unit>(
            transition = OpenContainerTransition.Zoom,
            closedShape = AppShape.md,
            closedContent = { open -> Card(onPressed = open, padding = EdgeInsets.all(16f)) { Text("Zooms into a page") } },
            openContent = { _ -> com.prismui.showcase.ShowcaseScaffold("Zoomed") { Text("A page zoomed out of its tile.") } },
        )
        FlutterRow(spacing = 8f) {
            Card(onPressed = tap, isSelected = true, fillsSelection = true, padding = EdgeInsets.all(12f)) { Text("Selected") }
            Card(onPressed = tap, isError = true, padding = EdgeInsets.all(12f)) { Text("Error") }
            Card(padding = EdgeInsets.all(12f)) { Text("Disabled") }
        }
    }
}

package com.prismui.showcase.pages

import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableFloatStateOf
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import com.prismui.*
import com.prismui.icons.GlyphIcon
import com.prismui.icons.Glyphs
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun ControlsPage() {
    var on by remember { mutableStateOf(true) }
    var off by remember { mutableStateOf(false) }
    var check by remember { mutableStateOf<Boolean?>(true) }
    var slider by remember { mutableFloatStateOf(0.4f) }
    var stepped by remember { mutableFloatStateOf(3f) }
    var segment by remember { mutableIntStateOf(1) }
    var bar by remember { mutableIntStateOf(0) }
    var chip by remember { mutableStateOf(true) }
    val cs = Theme.colorScheme
    ShowcaseScaffold("Controls") {
        FlutterRow(spacing = 8f) {
            Switch(on, { on = it })
            Switch(off, { off = it })
            Switch(true, null)
            Switch(false, null)
        }
        FlutterRow {
            Checkbox(check, { check = it })
            Checkbox(false, {})
            Checkbox(null, {})
            Checkbox(true, {}, isCircle = true)
            Checkbox(true, null)
            SelectionCheck()
            Spacer(Modifier.width(8.dp))
            SelectionBadge()
            Spacer(Modifier.width(8.dp))
            SelectionBadge(tonal = true)
        }
        Slider(slider, { slider = it })
        Slider(stepped, { stepped = it }, min = 0f, max = 5f, divisions = 5)
        Slider(0.7f, null)
        SegmentedControl(listOf(0 to "Day", 1 to "Week", 2 to "Month"), segment, { segment = it })
        SegmentedControl(listOf(0 to "All", 1 to "Unread", 2 to "Flagged"), segment, { segment = it }, size = TonalButtonSize.Section)
        ConnectedButtonBar(listOf(0 to "List", 1 to "Grid", 2 to "Map"), bar, { bar = it })
        Wrap(spacing = 8f, runSpacing = 8f) {
            Chip("Selected", selected = chip, onPressed = { chip = !chip })
            Chip("Menu", opensMenu = true, onPressed = {})
            Chip("Delete me", onDeleted = {})
            Chip("Inert")
            TonalChip("Tonal", cs.primaryContainer, cs.onPrimaryContainer)
            MetaChip("META")
        }
        LinearProgressIndicator(value = 0.35f)
        Divider()
        FlutterRow(spacing = 16f) {
            SkeletonPill(120f, 16f)
            SkeletonText(80f, style = AppTextStyle.Body.of())
            GlyphIcon(Glyphs.check)
        }
    }
}

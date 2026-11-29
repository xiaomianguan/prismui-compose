package com.prismui.showcase.pages

import androidx.compose.runtime.Composable
import androidx.compose.runtime.remember
import com.prismui.*
import com.prismui.showcase.ShowcaseScaffold

/** Groups folding under their headers in a lazy list, built only in view. */
@Composable
fun GroupsPage() {
    val groups = remember { (1..8).map { CollapsibleGroup(key = it, label = "Group $it", itemCount = 6) } }
    val state = rememberCollapsibleGroupsState(initiallyExpanded = true)
    val limit = collapsibleUnfoldingLimit
    ShowcaseScaffold("Groups", slivers = { registry ->
        sliverCollapsibleGroups(state, groups, registry, unfoldingLimit = limit) { g, i ->
            DecorationListItem(title = { Text("Group ${g + 1} item ${i + 1}") }, onPressed = {})
        }
    })
}

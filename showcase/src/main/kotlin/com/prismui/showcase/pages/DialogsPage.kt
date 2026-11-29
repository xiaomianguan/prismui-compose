package com.prismui.showcase.pages

import androidx.compose.runtime.Composable
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.ui.Modifier
import com.prismui.*
import com.prismui.navigation.navigator
import com.prismui.showcase.ShowcaseScaffold

@Composable
fun DialogsPage() {
    val nav = navigator
    val cs = Theme.colorScheme
    fun alert(content: @Composable () -> Unit) { showFloatingDialog<Unit>(nav, cs, content = content) }
    val pop = { nav.pop() }
    ShowcaseScaffold("Dialogs") {
        FilledButton(onPressed = {
            alert {
                AlertDialog(
                    title = "Delete this file?",
                    actions = listOf({ TextButton(pop) { Text("Cancel") } }, { TextButton(pop) { Text("OK") } }),
                ) { Text("This moves the file to the bin, where it stays for thirty days.") }
            }
        }) { Text("Alert") }
        FilledButton(onPressed = {
            alert {
                AlertDialog(
                    title = "Erase everything?",
                    destructive = true,
                    actions = listOf({ TextButton(pop) { Text("Cancel") } }, { TextButton(pop) { Text("Erase") } }),
                ) { Text("This cannot be undone.") }
            }
        }) { Text("Destructive") }
        FilledButton(onPressed = {
            alert {
                AlertDialog(
                    title = "Save changes?",
                    actions = listOf(
                        { TextButton(pop) { Text("Cancel") } },
                        { TextButton(pop) { Text("Discard") } },
                        { TextButton(pop) { Text("Save") } },
                    ),
                ) { Text("Your edits will be lost otherwise.") }
            }
        }) { Text("Three actions") }
        FilledButton(onPressed = { alert { InputDialog(title = "Rename", value = "Document", hintText = "Name") } }) { Text("Input") }
        FilledButton(onPressed = {
            nav.showSnapSheet<Unit>(cs.modalScrim, fitsContent = true) {
                FlutterColumn(stretch = false, crossAxisAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                    SheetToolBar(appBar = { AppBar(title = { Text("Sheet") }) })
                    val names = listOf("Share", "Duplicate", "Move")
                    ListSection(count = names.size, footer = "A sheet that fits its content.", last = true) { i ->
                        DecorationListItem(title = { Text(names[i]) }, onPressed = {})
                    }
                    SizedBoxExact(heightDp = 24f) {}
                }
            }
        }) { Text("Sheet") }
        FilledButton(onPressed = {
            nav.showSheet<Unit>(cs, isMobile = true) { com.prismui.NestedPagedSheet { SheetDemoPage(1) } }
        }) { Text("Paged sheet") }
        FilledButton(onPressed = {
            nav.showSnapSheet<Unit>(cs.modalScrim) { scroll ->
                val state = androidx.compose.foundation.lazy.rememberLazyListState()
                androidx.compose.foundation.lazy.LazyColumn(
                    Modifier.fillMaxSize().sheetScroll(scroll) { state.canScrollBackward },
                    state = state,
                ) {
                    item { SheetToolBar(appBar = { AppBar(title = { Text("Snap sheet") }) }) }
                    item {
                        ListSection(count = 20, last = true) { i ->
                            DecorationListItem(title = { Text("Row ${i + 1}") }, onPressed = {})
                        }
                    }
                }
            }
        }) { Text("Snap sheet") }
        FilledButton(onPressed = {
            nav.showModalSideSheet<Unit>(barrierColor = cs.modalScrim) {
                FlutterColumn(crossAxisAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                    SheetToolBar(appBar = { AppBar(title = { Text("Side sheet") }) }, dragHandle = false)
                    Text("A sheet at the trailing edge.")
                }
            }
        }) { Text("Side sheet") }
        FilledButton(onPressed = {
            nav.push(FormSheetRoute<Unit>(barrierColor = cs.modalScrim, builder = {
                FlutterColumn(crossAxisAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
                    SheetToolBar(appBar = { AppBar(title = { Text("Form sheet") }) }, dragHandle = false)
                    Padded(EdgeInsets.all(16f)) { Text("A form in a centered card.") }
                }
            }))
        }) { Text("Form sheet") }
    }
}

/** A page of the paged sheet demo, one row taller than the page before. */
@Composable
private fun SheetDemoPage(depth: Int) {
    val showInSheet = com.prismui.rememberShowInSheet()
    FlutterColumn(stretch = false, crossAxisAlignment = androidx.compose.ui.Alignment.CenterHorizontally) {
        SheetToolBar(appBar = { AppBar(title = { Text("Page $depth") }) })
        ListSection(count = depth + 1, footer = "Page $depth of a paged sheet.", last = true) { i ->
            if (i == 0) DecorationListItem(title = { Text("Next page") }, onPressed = { showInSheet { SheetDemoPage(depth + 1) } })
            else DecorationListItem(title = { Text("Row $i") }, onPressed = {})
        }
        SizedBoxExact(heightDp = 24f) {}
    }
}

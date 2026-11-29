# Navigation, sheets and dialogs

## The navigator

`PrismApp` holds the root `Navigator`, with your `home` as its first route.
Read it with `navigator` from any composable under it:

```kotlin
val nav = navigator
nav.push(CardRoute<Unit> { DetailPage() })
nav.pop()                       // or nav.pop(result)
nav.maybePop()                  // false at the root
nav.popUntil { it.isFirst }
```

`push` returns a `Deferred` that completes with whatever the route pops with:

```kotlin
scope.launch {
    val picked: String? = nav.push(CardRoute<String> { PickerPage() }).await()
}
```

`rememberPush()` gives a function that pushes a page with the right
transition for the view: a card on a phone, a fade on a wide window.

```kotlin
val push = rememberPush()
DecorationListItem(title = { Text("About") }, onPressed = { push { AboutPage() } })
```

## Routes

| Route | Transition |
| --- | --- |
| `CardRoute` | The iOS push: the page slides in over the one it covers, which slides back and dims. Swipe from the leading edge to go back, with a spring and rubber band. |
| `FadePageRoute` | A fade, for wide layouts. |
| `SnapSheetRoute` | A bottom sheet (via `showSnapSheet`). |
| `ModalSideSheetRoute` | A sheet from the trailing edge (via `showModalSideSheet`). |
| `FormSheetRoute` | A centred card (via `showFormSheet`). |
| `AnchoredPopupRoute` | Popup menus (via `PopupAnchor`). |

`PopScope` and `PopGuard` let a page intercept the back gesture, for example
to confirm discarding changes.

## Sheets

`showSnapSheet` opens a bottom sheet that rests at detents, given as fractions
of the screen height. It springs between them, and a drag past the lowest
dismisses it. The builder receives a `SheetScroll`. Hand it to your scrolling
content through `Modifier.sheetScroll`, so that a drag at the top of the
content moves the sheet instead:

```kotlin
nav.showSnapSheet<Unit>(Theme.colorScheme.modalScrim, detents = listOf(0.9)) { scroll ->
    val state = rememberScrollState()
    Column(Modifier.fillMaxSize()) {
        SheetToolBar(appBar = { AppBar(title = { Text("Custom color") }) })
        Box(Modifier.weight(1f).sheetScroll(scroll) { state.value > 0 }.verticalScroll(state)) {
            /* … */
        }
    }
}
```

`fitsContent = true` sizes the sheet to its content instead.

`showSheet(colorScheme, isMobile)` opens a bottom sheet on a phone and a side
sheet on a wide window. `PagedSheet` and `rememberShowInSheet` push further
pages inside one sheet, and the sheet resizes to each page.

## Dialogs

```kotlin
val nav = navigator
val cs = Theme.colorScheme
val result = showFloatingDialog<Boolean>(nav, cs) {
    AlertDialog(
        title = "Delete this file?",
        destructive = true,
        actions = listOf(
            { TextButton({ nav.pop(false) }) { Text("Cancel") } },
            { TextButton({ nav.pop(true) }) { Text("Delete") } },
        ),
    ) { Text("This cannot be undone.") }
}
```

`InputDialog(title, value, hintText, validator)` asks for one line of text.

## Popup and context menus

```kotlin
PopupAnchor(
    targetBuilder = { open -> TextButton(onPressed = open) { Text("Sort: $sort") } },
    popupBuilder = {
        PopupMenu(listOf("Name", "Date", "Size").map { s ->
            PopupMenuItem(s, checked = sort == s, onPressed = { sort = s })
        })
    },
)

ContextMenuRegion(menuItems = listOf(
    PopupMenuItem("Edit", glyph = Glyphs.copy, onPressed = ::edit),
    PopupMenuItem("Delete", danger = true, section = PopupMenuSection(), onPressed = ::delete),
)) { Row() }
```

An `IconButtonData` with `menuItems` turns an app-bar action into a menu
button.

## Banners

```kotlin
LocalBannerHost.current?.show("Saved", BannerLevel.Success)
```

Banners stack, merge repeats, can be swiped away and run `onTap` when tapped.

## Containers that open

`OpenContainer` turns a tile into a page. With
`OpenContainerTransition.Push` it pushes a card. With the zoom transition the
tile grows into the page and can be dragged back down into it.

```kotlin
OpenContainer<Unit>(
    closedContent = { open -> PressSurface(fill = cardColor, shape = AppShape.lg, onPressed = open) { Preview() } },
    openContent = { close -> FontFamilyPage() },
    closedShape = AppShape.lg,
)
```

## Bottom navigation

For a tabbed home screen, follow the sample's `MainScreen.kt`:

- keep the pages in a `HorizontalPager` (or `TabBarView`)
- lay a `NavigationDock` over the bottom
- provide `LocalBottomInset` with `NavigationDockDefaults.inset()`, so every
  page's `bottomInset` clears the dock

Use `NavigationBar` in a column for a docked bar, or `NavigationSidebar` on
wide windows.

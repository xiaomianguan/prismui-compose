# Components

A map of the library by area, with the main entry points. The sample's Home
tab has a live demo of most of these. Its demo pages in
`sample/src/main/kotlin/com/prismui/sample/demos/` are also the quickest
usage reference.

## Structure

| Component | Notes |
| --- | --- |
| `PrismApp` | App root: theme, navigator, overlays, text scale, Liquid Glass. |
| `PrismScaffold`, `ScaffoldBar`, `AppBar` | A page with a floating large-title bar. Also takes a `header`, a `foot` and `footActions`. |
| `SheetToolBar`, `SheetDragHandle` | The bar and handle at the top of a sheet. |
| `FloatingHeader`, `FloatingFootBar` | Headers and foot bars that float over a scrolling body. |
| `ViewScope`, `SafeArea`, `RemovePadding` | Layout context: phone or wide view, and system insets. |

## Lists

| Component | Notes |
| --- | --- |
| `ListGroup`, `ListSection`, `ListHeader`, `ListFooter` | Grouped, rounded lists. |
| `DecorationListItem`, `ListRow` | Rows with leading, title, subtitle and trailing slots, and a selected state. |
| `PrismListView`, `PrismLazyColumn` | Lazy lists for long content. |
| `PrismReorderableListView`, `ReorderableColumn` | Drag-to-reorder lists. |
| `SortModeScope`, `SortableItem`, `SortHandle` | An edit mode with handles. |
| `CollapsibleSection`, `CollapsibleGroups`, `sliverCollapsibleGroups` | Sections that fold open and shut. |
| `KeyedAnimatedList`, `AnimatedEntries` | Rows that animate in and out as the data changes. |
| `TableCells`, `TableColumnResizer` | Tables with resizable columns. |
| `Scrollbar`, `FloatingScrollbar` | Scrollbars. |

## Controls

| Component | Notes |
| --- | --- |
| `FilledButton`, `TextButton`, `OutlinedButton` | Label buttons. |
| `IconButton`, `FilledIconButton` | Icon buttons. |
| `TonalButton`, `TonalButtonGroup`, `TonalButtonTheme` | Tinted round buttons, as in bars and section headers. |
| `ConnectedButtonGroup`, `ConnectedButtonBar` | Buttons joined into one control. |
| `ElasticPress`, `ElasticButton` | The stretchy press iOS buttons have. |
| `Switch`, `Checkbox` | Toggles. |
| `SelectionCheck`, `SelectionBadge` | Selection marks. |
| `Slider` | Steps optionally, with a value label. Pass a custom `SliderShape` to change how it draws. |
| `SegmentedControl` | A row of segments with a sliding thumb. |
| `Chip`, `TonalChip`, `MetaChip` | Chips. |
| `TextField`, `TextFormField`, `SecretTextFormField`, `Form` | Text input with validation. `FilledInputTheme` gives the filled pill look. |
| `SearchField` | A search box. |

## Content

| Component | Notes |
| --- | --- |
| `Text`, `SelectableText`, `SelectionArea` | Themed text. Selection uses the library's own edit menu and loupe. |
| `GlyphIcon`, `AnimatedGlyph`, `Glyphs` | Vector glyph icons. |
| `Card`, `InfoHeader` | Cards and section headers with a glyph and actions. |
| `Surface`, `PressSurface` | Surfaces at a `SurfaceLevel`, optionally pressable. |
| `ProportionBar`, `LineChart` | Charts. |
| `LinearProgressIndicator`, `ActivityIndicator`, `LoadingBar` | Progress. |
| `SkeletonPill`, `SkeletonText` | Loading placeholders. |
| `NullStatus`, `EmptyIllustration`, `NullStatusSwitcher` | Empty and error states, with an animated illustration. |
| `Tooltip`, `TooltipText`, `HoverTooltip` | Tooltips. |
| `Divider` | A divider line. |

## Navigation chrome

| Component | Notes |
| --- | --- |
| `NavigationDock` | The floating dock, with lens and jelly selection, drag-to-select and glass. Pad bodies by `NavigationDockDefaults.inset()`. |
| `NavigationBar` | A docked bottom bar. |
| `NavigationSidebar` | A sidebar for wide windows, expandable in place or over the page. |
| `TabController`, `TabBarView` | Swipeable pages. |
| `BarItemPresence` | Bar items that fade, swell or swap glyphs as pages come and go. |

## Overlays

| Component | Notes |
| --- | --- |
| `PopupAnchor`, `PopupMenu`, `PopupMenuItem` | Menus, with sections, submenus, checks and danger items. |
| `ContextMenuRegion` | A long-press menu. |
| `AlertDialog`, `InputDialog`, `showFloatingDialog` | Alerts. `destructive = true` marks a destructive action. |
| `showSnapSheet`, `showSheet`, `showModalSideSheet`, `showFormSheet` | Sheets. See [navigation](navigation.md). |
| `PagedSheet`, `NestedPagedSheet`, `rememberShowInSheet` | Sheets that push pages inside themselves. |
| `OpenContainer` | A tile that opens into a page, pushed or zoomed. |
| `LocalBannerHost` | `.show(text, BannerLevel.Success)` drops a banner from the top. |

## Motion

| Component | Notes |
| --- | --- |
| `AnimatedSwitcher`, `FadeBox`, `FadeScaleBox` | Swap content with a transition. |
| `PageTransitionSwitcher`, `FadeThroughBox` | Material-style fade-through. |
| `AnimatedVisibility` | Shows and hides navigation, moving the layout with it. |
| `ThemeCrossFade` | Cross-fades between themes (`PrismApp` uses it). |
| `AnimationController`, `Curves`, `Easings` | A Flutter-style animation toolkit in `com.prismui.animation`. |

## Remote and keyboard

`PrismApp(remoteFocus = true)` makes the app work with a D-pad:

- focus lands in each route as it opens
- text fields open their keyboard when selected
- the arrow keys move between fields

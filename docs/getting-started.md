# Getting started

## Add the library

`prismui` is an Android library module (`com.prismui`). Include it in your
build and depend on it:

```kotlin
// settings.gradle.kts
include(":prismui")

// app/build.gradle.kts
dependencies {
    implementation(project(":prismui"))
}
```

It exposes Compose UI, foundation and animation through `api`, so you don't
need to add those yourself. It doesn't use Material 3.

## The app root: `PrismApp`

Every screen lives under one `PrismApp`. It sets up, from the outside in:

- the text scale (`textScale`, clamped to `minTextScale`..`maxTextScale`)
- the theme, cross-fading when it changes
- the Liquid Glass host, banners and the text loupe
- the root `Navigator`, whose first route is `home`

```kotlin
setContent {
    PrismApp(
        home = { HomePage() },
        theme = lightTheme,
        darkTheme = darkTheme,
        themeMode = ThemeMode.System,   // System, Light or Dark
        localizations = MyStrings,
        textScale = null,               // null follows the system font size
        liquidGlass = null,             // or LiquidGlassQuality.Standard / Ultra
    )
}
```

Call `enableEdgeToEdge()` in your activity: scaffolds draw under the system
bars and pad their content themselves.

### Localizations

Built-in components show a few strings, such as Cancel, Copy, Paste and Search.
Supply them through `UiLocalizations`:

```kotlin
object MyStrings : UiLocalizations {
    override val back = "Back"
    override val cancel = "Cancel"
    override val clearSearch = "Clear search"
    override val close = "Close"
    override val copy = "Copy"
    override val cut = "Cut"
    override val dialog = "Dialog"
    override val hidePassword = "Hide password"
    override val more = "More"
    override val noSearchResults = "No results"
    override val paste = "Paste"
    override val reset = "Reset"
    override val select = "Select"
    override val search = "Search"
    override val selectAll = "Select all"
    override val showLess = "Show less"
    override val showMore = "Show more"
    override val showPassword = "Show password"
    override val sort = "Sort"
    override val submit = "Submit"
}
```

### Phone and wide layouts

Components read `isMobileView` to choose a phone or a wide layout. For
example, `rememberPush()` slides a card on a phone and fades on a tablet. By
default `isMobileView` is true below 600dp. To decide it yourself, wrap the
navigator in a `ViewScope` through `builder`:

```kotlin
PrismApp(
    home = { HomePage() },
    builder = { content ->
        val conf = LocalConfiguration.current
        ViewScope(DpSize(conf.screenWidthDp.dp, conf.screenHeightDp.dp), isMobile = conf.screenWidthDp < 600, content = content)
    },
)
```

## A page

A page is a `PrismScaffold`: a bar and a body. The body runs under the bar,
which floats over it with a large title. The body pads itself by:

- `contentTopPadding`: clear of the bar
- `bottomInset`: clear of the navigation bar and any floating dock
- `ListInsets.current.margin`: the side margin for grouped lists, which
  varies with the window width

```kotlin
@Composable
fun SettingsPage() {
    val nav = navigator
    PrismScaffold(
        barHeight = scaffoldBarHeight(false),
        bar = {
            ScaffoldBar(isCompact = false) {
                AppBar(
                    leading = {
                        TonalButtonTheme {
                            IconButton(onPressed = { nav.pop() }, icon = { GlyphIcon(Glyphs.backFor(Theme.data.platform)) })
                        }
                    },
                    title = { Text("Settings") },
                )
            }
        },
        body = {
            val m = ListInsets.current.margin
            Padded(
                EdgeInsets(m, contentTopPadding, m, bottomInset + 16f),
                Modifier.prismVerticalScroll(rememberScrollState()),
            ) {
                FlutterColumn(stretch = true) {
                    ListSection(count = 1, title = "Account", atTop = true) {
                        DecorationListItem(title = { Text("Signed in") }, trailing = { Switch(true, onChanged = {}) })
                    }
                }
            }
        },
    )
}
```

For long lists, use `PrismListView(count, padding = …) { index -> … }` or
`PrismLazyColumn`, which are lazy.

Use `Modifier.prismVerticalScroll` rather than `verticalScroll`. While the
content fits, it takes no drag, so a route's swipe-back or a sheet's drag
gets it.

## Lists

Rows come in rounded groups:

- `ListGroup(count) { i -> … }`: a group with no title
- `ListSection(count, title, footer, atTop, last) { i -> … }`: a titled group
  with an optional footer
- `DecorationListItem(title, subtitle, leading, trailing, isSelected, onPressed)`:
  a standard row

```kotlin
ListSection(count = items.size, title = "Recent", footer = "Kept for 30 days") { i ->
    DecorationListItem(
        title = { Text(items[i].name) },
        subtitle = { Text(items[i].detail) },
        leading = { GlyphIcon(Glyphs.pin) },
        trailing = { GlyphIcon(Glyphs.chevronForward, size = 18f) },
        onPressed = { open(items[i]) },
    )
}
```

## Text and icons

- `Text` follows the theme's typography. Pick a size from `AppTextStyle`, such
  as `AppTextStyle.Headline.of()` or `AppTextStyle.Footnote.of(emphasized = true)`.
  The sizes follow the iOS Dynamic Type scale.
- Icons are vector glyphs drawn by `GlyphIcon(glyph, size, color, fill)`.
  `Glyphs` holds the library's own set. `AnimatedGlyph` morphs between
  outlined and filled.

## Next

- [Theming](theming.md)
- [Components](components.md)
- [Navigation, sheets and dialogs](navigation.md)

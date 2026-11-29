# Theming

## ThemeData

`PrismApp` takes a `ThemeData` for light and another for dark, and picks one
by `themeMode`. When the theme changes, the whole app cross-fades to it.

```kotlin
ThemeData(
    colorScheme = scheme,             // the colour roles
    fontFamily = null,                // null is the platform's own
    elevatedColorScheme = null,       // see "Dark mode" below
    platform = TargetPlatform.Android,
)
```

Inside a composable, read the active theme with `Theme.data` and its colours
with `Theme.colorScheme`.

## Seeded colour schemes

Build a full scheme from one seed colour, with the same HCT tonal palettes
Material You uses:

```kotlin
val light = seededColorScheme(Color(0xFF007AFF), Brightness.Light, ColorStyle.Vivid)
val dark = seededColorScheme(Color(0xFF007AFF), Brightness.Dark, ColorStyle.Vivid)
```

`ColorStyle` controls how strongly the seed colours the scheme:

| Style | Look |
| --- | --- |
| `Vivid` | The seed at full strength; surfaces stay neutral. |
| `Tinted` | Surfaces lean toward the seed. |
| `Soft` | A muted, pastel take on the seed. |
| `Monochrome` | Greys only. |

`ColorScheme.fromSeed(seed, brightness, style)` does the same, with `Soft` as
its default style.

To follow the system accent on Android 12+, seed from
`context.getColor(android.R.color.system_accent1_500)`.

## Dark mode and pure black

- `scheme.toPureBlack(true)` turns a dark scheme's page background to black,
  for OLED screens.
- `scheme.elevated` is the scheme raised surfaces use in dark mode. Pass it as
  `elevatedColorScheme` so cards and sheets read lighter than the page, as on
  iOS:

```kotlin
val darkScheme = seededColorScheme(seed, Brightness.Dark).toPureBlack(pureBlack)
val darkTheme = ThemeData(colorScheme = darkScheme, elevatedColorScheme = darkScheme.elevated)
```

## Surfaces

Each surface sits at a `SurfaceLevel`: `Page`, `Card`, `Block` or `Inset`.
Each level's colour comes from the scheme via `level.colorOf(scheme)`.
Inside a card, `raisedSurfaceLevel` gives the next level up. Use it for
anything you set on that card, so it stands out in both light and dark:

```kotlin
val cs = Theme.colorScheme
Surface(color = raisedSurfaceLevel.colorOf(cs), shape = AppShape.xl) {
    SurfaceScope(raisedSurfaceLevel) { /* rows here pick the level above */ }
}
```

## Shapes

Corners are rounded superellipses (iOS-style continuous corners). The tokens
are:

- `AppShape.xs`, `sm`, `md`, `lg`, `xl`, `xxl` and `full`
- `AppShape.circle`
- `AppShape.all(radius)` for any other radius

`AppCorner.fit(size)` picks the largest token that suits a box of that size.

## Typography

`AppTextStyle` follows the iOS Dynamic Type scale:

- `Display` and `LargeTitle`
- `Title1`, `PageTitle`, `Title2` and `Title3`
- `Headline` and `Body`
- `Callout` and `Subheadline`
- `Footnote`, `Caption1` and `Caption2`

`of()` resolves a style against the theme. `of(emphasized = true)` gives its
bold variant.

`ThemeData(fontFamily = …)` changes the family everywhere. Any Compose
`FontFamily` works, including a system family by name:

```kotlin
FontFamily(Typeface.create("serif", Typeface.NORMAL))
```

## Text scale

`PrismApp(textScale = 1.2f, minTextScale = 0.8f, maxTextScale = 1.4f)` scales
all text and the spacing that grows with it. A `textScale` of `null` follows
the system font size, still within the bounds.

## Example

The sample's `SampleApp.kt` and `Settings.kt` wire all of the above to saved
settings: seed or system colour, style, pure black, font and text scale.

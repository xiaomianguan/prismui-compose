# prismui-compose

A Jetpack Compose port of [prism_ui](https://github.com/chen08209/prism_ui),
an iOS-flavoured UI kit originally written for Flutter. It brings the same
components, motion and look to Android apps written in Compose: grouped lists,
large-title scaffolds, card page transitions, snap sheets, popup menus, a
floating navigation dock, seeded colour schemes and an optional Liquid Glass
material.

The library does not depend on Material 3. It ships its own theme, typography,
glyph icons, navigator and routes.

## Modules

| Module | What it is |
| --- | --- |
| [`prismui`](prismui) | The library (`com.prismui`). |
| [`sample`](sample) | A sample app: component demos, icon, colour and type galleries, and a full theme settings page. |

## Requirements

- minSdk 26, compileSdk 37, Java 17
- Kotlin 2.4 with the Compose compiler plugin
- Liquid Glass refraction and the press sparkle use AGSL shaders (API 33+).
  Older devices get a frosted fallback.

## Quick start

The library isn't published to a Maven repository yet. Add it to your build as
a module, either by copying `prismui/` in or with a composite build, then
depend on it:

```kotlin
// settings.gradle.kts
include(":prismui")

// app/build.gradle.kts
dependencies {
    implementation(project(":prismui"))
}
```

Wrap your app in `PrismApp`. It provides the theme, the navigator, the
overlay layers (popups, banners, the text loupe) and the text scale:

```kotlin
class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        setContent {
            PrismApp(
                home = { HomePage() },
                theme = ThemeData(colorScheme = seededColorScheme(Color(0xFF007AFF), Brightness.Light)),
                darkTheme = ThemeData(colorScheme = seededColorScheme(Color(0xFF007AFF), Brightness.Dark)),
                localizations = MyStrings, // your UiLocalizations
            )
        }
    }
}

@Composable
fun HomePage() {
    val push = rememberPush()
    PrismScaffold(
        barHeight = scaffoldBarHeight(false),
        bar = { ScaffoldBar(isCompact = false) { AppBar(title = { Text("Home") }) } },
        body = {
            val m = ListInsets.current.margin
            PrismListView(1, padding = EdgeInsets(m, contentTopPadding, m, bottomInset + 16f)) {
                ListSection(count = 2, title = "General", atTop = true) { i ->
                    DecorationListItem(
                        title = { Text(if (i == 0) "Profile" else "Settings") },
                        trailing = { GlyphIcon(Glyphs.chevronForward, size = 18f) },
                        onPressed = { push { DetailPage() } },
                    )
                }
            }
        },
    )
}
```

See [Getting started](docs/getting-started.md) for the full walkthrough.

## Documentation

- [Getting started](docs/getting-started.md): app setup, pages, lists, localization
- [Theming](docs/theming.md): seeded colour schemes, styles, dark and pure black, fonts, text scale
- [Components](docs/components.md): a map of every component
- [Navigation, sheets and dialogs](docs/navigation.md): the navigator, routes, sheets, popups, banners
- [Liquid Glass](docs/liquid-glass.md): turning it on, and how panes are drawn

## Sample app

`sample` is laid out like the [miuix](https://github.com/compose-miuix-ui/miuix)
example. It has five tabs (Home, Icons, Colors, Text and Settings) switched by
a floating dock or a docked bar, with a sidebar on wide screens. Settings →
Theme carries every option of [FlClash](https://github.com/Vialibrex/FlClash)'s
theme page:

- a live preview of the app
- theme mode and pure black
- theme colour, with custom colours from a grid, spectrum or HSB sliders
- colour style
- floating or docked bar
- slide or fade tab animation
- Liquid Glass
- font family
- text scaling

Settings are saved and apply at once.

```sh
./gradlew :sample:installDebug
```

## License

GNU General Public License v3.0, as the original prism_ui. See [LICENSE](LICENSE)
and [NOTICE](NOTICE) for the third-party code this port adapts.

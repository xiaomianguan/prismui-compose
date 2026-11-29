# Liquid Glass

An optional material after iOS 26's Liquid Glass. Panes refract and blur what
lies behind them, tint it, and catch a rim of light. When it's on, the
navigation dock, app-bar buttons, alerts, popup menus, the edit menu, banners
and the switch's lens are drawn as glass.

## Turning it on

```kotlin
PrismApp(home = { … }, liquidGlass = LiquidGlassQuality.Ultra)
```

| Value | Effect |
| --- | --- |
| `null` | No glass. Components draw their usual fills. |
| `LiquidGlassQuality.Standard` | Refraction and frost, with the haze folded into the frost and no colour dispersion. Cheaper. |
| `LiquidGlassQuality.Ultra` | The full effect, including chromatic dispersion at the edges. |

Read the current setting with `LocalLiquidGlass.current`.

## Requirements

Refraction runs an AGSL shader as a `RenderEffect`, so it needs API 33. On
older devices a pane frosts (blur, tint and rim) without bending what's
behind it.

## How panes are drawn

- **Backdrop sources.** `LiquidGlassHost` (set up by `PrismApp`), each route
  of the navigator and each scaffold body record what they draw.
- **Panes.** A pane (`Modifier.liquidGlassPane`, or the `LiquidGlass`
  composable) is lifted onto the nearest source and drawn over its content.
  It reads that source, the panes lifted before it, and the routes below. It
  never reads itself, so there's no feedback loop.
- **Pane order.** A pane draws over anything that comes later in the same
  source.
- **Fading.** `LiquidGlassFade` fades a pane and its glass together.
- **Barriers.** A route's barrier counts as part of the backdrop, so a glass
  alert over a dimmed page shows the dim once, not twice.

## Your own panes

```kotlin
val cs = Theme.colorScheme
LiquidGlass(
    style = LiquidGlassStyle.pill(cs),
    borderRadius = AppRadius.full,
) {
    Row(Modifier.padding(horizontal = 16.dp, vertical = 10.dp)) { Text("Now playing") }
}
```

`LiquidGlassStyle` controls each part of the effect:

- `tint`
- `blur`, `haze` and `hazeBlur`
- `refraction`
- `saturation` and `contrast`
- the rim

Ready-made styles include `LiquidGlassStyle.regular(cs)` and
`LiquidGlassStyle.pill(cs)`.

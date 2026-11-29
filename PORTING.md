# Porting log (prism_ui 0.1.3 → Jetpack Compose)

Source: ~/src/prism_ui (git ace24eedff50bcf66c0d052076e6f490629f80a5)

## Done
- hct/* → com.prismui.hct (bit-exact port of material_color_utilities subset)
- color.dart, color_scheme.dart → Color.kt, ColorScheme.kt
- Flutter engine RoundSuperellipse → foundation/Superellipse.kt

## Conventions
- BuildContext extensions → @Composable getters on `Theme` object / CompositionLocals.
- DefaultTextStyle → LocalTextStyle; IconTheme → LocalIconTheme.
- Theme/typography/metrics/scopes/surface/shape tokens; Flutter AnimationController, curves, springs (animation/)
- Glyph engine + catalog (icons/); PressSparkles (AGSL InkSparkle); CardSurface/PressSurface; PressRegion
- Buttons (common_button.dart), Card/InfoHeader, Tooltip, TooltipText/EmojiText, Switch, Checkbox,
  SelectionCheck/Badge, Slider, SegmentedControl, Divider, DisabledMask, ActivateBox, AnimatedSwitcher/FadeBox
- Popup menus (popup.dart), Dialogs, TextField/Form, ListKit, Scaffold/AppBar, Navigator/CardRoute
- ProportionBar, LineChart (Charts.kt), BannerHost/BannerLevel (Banner.kt, glass banner)
- NavigationBar, NullStatus/NullStatusSwitcher/EmptyIllustration (androidx graphics-shapes), SearchField,
  CollapsibleSection/Groups/Header + UnfoldMotion (column form; sliver form → see PrismList),
  TabController/TabBarView (HorizontalPager), PageTransitionSwitcher/FadeThroughTransition/FadeThroughBox,
  ThemeCrossFade (PixelCopy snapshot, new theme a frame later), AnimatedVisibility, AnimatedEntries/
  AnimatedSection/EntryTransitions/keepLeaving, TableColumn/TableCells/TableColumnResizer,
  KeyedAnimatedList (LazyColumn + animateItem placement)
- SnapSheetRoute/SheetModel/showSnapSheet (snap_sheet.dart: detents, spring, rubber band, float/scale,
  display-corner radii, nested-scroll handoff via Modifier.sheetScroll), Route.onBarrierTap/routeBelow
- NavigationDock/FloatingNavigationBar (lens, jelly, press swell, drag/fling select; glass bar, lens and warped lens content)
- BarItemPresence (in-place presence; overlay lift over zooms + glyph swap PORT-TODO)
- EditMenuRoute/EditMenu (edit_menu.dart) as Compose's text context menu: PrismTextContextMenuProvider on
  LocalTextContextMenuToolbarProvider (Compose 1.13 new context menu) + PrismTextToolbar fallback.
  Flutter's extra "Select" item on a collapsed selection isn't offered (Compose gives no word-select hook).
  Fields show the keyboard whenever they take focus, as Flutter's do.
- ContextMenuRegion, MinFilledButtonTheme/MinIconButtonTheme, CaptionIcon, FloatingFootBar,
  SortModeScope/SortableItem/SortHandle/SortableTrailing/DisclosureIndicator/DetailButton,
  ReorderableColumn + CommonProxyDecorator (Flutter ReorderableList semantics for a column of rows)
- Scrollbar/FloatingScrollbar (ScrollbarSource for ScrollState/LazyListState), OpenContainer (push, and the
  zoom route: frame morph, fades, cut-short close, shadow; interactive zoom dismissal PORT-TODO)
- SelectionArea (SelectionContainer), SelectableText (read-only field), CaretPopupLayout,
  ModalSideSheetRoute/showModalSideSheet, FormSheetRoute, showSheet/showFormSheet/showExtend
  (side sheet drag-back PORT-TODO; text loupe PORT-TODO: Compose shows Android's magnifier)
- NavigationSidebar (in-place expansion, stretching selection indicator; overlay pane PORT-TODO)
- tools/compare*.sh refuse to screenshot when the expected app isn't in front (a crash otherwise
  compares the other app with itself).

## Visual verification
- tools/textdiff.sh <route>: exact layout check. Flutter side: widget test (flutter_showcase/test/
  layout_dump_test.dart) with the device's Roboto, dumping every RenderParagraph's box and baseline in
  device px; Compose side: showcase with ?dumptext=1 (PrismDebug.dumpText logs every Text). Prints
  Compose − Flutter per text. Aim for 0.000 everywhere; whole-pixel-ish offsets are layout bugs.
- Compose showcase accepts ?picks=e,s,l to pin EmptyIllustration's random entrance/shape/layout.
- tools/compare.sh <route>: screenshots both showcases on the device, writes flutter|compose|diff.
- tools/run.sh <routes..>: rebuild+install Compose showcase, then compare.
- Flutter showcase reads the route via MethodChannel "showcase" (prism's navigator can't take deep-link stacks).
- Seeded color schemes verified bit-exact (prismui/src/test SchemeDumpTest vs flutter_showcase/test).

## Fidelity lessons
- Flutter resolves 'Roboto' to /system/fonts/Roboto-Regular.ttf (variable); Compose loads that file (Typography.kt).
- Compose snaps gaps to whole px; use FlutterColumn/FlutterRow/Wrap (foundation/FlexLayouts.kt) for fractional spacing.
- Label button padding uses textScaler.scale(15)/14 = 1.071, not the raw text scale.
- Exactness toolkit (foundation/ExactSize.kt, FlexLayouts.kt): children report fractional px sizes
  (ExactSize parent data; Text = lines × fontSize × height); ExactBox/Padded/FlutterColumn/Row/Wrap/
  ExpandedRow forward them; placeExact() places at whole px + layer translation for the fraction.
  Don't combine Modifier.layoutId with exact sizes (parent data clash) — use ExactBox(tag=).
- Fixed-size widgets publish their dp size with Modifier.exactSizeDp().
- List separators snap to the device pixel row like Flutter (root position).
- Elevation shadows (PhysicalShape/Material): Flutter on Impeller draws one tonal spot shadow —
  path dropped by `elevation` dp, blurred with sigma = elevation*0.57735+0.5 dp, alpha from
  SkShadowUtils tonal colors on color.alpha*0.25. Ported as drawPhysicalShadow; RenderNode shadows are far fainter.
- A childless ColoredBox in loose constraints is 0 wide (ProportionBar's empty track in a Column).
- Impeller's blur leaves a ±2 level tint over the blur's bounds; not reproduced (engine artifact).
- Text ink: Impeller rasterizes glyphs with FreeType slight (vertical) hinting into an atlas and snaps
  each glyph's bounds top with floor(baseline + top + 0.5) (text_contents.cc); hwui draws unhinted.
  Layout matches to 0.000 px, but glyph ink can differ within ±1 px per glyph. Not reproducible
  through Compose text; this is the bulk of the remaining pixel diff on text-heavy pages.
- Compose ceils text intrinsic widths; use MultiParagraph.getLineWidth for Flutter's widths.
- Compose constraints are whole pixels. ExactConstraints/measureExact (foundation/ExactSize.kt) carry
  the fractional bounds a parent means (73.5 px) to exact-aware children (Padded, ExactBox,
  ExactAlign, SizedBoxExact, CardSurfaceLayout, ExpandedRow, FieldRow, ConnectedButtonGroup).
  Never use Modifier.padding/height(dp)/Box for layout that Flutter does with fractional dp.
- Scrolling: PrismFlingBehavior ports Flutter's ClampingScrollSimulation (50–8000 dp/s) and
  FlutterVelocityTracker its LSQ estimator; use Modifier.prismVerticalScroll / PrismListView. Flutter on
  Android uses the platform touch slop (8 dp via gesture settings), not kTouchSlop — keep Compose's.
  Measured: slow swipe 0–5 px apart, fast fling ~12 px. (A sheet's content fling still uses Compose's.)
- PrismListView/prismItems: LazyColumn rows sized round(end)−round(start) from exact running offsets and
  drawn at the fraction, so long lists don't drift ~0.5 px per row.
- BasicTextField hides its decorator's exact size behind its own nodes: TextField reports it via
  ReportExact/CarryExact, and EditableLine gives the editable line Flutter's lines × height.

## Liquid glass (LiquidGlass.kt, LiquidGlassShader.kt)
- `?glass=ultra|standard` in both showcases turns PrismApp's liquidGlass on.
- The shader is liquid_glass.frag in AGSL, run as a RuntimeShader RenderEffect over a capture layer
  (pane rect inflated by Flutter's reach), chained before a blur ((σ−0.5)/0.57735). Haze is a second
  pass at hazeBlur drawn at `haze` alpha. Below API 33 a pane frosts (blur, tint, rim) without bending.
- Backdrops: LiquidGlassHost, each Navigator route and each Scaffold body are GlassBackdrop sources that
  record what they hold into a GraphicsLayer. A pane (`Modifier.liquidGlassPane`) is *lifted*: its node's
  whole drawing is recorded on a layer the nearest source draws over its own content, so the pane reads
  that source (plus earlier panes lifted onto it, plus lower routes) and never itself — no RenderNode
  cycle. Panes inside a lifted pane (LocalInLiftedPane) stay in its layer. LiquidGlassFade feeds alpha.
  Cost of lifting: a pane draws over anything later in the same source (Flutter paints in order).
- A route's barrier is the source's veil: drawn under it on screen and in a lower route's capture, but a
  pane on that route takes it from the shader's uVeil, as LiquidGlassVeil does (else it darkens twice).
- A pane with no hold paints its shadows before it, so its glass bends them (Flutter's order); held
  panes (alert, edit menu, popup) paint them after. The switch lens's colored lobes depend on this.
- Never read DrawScope.density inside a nested GraphicsLayer.record: it recurses (StackOverflow);
  pass the density in (drawBoxShadows(densityPx)).
- Verified on device, light + dark: dock 0.68%/0.83% (lens held: matches incl. dispersion), alert
  1.3% (fill exact), banner 0.44%, popup card 0.34%, switch lens held.
- Compare scripts quote the route for `adb shell` (an unquoted `&` dropped every later query param).

## Navigation, sheets and gestures
- DragBackRoute (navigation/DragBack.kt) is DragBackRouteMixin: CardRoute, ModalSideSheetRoute and the
  zoom (OpenContainerRoute: downward/axis-locked dismiss, rubber band, morph into the tile) build on it.
  Read a pointer delta before consuming the change: a consumed change reports no movement (this had
  silently broken the card drag back). A pop's settle always runs the release spring (Flutter's pop has
  the controller reversing already).
- prismVerticalScroll / PrismListView take no drag while their content fits, as Flutter's scroll views
  (no user offset), so a route's drag dismiss gets it.
- PagedSheet.kt: NavigatorResizable (sizes to the current route, lerping by its transition),
  SheetPagesNavigator, PagedSheetRoute, PagedSheet, NestedPagedSheet, rememberShowInSheet. Demo: Dialogs.
- Navigator gives each page a PageRest: its layout coordinates, inside its transitions (draw-time in
  CardRoute), are where it rests. BarItemPresence lifts a moving item into the app Overlay by recording
  its drawing and drawing it there at rest; arriving/leaving items in one slot pair up (glyph swap,
  pulse). BarItemGlyph(key) tells glyphs alike. Demo: /presence.
- Reorder: the gap controllers must allow −1 (a 0..1 controller clamped a row moving up). Proxies ride
  outside the sort mode, as Flutter's overlay does. PrismReorderableListView: /reorder.
- sliverCollapsibleGroups / rememberCollapsibleGroupsState: lazy groups in PrismLazyColumn. /groups.
- Sidebar without onToggle opens the expanded pane over the page in the app Overlay (read the padding
  through rememberUpdatedState: it changes after the first frame).
- Text: edit menu adds Select (word at caret) via appendTextContextMenuComponents; the bar's fit
  allows a pixel for whole-pixel rounding. Modifier.textLoupe ports TextLoupe on Modifier.magnifier;
  Compose's own text fields (TextField, SelectionArea) get it too: Loupe.kt finds foundation's
  MagnifierNode in the field's layout subtree (reflection over the node chain) and sets its
  PlatformMagnifierFactory to a java.lang.reflect.Proxy (the interfaces are Kotlin-internal with
  mangled names) whose magnifier drives LoupeState; LoupeHost (PrismApp root) records the app and
  draws the loupe magnifying that recording. Verified against Flutter mid-drag (2.3%, AA inside the
  pill). The field also takes focus when the long press fires, as Flutter's does, not on release.
- Remote: PrismApp(remoteFocus): focus lands in each route; fields open the keyboard on select
  (showKeyboardOnFocus=false until then), arrows at their edges move focus. A D-pad leaves the device
  in non-touch mode (focus highlights, auto-focus): tap once before screenshots.
- Helpers.kt: PopGuard, BackLayerScope, KeepScope (pins the lazy item), KeyboardInsetHold,
  FollowEnd/ScrollToEndBox, ListController, Hidden/ShowBarScrollBehavior, SheetOverhangLift,
  ArrivalHold (+ Route.holdArrival), RouteMotionHold, RouteSettledEffect, NextFrame, WidthBuilder,
  MemoBuilder.

- Barriers fade through Route.barrierCurve (ease, ModalRoute's default); the snap sheet's is linear
  (AnimatedModalBarrier) and an alert's follows its spring. Side sheet drag: 0.52% mid-drag.
- Bar item handover: pairing runs in the frame the items set off (yield, not a frame wait), as
  Flutter's post-frame callback. Recorded with screenrecord; every Flutter frame has a Compose frame
  within 1.65% on the button.

## The residual (0.1–1.2% per page) is glyph rasterization
Glyph shapes and positions match; only edge coverage differs. Two causes, neither reachable from
Compose: Android's Skia applies a colour-dependent text gamma/contrast pre-blend (white on blue:
Flutter edge 26/255 where Android gives 99), and Impeller snaps each glyph to whole pixels while
Android places glyphs at sub-pixel offsets. Tried: TextPaint.hinting (no effect), subpixel off (worse,
0.82% vs 0.68%: advances round too), linear text (no effect), drawing glyphs in another colour
offscreen and recolouring (worse, 0.90–1.02%). Per-pixel pairs under a fixed mask are not a clean
curve, because of the snapping, so a LUT inversion cannot cancel it either.

## Recording comparisons
screenrecord's variable frame timing makes a plain `ffmpeg -i x.mp4 %03d.png` emit tens of thousands of
duplicate frames (it ran the machine out of memory twice); extract with `-fps_mode passthrough`.
Verified this way: bar item handover on push (≤1.65%) and pop (≤1.75%, end 0.0%), side sheet open and
close (same edge trajectory), EmptyIllustration (each random Flutter draw matches its Compose pick at
0.40–0.47%; Flutter's picks are unseeded, so compare against all 32).

## Build
gradle.properties: -Xmx3g and kotlin.compiler.execution.strategy=in-process. With 6g plus a Kotlin
daemon plus Flutter builds the machine ran out of memory.

## Flutter-only plumbing with Compose equivalents (not ported by name)
inherited.dart scopes → composition locals (LocalItemPosition, LocalSheet, …); SheetProps/ExtendProps →
parameters; NoInputBorder → InputBorder.None; LiquidGlassCorners/Outline/Goo → LiquidGlassShape;
LiquidGlassScope → LocalLiquidGlass; LiquidGlassVeil → a route source's veil; CardRouteMixin/RootPage/
CardPageRoute → CardRoute/HomeRoute; sliver_list/* → LazyColumn + PrismListRegistry; shapes/* →
androidx graphics-shapes; Scrubbable/InitialPixelsInRange/SheetScrollController/ArrivalCacheExtent →
scroll internals Compose handles itself; PageTraversalPolicy → Compose's own 2D focus search.

## PORT-TODO tracker (grep PORT-TODO)
- none left in the library (grep PORT-TODO).

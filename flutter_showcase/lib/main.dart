import 'package:flutter/services.dart';
import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'l10n.dart';
import 'pages/pages.dart';

/// Showcase settings, shared with the Compose showcase: a seed, a style and
/// a brightness, all also settable from the launch route's query.
class ShowcaseSettings {
  static Color seed = const Color(0xFF007AFF);
  static ColorStyle style = ColorStyle.vivid;
  static Brightness brightness = Brightness.light;
  static LiquidGlassQuality? glass;
  static bool remote = false;
}

Future<void> main() async {
  WidgetsFlutterBinding.ensureInitialized();
  final name = await const MethodChannel('showcase')
      .invokeMethod<String>('route');
  final route = Uri.parse(name ?? '/');
  final q = route.queryParameters;
  if (q['dark'] == '1') ShowcaseSettings.brightness = Brightness.dark;
  if (q['style'] case final s?) {
    ShowcaseSettings.style = ColorStyle.values.byName(s);
  }
  if (q['seed'] case final s?) {
    ShowcaseSettings.seed = Color(int.parse(s, radix: 16) | 0xFF000000);
  }
  if (q['glass'] case final s?) {
    ShowcaseSettings.glass = LiquidGlassQuality.values.byName(s);
  }
  if (q['remote'] == '1') ShowcaseSettings.remote = true;
  runApp(ShowcaseApp(initialPage: route.path));
}

class ShowcaseApp extends StatelessWidget {
  const ShowcaseApp({super.key, required this.initialPage});

  final String initialPage;

  @override
  Widget build(BuildContext context) {
    final scheme = ColorScheme.fromSeed(
      seedColor: ShowcaseSettings.seed,
      brightness: ShowcaseSettings.brightness,
      style: ShowcaseSettings.style,
    );
    return PrismApp(
      debugShowCheckedModeBanner: false,
      liquidGlass: ShowcaseSettings.glass,
      remoteFocus: ShowcaseSettings.remote,
      theme: ThemeData(colorScheme: scheme),
      themeMode: ShowcaseSettings.brightness == Brightness.dark
          ? ThemeMode.dark
          : ThemeMode.light,
      darkTheme: ThemeData(colorScheme: scheme),
      localizationsDelegates: const [ShowcaseLocalizations.delegate],
      builder: (context, child) {
        final size = MediaQuery.sizeOf(context);
        return ViewScope(size: size, isMobile: size.width < 600, child: child!);
      },
      home: pageFor(initialPage),
    );
  }
}

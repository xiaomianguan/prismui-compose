import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

/// A bar action that the next page's, in the same slot, takes over: its glyph
/// swaps with a swell as the page pushes, and the action holds still.
class PresencePage extends StatelessWidget {
  const PresencePage({super.key, required this.depth});

  final int depth;

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Presence $depth',
      actions: [
        BarItemPresence(
          child: TonalButtonTheme(
            child: AppBarActionButton(
              data: IconButtonData(
                glyph: depth.isOdd ? Glyphs.pin : Glyphs.copy,
                tooltip: 'Next',
                onPressed: () => BaseNavigator.push(
                  context,
                  PresencePage(depth: depth + 1),
                ),
              ),
            ),
          ),
        ),
      ],
      children: [Text('Page $depth. Its action pushes the next.')],
    );
  }
}

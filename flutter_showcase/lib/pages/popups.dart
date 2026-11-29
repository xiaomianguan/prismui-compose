import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class PopupsPage extends StatefulWidget {
  const PopupsPage({super.key});

  @override
  State<PopupsPage> createState() => _PopupsPageState();
}

class _PopupsPageState extends State<PopupsPage> {
  var _sort = 'Name';

  List<PopupMenuItem> _items() => [
    PopupMenuItem(label: 'Copy', glyph: Glyphs.copy, onPressed: () {}),
    PopupMenuItem(label: 'Pin', glyph: Glyphs.pin, detail: '3', onPressed: () {}),
    PopupMenuItem(
      label: 'Sort by',
      glyph: Glyphs.sort,
      subItems: [
        for (final s in ['Name', 'Date', 'Size'])
          PopupMenuItem(
            label: s,
            checked: _sort == s,
            onPressed: () => setState(() => _sort = s),
          ),
      ],
    ),
    PopupMenuItem(
      label: 'Delete',
      glyph: Glyphs.close,
      danger: true,
      section: const PopupMenuSection(),
      onPressed: () {},
    ),
  ];

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Popups',
      children: [
        Row(
          children: [
            const Expanded(child: Text('A menu from an icon button:')),
            TonalButtonTheme(
              child: AppBarActionButton(
                data: IconButtonData(
                  glyph: Glyphs.more,
                  onPressed: () {},
                  menuItems: _items,
                ),
              ),
            ),
          ],
        ),
        PopupAnchor(
          targetBuilder: (open) => FilledButton(
            onPressed: open,
            child: Text('Sort: $_sort'),
          ),
          popupBuilder: (_) => PopupMenu(items: _items()),
          placement: PopupPlacement.overAnchorStart,
        ),
      ],
    );
  }
}

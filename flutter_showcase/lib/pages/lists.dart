import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class ListsPage extends StatefulWidget {
  const ListsPage({super.key});

  @override
  State<ListsPage> createState() => _ListsPageState();
}

class _ListsPageState extends State<ListsPage> {
  var _wifi = true;
  var _selected = 1;
  var _sorting = false;

  @override
  Widget build(BuildContext context) {
    final chevron = const GlyphIcon(Glyphs.chevronForward, size: 18);
    return ShowcaseScaffold(
      title: 'Lists',
      padded: false,
      children: [
        generateSection(
          title: 'General',
          atTop: true,
          items: [
            DecorationListItem(
              title: const Text('About'),
              trailing: chevron,
              onPressed: () {},
            ),
            DecorationListItem(
              leading: const GlyphIcon(Glyphs.search),
              title: const Text('Search'),
              trailing: const Text('Everywhere'),
              onPressed: () {},
            ),
            DecorationListItem(
              title: const Text('Wi-Fi'),
              subtitle: const Text('Connected to Home'),
              trailing: Switch(
                value: _wifi,
                onChanged: (v) => setState(() => _wifi = v),
              ),
              onPressed: () => setState(() => _wifi = !_wifi),
            ),
          ],
          footer: 'Settings that apply to the whole app, in light and dark.',
        ),
        generateSection(
          title: 'Actions',
          actions: [
            IconButtonData(glyph: Glyphs.sort, onPressed: () {}),
            IconButtonData(glyph: Glyphs.more, onPressed: () {}),
          ],
          items: [
            for (final (i, name) in ['Inbox', 'Drafts', 'Archive'].indexed)
              SelectedDecorationListItem(
                isSelected: _selected == i,
                onSelected: () => setState(() => _selected = i),
                onPressed: () => setState(() => _selected = i),
                title: Text(name),
              ),
          ],
        ),
        generateSection(
          items: [
            const DecorationListItem(title: Text('Disabled row')),
            DecorationListItem(
              invalid: true,
              title: const Text('Invalid row'),
              subtitle: const Text('Something is wrong here'),
              onPressed: () {},
            ),
          ],
          footer: 'A section without a title.',
          last: true,
        ),
        generateSection(
          title: 'Sorting',
          items: [
            DecorationListItem(
              title: const Text('Sort rows'),
              trailing: Switch(
                value: _sorting,
                onChanged: (v) => setState(() => _sorting = v),
              ),
            ),
          ],
        ),
        SortModeScope(
          sorting: _sorting,
          child: generateSection(
            items: [
              for (final (i, name) in ['Alpha', 'Beta', 'Gamma'].indexed)
                SortableItem(
                  index: i,
                  child: DecorationListItem(
                    title: Text(name),
                    trailing: const DisclosureIndicator(),
                    onPressed: () {},
                  ),
                ),
            ],
          ),
        ),
        const ListHeader(title: 'Header', caption: 'With a caption under it'),
        generateSection(
          items: [
            ContextMenuRegion(
              menuItems: [
                PopupMenuItem(label: 'Copy', glyph: Glyphs.copy, onPressed: () {}),
                PopupMenuItem(label: 'Pin', glyph: Glyphs.pin, onPressed: () {}),
              ],
              child: DecorationListItem(
                title: const Text('Long press me'),
                onPressed: () {},
              ),
            ),
          ],
          last: true,
        ),
      ],
    );
  }
}

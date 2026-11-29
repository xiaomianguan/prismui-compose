import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class SectionsPage extends StatefulWidget {
  const SectionsPage({super.key});

  @override
  State<SectionsPage> createState() => _SectionsPageState();
}

class _SectionsPageState extends State<SectionsPage> {
  var _items = [1, 2];
  var _next = 3;

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Sections',
      padded: false,
      children: [
        CustomScrollView(
          shrinkWrap: true,
          physics: const NeverScrollableScrollPhysics(),
          slivers: [
            SliverCollapsibleSection(
              label: 'Recent',
              itemCount: 3,
              itemBuilder: (context, i) => DecorationListItem(
                title: Text('Recent item ${i + 1}'),
                onPressed: () {},
              ),
            ),
            SliverCollapsibleSection(
              label: 'Archived',
              itemCount: 2,
              initiallyExpanded: false,
              itemBuilder: (context, i) => DecorationListItem(
                title: Text('Archived item ${i + 1}'),
                onPressed: () {},
              ),
            ),
            SliverCollapsibleSection(
              label: 'Pinned',
              itemCount: 1,
              collapsible: false,
              itemBuilder: (context, i) => DecorationListItem(
                title: const Text('Pinned item'),
                onPressed: () {},
              ),
            ),
          ],
        ),
        generateAnimatedSection(
          title: 'Animated',
          items: [
            for (final i in _items)
              DecorationListItem(
                key: ValueKey(i),
                title: Text('Entry $i'),
                onPressed: () {},
              ),
          ],
          footer: 'Entries grow in and collapse out.',
        ),
        Padding(
          padding: const EdgeInsets.symmetric(horizontal: 16),
          child: Row(
            spacing: 8,
            children: [
              FilledButton(
                onPressed: () => setState(() => _items = [..._items, _next++]),
                child: const Text('Add'),
              ),
              OutlinedButton(
                onPressed: () => setState(
                  () => _items = _items.isEmpty ? _items : _items.sublist(1),
                ),
                child: const Text('Remove'),
              ),
            ],
          ),
        ),
      ],
    );
  }
}

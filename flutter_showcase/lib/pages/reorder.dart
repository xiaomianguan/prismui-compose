import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

/// A long list sorted by dragging its rows, which lift out of the lazy list.
class ReorderPage extends StatefulWidget {
  const ReorderPage({super.key});

  @override
  State<ReorderPage> createState() => _ReorderPageState();
}

class _ReorderPageState extends State<ReorderPage> {
  final _rows = [for (var i = 1; i <= 30; i++) 'Row $i'];

  @override
  Widget build(BuildContext context) {
    return SortModeScope(
      sorting: true,
      child: ShowcaseScaffold(
        title: 'Reorder',
        itemCount: _rows.length,
        onReorderItem: (from, to) => setState(() {
          _rows.insert(to, _rows.removeAt(from));
        }),
        itemBuilder: (context, i) => ItemPositionProvider(
          key: ValueKey(_rows[i]),
          position: ItemPosition.get(i, _rows.length),
          child: SortableItem(
            index: i,
            child: DecorationListItem(
              title: Text(_rows[i]),
              trailing: const DisclosureIndicator(),
              onPressed: () {},
            ),
          ),
        ),
      ),
    );
  }
}

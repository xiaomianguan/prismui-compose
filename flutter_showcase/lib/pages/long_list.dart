import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class LongListPage extends StatelessWidget {
  const LongListPage({super.key});

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Long list',
      itemCount: 40,
      itemBuilder: (context, i) => ItemPositionProvider(
        position: ItemPosition.get(i, 40),
        child: DecorationListItem(
          title: Text('Row ${i + 1}'),
          subtitle: i % 3 == 0 ? const Text('With a subtitle') : null,
          onPressed: () {},
        ),
      ),
    );
  }
}

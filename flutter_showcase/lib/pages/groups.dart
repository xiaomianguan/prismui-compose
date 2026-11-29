import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

/// Groups folding under their headers in a lazy list, built only in view.
class GroupsPage extends StatelessWidget {
  const GroupsPage({super.key});

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Groups',
      slivers: [
        SliverCollapsibleGroups(
          initiallyExpanded: true,
          groups: [
            for (var g = 1; g <= 8; g++)
              CollapsibleGroup(key: g, label: 'Group $g', itemCount: 6),
          ],
          itemBuilder: (context, g, i) => DecorationListItem(
            title: Text('Group ${g + 1} item ${i + 1}'),
            onPressed: () {},
          ),
        ),
      ],
    );
  }
}

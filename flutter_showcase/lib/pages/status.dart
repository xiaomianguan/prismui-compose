import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class StatusPage extends StatelessWidget {
  const StatusPage({super.key});

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Status',
      children: [
        SizedBox(
          height: 560,
          child: NullStatus(
            illustration: Illustration.search,
            label: 'Nothing here yet',
            description: 'Items you add will show up in this list.',
            action: FilledButton(onPressed: () {}, child: const Text('Add item')),
          ),
        ),
      ],
    );
  }
}

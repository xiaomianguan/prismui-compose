import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class DialogsPage extends StatelessWidget {
  const DialogsPage({super.key});

  @override
  Widget build(BuildContext context) {
    void alert(Widget dialog) =>
        showFloatingDialog<void>(context: context, child: dialog);
    void pop(BuildContext context) => Navigator.of(context).pop();
    return ShowcaseScaffold(
      title: 'Dialogs',
      children: [
        FilledButton(
          onPressed: () => alert(
            Builder(
              builder: (context) => AlertDialog(
                title: 'Delete this file?',
                actions: [
                  TextButton(onPressed: () => pop(context), child: const Text('Cancel')),
                  TextButton(onPressed: () => pop(context), child: const Text('OK')),
                ],
                child: const Text(
                  'This moves the file to the bin, where it stays for thirty days.',
                ),
              ),
            ),
          ),
          child: const Text('Alert'),
        ),
        FilledButton(
          onPressed: () => alert(
            Builder(
              builder: (context) => AlertDialog(
                title: 'Erase everything?',
                destructive: true,
                actions: [
                  TextButton(onPressed: () => pop(context), child: const Text('Cancel')),
                  TextButton(onPressed: () => pop(context), child: const Text('Erase')),
                ],
                child: const Text('This cannot be undone.'),
              ),
            ),
          ),
          child: const Text('Destructive'),
        ),
        FilledButton(
          onPressed: () => alert(
            Builder(
              builder: (context) => AlertDialog(
                title: 'Save changes?',
                actions: [
                  TextButton(onPressed: () => pop(context), child: const Text('Cancel')),
                  TextButton(onPressed: () => pop(context), child: const Text('Discard')),
                  TextButton(onPressed: () => pop(context), child: const Text('Save')),
                ],
                child: const Text('Your edits will be lost otherwise.'),
              ),
            ),
          ),
          child: const Text('Three actions'),
        ),
        FilledButton(
          onPressed: () => alert(
            const InputDialog(title: 'Rename', value: 'Document', hintText: 'Name'),
          ),
          child: const Text('Input'),
        ),
        FilledButton(
          onPressed: () => showSheet<void>(
            context: context,
            builder: (context) => Column(
              mainAxisSize: MainAxisSize.min,
              children: [
                SheetToolBar(appBar: AppBar(title: const Text('Sheet'))),
                generateSection(
                  items: [
                    for (final name in ['Share', 'Duplicate', 'Move'])
                      DecorationListItem(title: Text(name), onPressed: () {}),
                  ],
                  footer: 'A sheet that fits its content.',
                  last: true,
                ),
                const SizedBox(height: 24),
              ],
            ),
          ),
          child: const Text('Sheet'),
        ),
        FilledButton(
          onPressed: () => showSheet<void>(
            context: context,
            props: nestedPagedSheetProps,
            builder: (context) =>
                NestedPagedSheet(builder: (context) => const _SheetPage(depth: 1)),
          ),
          child: const Text('Paged sheet'),
        ),
        FilledButton(
          onPressed: () => showSnapSheet<void>(
            context,
            builder: (context, controller) => ListView(
              controller: controller,
              padding: EdgeInsets.zero,
              children: [
                SheetToolBar(appBar: AppBar(title: const Text('Snap sheet'))),
                generateSection(
                  items: [
                    for (var i = 1; i <= 20; i++)
                      DecorationListItem(title: Text('Row $i'), onPressed: () {}),
                  ],
                  last: true,
                ),
              ],
            ),
          ),
          child: const Text('Snap sheet'),
        ),
        FilledButton(
          onPressed: () => showModalSideSheet<void>(
            context: context,
            barrierColor: context.colorScheme.modalScrim,
            builder: (context) => Column(
              children: [
                SheetToolBar(
                  dragHandle: false,
                  appBar: AppBar(title: const Text('Side sheet')),
                ),
                const Text('A sheet at the trailing edge.'),
              ],
            ),
          ),
          child: const Text('Side sheet'),
        ),
        FilledButton(
          onPressed: () => Navigator.of(context).push(
            FormSheetRoute<void>(
              barrierColor: context.colorScheme.modalScrim,
              barrierLabel: 'Close',
              builder: (context) => Column(
                mainAxisSize: MainAxisSize.min,
                children: [
                  SheetToolBar(
                    dragHandle: false,
                    appBar: AppBar(title: const Text('Form sheet')),
                  ),
                  const Padding(
                    padding: EdgeInsets.all(16),
                    child: Text('A form in a centered card.'),
                  ),
                ],
              ),
            ),
          ),
          child: const Text('Form sheet'),
        ),
      ],
    );
  }
}

/// A page of the paged sheet demo, one row taller than the page before.
class _SheetPage extends StatelessWidget {
  const _SheetPage({required this.depth});

  final int depth;

  @override
  Widget build(BuildContext context) {
    return Column(
      mainAxisSize: MainAxisSize.min,
      children: [
        SheetToolBar(appBar: AppBar(title: Text('Page $depth'))),
        generateSection(
          items: [
            DecorationListItem(
              title: const Text('Next page'),
              onPressed: () => showInSheet<void>(
                context,
                builder: (_) => _SheetPage(depth: depth + 1),
              ),
            ),
            for (var i = 1; i <= depth; i++)
              DecorationListItem(title: Text('Row $i'), onPressed: () {}),
          ],
          footer: 'Page $depth of a paged sheet.',
          last: true,
        ),
        const SizedBox(height: 24),
      ],
    );
  }
}

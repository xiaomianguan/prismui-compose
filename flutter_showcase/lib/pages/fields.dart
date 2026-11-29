import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class FieldsPage extends StatefulWidget {
  const FieldsPage({super.key});

  @override
  State<FieldsPage> createState() => _FieldsPageState();
}

class _FieldsPageState extends State<FieldsPage> {
  final _name = TextEditingController(text: 'Ada Lovelace');
  final _empty = TextEditingController();
  final _error = TextEditingController(text: 'not an email');
  final _counted = TextEditingController(text: 'Hello');
  final _filled = TextEditingController();
  final _secret = TextEditingController(text: 'hunter2');
  final _query = TextEditingController(text: 'prism');

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Fields',
      children: [
        TextField(controller: _name),
        TextField(
          controller: _empty,
          decoration: const InputDecoration(
            hintText: 'Hint text',
            helperText: 'Helper text under the field',
          ),
        ),
        TextField(
          controller: _error,
          decoration: const InputDecoration(errorText: 'Enter a valid email'),
        ),
        TextField(controller: _counted, maxLength: 20),
        TextField(
          controller: TextEditingController(text: '42'),
          decoration: const InputDecoration(
            prefixText: r'$ ',
            suffixText: 'USD',
            prefixIcon: GlyphIcon(Glyphs.search),
          ),
        ),
        const TextField(
          enabled: false,
          decoration: InputDecoration(hintText: 'Disabled'),
        ),
        FilledInputTheme(
          child: TextField(
            controller: _filled,
            decoration: const InputDecoration(hintText: 'Filled field'),
          ),
        ),
        SecretTextFormField(controller: _secret),
        SearchField(fill: context.colorScheme.surfaceContainerHighest),
        SearchField(controller: _query),
      ],
    );
  }
}

import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class ControlsPage extends StatefulWidget {
  const ControlsPage({super.key});

  @override
  State<ControlsPage> createState() => _ControlsPageState();
}

class _ControlsPageState extends State<ControlsPage> {
  var _on = true;
  var _off = false;
  bool? _check = true;
  var _slider = 0.4;
  var _stepped = 3.0;
  var _segment = 1;
  var _bar = 0;
  var _chip = true;

  @override
  Widget build(BuildContext context) {
    final cs = context.colorScheme;
    return ShowcaseScaffold(
      title: 'Controls',
      children: [
        Row(
          spacing: 8,
          children: [
            Switch(value: _on, onChanged: (v) => setState(() => _on = v)),
            Switch(value: _off, onChanged: (v) => setState(() => _off = v)),
            const Switch(value: true, onChanged: null),
            const Switch(value: false, onChanged: null),
          ],
        ),
        Row(
          children: [
            Checkbox(
              value: _check,
              onChanged: (v) => setState(() => _check = v),
            ),
            Checkbox(value: false, onChanged: (_) {}),
            Checkbox(value: null, onChanged: (_) {}),
            Checkbox(value: true, onChanged: (_) {}, isCircle: true),
            const Checkbox(value: true, onChanged: null),
            const SelectionCheck(),
            const SizedBox(width: 8),
            const SelectionBadge(),
            const SizedBox(width: 8),
            const SelectionBadge(tonal: true),
          ],
        ),
        Slider(value: _slider, onChanged: (v) => setState(() => _slider = v)),
        Slider(
          value: _stepped,
          min: 0,
          max: 5,
          divisions: 5,
          onChanged: (v) => setState(() => _stepped = v),
        ),
        const Slider(value: 0.7, onChanged: null),
        SegmentedControl(
          segments: const [(0, 'Day'), (1, 'Week'), (2, 'Month')],
          value: _segment,
          onChanged: (v) => setState(() => _segment = v),
        ),
        SegmentedControl(
          size: TonalButtonSize.section,
          segments: const [(0, 'All'), (1, 'Unread'), (2, 'Flagged')],
          value: _segment,
          onChanged: (v) => setState(() => _segment = v),
        ),
        ConnectedButtonBar(
          segments: const [(0, 'List'), (1, 'Grid'), (2, 'Map')],
          value: _bar,
          onChanged: (v) => setState(() => _bar = v),
        ),
        Wrap(
          spacing: 8,
          runSpacing: 8,
          children: [
            Chip(
              label: 'Selected',
              selected: _chip,
              onPressed: () => setState(() => _chip = !_chip),
            ),
            Chip(label: 'Menu', opensMenu: true, onPressed: () {}),
            Chip(label: 'Delete me', onDeleted: () {}),
            const Chip(label: 'Inert'),
            TonalChip(
              label: 'Tonal',
              color: cs.primaryContainer,
              foregroundColor: cs.onPrimaryContainer,
            ),
            const MetaChip(label: 'META'),
          ],
        ),
        const LinearProgressIndicator(value: 0.35),
        const Divider(),
        Row(
          spacing: 16,
          children: [
            const SkeletonPill(width: 120, height: 16),
            SkeletonText(width: 80, style: AppTextStyle.body.of(context)),
            const GlyphIcon(Glyphs.check),
          ],
        ),
      ],
    );
  }
}

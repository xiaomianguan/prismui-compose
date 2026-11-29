import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class ButtonsPage extends StatelessWidget {
  const ButtonsPage({super.key});

  @override
  Widget build(BuildContext context) {
    void tap() {}
    return ShowcaseScaffold(
      title: 'Buttons',
      children: [
        Text('Label buttons', style: AppTextStyle.headline.of(context)),
        Wrap(
          spacing: 8,
          runSpacing: 8,
          children: [
            FilledButton(onPressed: tap, child: const Text('Filled')),
            OutlinedButton(onPressed: tap, child: const Text('Outlined')),
            TextButton(onPressed: tap, child: const Text('Text')),
          ],
        ),
        Wrap(
          spacing: 8,
          runSpacing: 8,
          children: [
            FilledButton.icon(
              onPressed: tap,
              icon: const GlyphIcon(Glyphs.check),
              label: const Text('Done'),
            ),
            OutlinedButton.icon(
              onPressed: tap,
              icon: const GlyphIcon(Glyphs.copy),
              label: const Text('Copy'),
            ),
            TextButton.icon(
              onPressed: tap,
              icon: const GlyphIcon(Glyphs.search),
              label: const Text('Search'),
            ),
          ],
        ),
        Wrap(
          spacing: 8,
          runSpacing: 8,
          children: const [
            FilledButton(onPressed: null, child: Text('Disabled')),
            OutlinedButton(onPressed: null, child: Text('Disabled')),
            TextButton(onPressed: null, child: Text('Disabled')),
          ],
        ),
        Text('Icon buttons', style: AppTextStyle.headline.of(context)),
        Wrap(
          spacing: 8,
          children: [
            IconButton(onPressed: tap, icon: const GlyphIcon(Glyphs.close)),
            IconButton(onPressed: tap, icon: const GlyphIcon(Glyphs.more)),
            IconButton(
              onPressed: tap,
              isSelected: true,
              icon: const GlyphIcon(Glyphs.pin),
            ),
            IconButton.filled(
              onPressed: tap,
              icon: const GlyphIcon(Glyphs.check),
            ),
            const IconButton(onPressed: null, icon: GlyphIcon(Glyphs.eye)),
          ],
        ),
        Text('Glyphs', style: AppTextStyle.headline.of(context)),
        Wrap(
          spacing: 12,
          runSpacing: 12,
          children: [
            for (final glyph in [
              Glyphs.arrowBack,
              Glyphs.chevronBack,
              Glyphs.chevronForward,
              Glyphs.chevronDown,
              Glyphs.picker,
              Glyphs.caretDown,
              Glyphs.close,
              Glyphs.clearField,
              Glyphs.check,
              Glyphs.more,
              Glyphs.dragHandle,
              Glyphs.sort,
              Glyphs.search,
              Glyphs.pin,
              Glyphs.eye,
              Glyphs.eyeOff,
              Glyphs.copy,
              Glyphs.cut,
              Glyphs.paste,
              Glyphs.selectAll,
              Glyphs.sidebar(0),
            ])
              GlyphIcon(glyph, color: context.colorScheme.onSurface),
          ],
        ),
        Wrap(
          spacing: 12,
          runSpacing: 12,
          children: [
            for (final fill in [0.0, 0.25, 0.5, 0.75, 1.0])
              GlyphIcon(
                Glyphs.clearField,
                fill: fill,
                color: context.colorScheme.primary,
              ),
            for (final fill in [0.0, 0.5, 1.0])
              GlyphIcon(
                Glyphs.paste,
                fill: fill,
                color: context.colorScheme.primary,
              ),
          ],
        ),
        Text('Cards', style: AppTextStyle.headline.of(context)),
        Card(
          onPressed: tap,
          padding: const EdgeInsets.all(16),
          child: const Text('A pressable card'),
        ),
        OpenContainer<void>(
          transition: OpenContainerTransition.zoom,
          closedShape: AppShape.md,
          closedBuilder: (context, open) => Card(
            onPressed: open,
            padding: const EdgeInsets.all(16),
            child: const Text('Zooms into a page'),
          ),
          openBuilder: (context, close) => const ShowcaseScaffold(
            title: 'Zoomed',
            children: [Text('A page zoomed out of its tile.')],
          ),
        ),
        Row(
          spacing: 8,
          children: [
            Card(
              onPressed: tap,
              isSelected: true,
              fillsSelection: true,
              padding: const EdgeInsets.all(12),
              child: const Text('Selected'),
            ),
            Card(
              onPressed: tap,
              isError: true,
              padding: const EdgeInsets.all(12),
              child: const Text('Error'),
            ),
            const Card(padding: EdgeInsets.all(12), child: Text('Disabled')),
          ],
        ),
      ],
    );
  }
}

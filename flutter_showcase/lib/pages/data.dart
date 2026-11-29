import 'dart:math' as math;

import 'package:flutter/widgets.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

/// Fixed samples so both showcases draw the same chart.
final chartValues = [
  for (var i = 0; i < 40; i++)
    (math.sin(i / 3) + 1) * 20 + (i % 7) * 3.0,
];

class DataPage extends StatelessWidget {
  const DataPage({super.key});

  @override
  Widget build(BuildContext context) {
    final cs = context.colorScheme;
    return ShowcaseScaffold(
      title: 'Data',
      children: [
        const Text('Proportion bar'),
        ProportionBar(
          segments: [
            (value: 50, color: cs.primary),
            (value: 30, color: cs.tertiary),
            (value: 20, color: cs.error),
          ],
        ),
        const ProportionBar(segments: [(value: 0, color: Color(0xFF000000))]),
        ProportionBar(
          segments: [
            (value: 1, color: cs.primary),
            (value: 0, color: cs.tertiary),
            (value: 3, color: cs.secondary),
          ],
        ),
        const Text('Line chart'),
        SizedBox(
          height: 120,
          child: LineChart(
            values: chartValues,
            revision: 0,
            capacity: 30,
            minScale: 10,
            color: cs.primary,
            baselineRatio: 0.9,
          ),
        ),
        SizedBox(
          height: 80,
          child: LineChart(
            values: const [0, 0, 1, 0, 0],
            revision: 0,
            capacity: 20,
            minScale: 10,
            color: cs.error,
            baselineRatio: 0.5,
          ),
        ),
        const Text('Table'),
        LayoutBuilder(
          builder: (context, constraints) {
            const columns = [
              TableColumn('name', 'Name', flex: 1),
              TableColumn('size', 'Size', width: 80, end: true),
              TableColumn('kind', 'Kind', width: 100),
            ];
            final widths = tableColumnWidths(columns, constraints.maxWidth);
            Widget row(List<String> cells, {bool header = false}) => TableCells(
              columns: columns,
              widths: widths,
              height: 40,
              inset: 8,
              cells: [
                for (final c in cells)
                  Text(
                    c,
                    style: header
                        ? AppTextStyle.footnote.of(context, emphasized: true)
                        : AppTextStyle.subheadline.of(context),
                  ),
              ],
            );
            return Column(
              children: [
                row(['Name', 'Size', 'Kind'], header: true),
                row(['report.pdf', '1.2 MB', 'Document']),
                row(['photo.jpg', '840 KB', 'Image']),
              ],
            );
          },
        ),
      ],
    );
  }
}

class BannersPage extends StatefulWidget {
  const BannersPage({super.key});

  @override
  State<BannersPage> createState() => _BannersPageState();
}

class _BannersPageState extends State<BannersPage> {
  var _stacked = false;

  @override
  Widget build(BuildContext context) {
    return BannerHost(
      key: ValueKey(_stacked),
      stacked: _stacked,
      topInset: 0,
      child: Builder(
        builder: (context) {
          void show(String text, BannerLevel level) =>
              BannerHost.maybeOf(context)?.show(text, level: level);
          return ShowcaseScaffold(
            title: 'Banners',
            children: [
              Row(
                children: [
                  const Expanded(child: Text('Stacked')),
                  Switch(
                    value: _stacked,
                    onChanged: (v) => setState(() => _stacked = v),
                  ),
                ],
              ),
              FilledButton(
                onPressed: () => show('Saved to your library', BannerLevel.info),
                child: const Text('Info'),
              ),
              FilledButton(
                onPressed: () => show('Upload finished', BannerLevel.success),
                child: const Text('Success'),
              ),
              FilledButton(
                onPressed: () => show(
                  'Storage almost full. Free up some space to keep syncing your files.',
                  BannerLevel.warning,
                ),
                child: const Text('Warning'),
              ),
              FilledButton(
                onPressed: () => show('Could not connect', BannerLevel.error),
                child: const Text('Error'),
              ),
            ],
          );
        },
      ),
    );
  }
}

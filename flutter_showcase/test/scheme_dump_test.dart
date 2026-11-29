import 'dart:io';
import 'package:flutter/widgets.dart' hide Text;
import 'package:flutter_test/flutter_test.dart';
import 'package:prism_ui/prism_ui.dart';

String h(Color c) => c.toARGB32().toRadixString(16).padLeft(8, '0');

void main() {
  test('dump', () {
    final seeds = [0xFF007AFF, 0xFF6750A4, 0xFF34C759, 0xFFFF9500, 0xFFFF2D55, 0xFF8E8E93, 0xFFA2845E, 0xFF30B0C7];
    final b = StringBuffer();
    for (final s in seeds) {
      for (final st in ColorStyle.values) {
        for (final br in Brightness.values) {
          final c = ColorScheme.fromSeed(seedColor: Color(s), brightness: br, style: st);
          b.writeln([s.toRadixString(16), st.name, br.name, h(c.primary), h(c.onPrimary), h(c.primaryContainer), h(c.onPrimaryContainer),
            h(c.secondary), h(c.secondaryContainer), h(c.tertiary), h(c.tertiaryContainer), h(c.error), h(c.surface), h(c.onSurface),
            h(c.surfaceBright), h(c.surfaceDim), h(c.surfaceContainerLowest), h(c.surfaceContainerLow), h(c.surfaceContainer),
            h(c.surfaceContainerHigh), h(c.surfaceContainerHighest), h(c.onSurfaceVariant), h(c.outline), h(c.outlineVariant),
            h(c.inverseSurface), h(c.inversePrimary), h(c.primaryFixed), h(c.onTertiaryFixedVariant), h(c.success), h(c.warningContainer),
            h(c.elevated.surfaceContainerHighest)].join(' '));
        }
      }
    }
    File('/tmp/claude-1000/-home-puffercat-prismui-compose/ce3b57cb-9ca6-4e49-8140-aafdfc98bb32/scratchpad/flutter_schemes.txt').writeAsStringSync(b.toString());
  });
}

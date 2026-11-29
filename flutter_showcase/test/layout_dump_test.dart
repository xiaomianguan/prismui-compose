// Dumps where every text of a showcase page lays out, in device pixels, for
// comparing against the Compose showcase. Run:
//   flutter test test/layout_dump_test.dart --dart-define=ROUTE=/status
import 'dart:io';

import 'package:flutter/rendering.dart';
import 'package:flutter/services.dart';
import 'package:flutter_test/flutter_test.dart';
import 'package:prism_showcase/main.dart';

void main() {
  testWidgets('layout dump', (tester) async {
    final bytes = File('test/fonts/Roboto-Regular.ttf').readAsBytesSync();
    final loader = FontLoader('Roboto')
      ..addFont(Future.value(ByteData.sublistView(bytes)));
    await loader.load();
    const dpr = 2.625;
    tester.view.devicePixelRatio = dpr;
    tester.view.physicalSize = const Size(1080, 2400);
    tester.view.padding = const FakeViewPadding(top: 106, bottom: 63);
    tester.view.viewPadding = const FakeViewPadding(top: 106, bottom: 63);
    const route = String.fromEnvironment('ROUTE', defaultValue: '/');
    await tester.pumpWidget(ShowcaseApp(initialPage: route));
    for (var i = 0; i < 40; i++) {
      await tester.pump(const Duration(milliseconds: 100));
    }
    void visit(RenderObject o) {
      if (o is RenderParagraph) {
        final t = o.getTransformTo(null);
        final top = MatrixUtils.transformPoint(t, Offset.zero);
        final base = o.computeDistanceToActualBaseline(TextBaseline.alphabetic) ?? 0;
        final text = o.text.toPlainText().replaceAll('\n', ' ');
        // ignore: avoid_print
        print('TEXT x=${(top.dx * dpr).toStringAsFixed(3)} y=${(top.dy * dpr).toStringAsFixed(3)} '
            'w=${(o.size.width * dpr).toStringAsFixed(3)} h=${(o.size.height * dpr).toStringAsFixed(3)} '
            'baseline=${((top.dy + base) * dpr).toStringAsFixed(3)} "$text"');
      }
      o.visitChildren(visit);
    }
    visit(tester.binding.renderView);
    await tester.pump(const Duration(seconds: 1));
  });
}

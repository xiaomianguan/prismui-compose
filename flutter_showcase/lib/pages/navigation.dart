import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'pages.dart';

class NavigationPage extends StatefulWidget {
  const NavigationPage({super.key});

  @override
  State<NavigationPage> createState() => _NavigationPageState();
}

class _NavigationPageState extends State<NavigationPage>
    with SingleTickerProviderStateMixin {
  var _index = 0;
  late final _tabs = TabController(length: 3, vsync: this)
    ..addListener(() => setState(() {}));

  @override
  void dispose() {
    _tabs.dispose();
    super.dispose();
  }

  @override
  Widget build(BuildContext context) {
    return ShowcaseScaffold(
      title: 'Navigation',
      children: [
        const Text('Navigation bar'),
        MediaQuery.removePadding(
          context: context,
          removeBottom: true,
          removeTop: true,
          child: NavigationBar(
            selectedIndex: _index,
            onDestinationSelected: (i) => setState(() => _index = i),
            destinations: const [
              NavigationDestination(icon: GlyphIcon(Glyphs.search), label: 'Search'),
              NavigationDestination(icon: GlyphIcon(Glyphs.pin), label: 'Pinned'),
              NavigationDestination(icon: GlyphIcon(Glyphs.copy), label: 'Library'),
              NavigationDestination(icon: GlyphIcon(Glyphs.more), label: 'More'),
            ],
          ),
        ),
        const Text('Navigation dock'),
        NavigationDock(
          selectedIndex: _index,
          onSelected: (i) => setState(() => _index = i),
          destinations: const [
            NavigationDockDestination(glyph: Glyphs.search, label: 'Search'),
            NavigationDockDestination(glyph: Glyphs.pin, label: 'Pinned'),
            NavigationDockDestination(glyph: Glyphs.copy, label: 'Library'),
            NavigationDockDestination(glyph: Glyphs.more, label: 'More'),
          ],
        ),
        const Text('Sidebar'),
        SizedBox(
          height: 300,
          child: Row(
            crossAxisAlignment: CrossAxisAlignment.stretch,
            children: [
              NavigationSidebar(
                expanded: true,
                selectedIndex: _index,
                onSelected: (i) => setState(() => _index = i),
                onToggle: () {},
                destinations: const [
                  SidebarDestination(glyph: Glyphs.search, label: 'Search'),
                  SidebarDestination(glyph: Glyphs.pin, label: 'Pinned'),
                  SidebarDestination(glyph: Glyphs.copy, label: 'Library'),
                ],
              ),
              // Cannot widen in place: its toggle opens the pane over the page.
              NavigationSidebar(
                expanded: false,
                selectedIndex: _index,
                onSelected: (i) => setState(() => _index = i),
                destinations: const [
                  SidebarDestination(glyph: Glyphs.search, label: 'Search'),
                  SidebarDestination(glyph: Glyphs.pin, label: 'Pinned'),
                  SidebarDestination(glyph: Glyphs.copy, label: 'Library'),
                ],
              ),
            ],
          ),
        ),
        const Text('Tab view'),
        SegmentedControl(
          segments: const [(0, 'One'), (1, 'Two'), (2, 'Three')],
          value: _tabs.index,
          onChanged: (v) => _tabs.animateTo(v),
        ),
        SizedBox(
          height: 120,
          child: TabBarView(
            controller: _tabs,
            children: [
              for (final name in ['First page', 'Second page', 'Third page'])
                Center(child: Text(name, style: AppTextStyle.title2.of(context))),
            ],
          ),
        ),
      ],
    );
  }
}

import 'package:flutter/foundation.dart';
import 'package:flutter/widgets.dart';
import 'package:prism_ui/icons/icons.dart';
import 'package:prism_ui/prism_ui.dart';

import 'buttons.dart';
import 'controls.dart';
import 'data.dart';
import 'navigation.dart';
import 'sections.dart';
import 'status.dart';
import 'long_list.dart';
import 'reorder.dart';
import 'groups.dart';
import 'presence.dart';
import 'dialogs.dart';
import 'fields.dart';
import 'lists.dart';
import 'popups.dart';

/// Every showcase page by route. The Compose showcase mirrors this table.
final Map<String, (String, WidgetBuilder)> showcasePages = {
  '/buttons': ('Buttons', (_) => const ButtonsPage()),
  '/controls': ('Controls', (_) => const ControlsPage()),
  '/lists': ('Lists', (_) => const ListsPage()),
  '/fields': ('Fields', (_) => const FieldsPage()),
  '/dialogs': ('Dialogs', (_) => const DialogsPage()),
  '/popups': ('Popups', (_) => const PopupsPage()),
  '/data': ('Data', (_) => const DataPage()),
  '/banners': ('Banners', (_) => const BannersPage()),
  '/navigation': ('Navigation', (_) => const NavigationPage()),
  '/status': ('Status', (_) => const StatusPage()),
  '/sections': ('Sections', (_) => const SectionsPage()),
  '/longlist': ('Long list', (_) => const LongListPage()),
  '/reorder': ('Reorder', (_) => const ReorderPage()),
  '/groups': ('Groups', (_) => const GroupsPage()),
  '/presence': ('Presence', (_) => const PresencePage(depth: 1)),
};

Widget pageFor(String route) {
  final page = showcasePages[route];
  if (page != null) {
    return Builder(builder: page.$2);
  }
  return const HomePage();
}

final _noChange = ValueNotifier(0);
final _notLoading = ValueNotifier(false);

/// A component page: a floating app bar with the title and a back button
/// over a scrolling body, as both showcases lay it out.
class ShowcaseScaffold extends StatelessWidget {
  const ShowcaseScaffold({
    super.key,
    required this.title,
    this.children = const [],
    this.padded = true,
    this.itemCount = 0,
    this.itemBuilder,
    this.onReorderItem,
    this.slivers,
    this.actions = const [],
  });

  final String title;
  final List<Widget> children;

  /// Lays the body out as a lazy list of [itemCount] rows instead.
  final int itemCount;
  final IndexedWidgetBuilder? itemBuilder;

  /// Lays the rows out as a reorderable list, which hands its moves here.
  final ReorderCallback? onReorderItem;

  /// Lays the body out as these slivers instead.
  final List<Widget>? slivers;

  /// The app bar's actions.
  final List<Widget> actions;

  /// Pads the body 16 at the sides with 12 between items; a list page lays
  /// out its own insets.
  final bool padded;

  @override
  Widget build(BuildContext context) {
    final canPop = !(ModalRoute.of(context)?.isFirst ?? true);
    return PrismScaffold(
      bar: ScaffoldBar(
        isCompact: false,
        listenable: _noChange,
        loading: _notLoading,
        builder: (context) => AppBar(
          leading: canPop
              ? TonalButtonTheme(
                  child: Center(
                    child: IconButton(
                      onPressed: () => Navigator.of(context).pop(),
                      icon: GlyphIcon(
                        Glyphs.backFor(Theme.of(context).platform),
                      ),
                    ),
                  ),
                )
              : null,
          title: Text(title),
          actions: actions,
        ),
      ),
      body: Builder(
        builder: (context) => slivers != null
            ? CustomScrollView(
                slivers: [
                  SliverPadding(
                    padding: EdgeInsets.fromLTRB(
                      context.listInsets.margin,
                      context.contentTopPadding,
                      context.listInsets.margin,
                      context.bottomInset + 16,
                    ),
                    sliver: SliverMainAxisGroup(slivers: slivers!),
                  ),
                ],
              )
            : onReorderItem != null
            ? PrismReorderableListView(
                padding: EdgeInsets.fromLTRB(
                  context.listInsets.margin,
                  context.contentTopPadding,
                  context.listInsets.margin,
                  context.bottomInset + 16,
                ),
                itemCount: itemCount,
                itemBuilder: itemBuilder!,
                onReorderItem: onReorderItem!,
                proxyDecorator: commonProxyDecorator,
              )
            : itemBuilder != null
            ? PrismListView(
                padding: EdgeInsets.fromLTRB(
                  context.listInsets.margin,
                  context.contentTopPadding,
                  context.listInsets.margin,
                  context.bottomInset + 16,
                ),
                itemCount: itemCount,
                itemBuilder: itemBuilder!,
              )
            : SingleChildScrollView(
          padding: EdgeInsets.fromLTRB(
            padded ? 16 : context.listInsets.margin,
            context.contentTopPadding,
            padded ? 16 : context.listInsets.margin,
            context.bottomInset + 16,
          ),
          child: Column(
            crossAxisAlignment: CrossAxisAlignment.start,
            spacing: padded ? 12 : 0,
            children: children,
          ),
        ),
      ),
    );
  }
}

class HomePage extends StatelessWidget {
  const HomePage({super.key});

  @override
  Widget build(BuildContext context) {
    final entries = showcasePages.entries.toList();
    return ShowcaseScaffold(
      title: 'Prism UI',
      padded: false,
      children: [
        generateSection(
          title: 'Components',
          atTop: true,
          items: [
            for (final entry in entries)
              DecorationListItem(
                title: Text(entry.value.$1),
                trailing: const GlyphIcon(Glyphs.chevronForward, size: 18),
                onPressed: () => BaseNavigator.push(
                  context,
                  Builder(builder: entry.value.$2),
                ),
              ),
          ],
          footer: 'Flutter prism_ui ${kReleaseMode ? '' : '(debug)'}',
          last: true,
        ),
      ],
    );
  }
}

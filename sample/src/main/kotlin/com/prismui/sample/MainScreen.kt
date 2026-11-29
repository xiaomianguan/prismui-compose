package com.prismui.sample

import androidx.compose.animation.core.tween
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.pager.HorizontalPager
import androidx.compose.foundation.pager.rememberPagerState
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableIntStateOf
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.rememberCoroutineScope
import androidx.compose.runtime.saveable.rememberSaveable
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.graphicsLayer
import androidx.compose.ui.layout.onSizeChanged
import com.prismui.*
import com.prismui.animation.Curves
import com.prismui.icons.AnimatedGlyph
import com.prismui.icons.Glyph
import kotlinx.coroutines.Job
import kotlinx.coroutines.launch
import kotlin.math.abs

private class Tab(val label: String, val glyph: Glyph, val page: @Composable () -> Unit)

private val tabs = listOf(
    Tab("Home", AppGlyphs.dashboard) { HomeTab() },
    Tab("Icons", AppGlyphs.iconTile) { IconsTab() },
    Tab("Colors", AppGlyphs.palette) { ColorsTab() },
    Tab("Text", AppGlyphs.font) { TextStylesTab() },
    Tab("Settings", AppGlyphs.settings) { SettingsTab() },
)

/**
 * The miuix example's main screen: a page per tab and a bar to switch them,
 * here FlClash's home shell. A phone shows the floating dock or the docked
 * bar, as the theme page sets; a wide window a sidebar. A switch slides the
 * pages across, or, with the fade animation, cancels the slide and fades.
 */
@Composable
fun MainScreen() {
    val settings = LocalSettings.current
    val mobile = isMobileView
    val floating = settings.floatingBar
    var selected by rememberSaveable { mutableIntStateOf(0) }
    val pager = rememberPagerState(initialPage = selected) { tabs.size }
    val scope = rememberCoroutineScope()
    // As TabBarView does: a jump of more than one page swaps the current
    // page next to the target, so no page between shows on the way.
    var order by remember { mutableStateOf<List<Int>?>(null) }
    var switching by remember { mutableStateOf<Job?>(null) }
    var width by remember { mutableIntStateOf(1) }
    var sidebarExpanded by rememberSaveable { mutableStateOf(true) }

    fun toPage(index: Int) {
        if (index == selected && order == null && !pager.isScrollInProgress) return
        val from = order?.get(pager.currentPage) ?: pager.currentPage
        selected = index
        switching?.cancel()
        switching = scope.launch {
            if (order != null) { order = null; pager.scrollToPage(from) }
            if (!mobile) { pager.scrollToPage(index); return@launch }
            if (abs(index - from) > 1) {
                val adjacent = if (index > from) index - 1 else index + 1
                order = List(tabs.size) { it }.toMutableList().also { it[adjacent] = from; it[from] = adjacent }
                pager.scrollToPage(adjacent)
            }
            val fade = settings.tabAnimation == TabAnimation.Fade
            pager.animateScrollToPage(
                index,
                animationSpec = if (fade) tween(fadeTabDuration.toInt(), easing = { Curves.easeInOut.transform(it.toDouble()).toFloat() })
                else tween(kTabScrollDuration.toInt(), easing = { Curves.easeOut.transform(it.toDouble()).toFloat() }),
            )
            order = null
        }
    }

    val body: @Composable () -> Unit = {
        HorizontalPager(
            state = pager,
            modifier = Modifier.fillMaxSize().onSizeChanged { width = it.width.coerceAtLeast(1) },
            userScrollEnabled = false,
            beyondViewportPageCount = tabs.size,
            key = { order?.get(it) ?: it },
        ) { position ->
            val tab = tabs[order?.get(position) ?: position]
            val fade = settings.tabAnimation == TabAnimation.Fade
            Box(
                Modifier.fillMaxSize().graphicsLayer {
                    if (fade) {
                        val delta = ((position - pager.currentPage) - pager.currentPageOffsetFraction).coerceIn(-1f, 1f)
                        translationX = -delta * width
                        alpha = 1f - abs(delta)
                    }
                },
            ) { tab.page() }
        }
    }

    Surface(color = SurfaceLevel.Page.colorOf(Theme.colorScheme)) {
        if (!mobile) {
            Row(Modifier.fillMaxSize()) {
                NavigationSidebar(
                    destinations = tabs.map { SidebarDestination(it.glyph, it.label) },
                    selectedIndex = selected,
                    expanded = sidebarExpanded,
                    onSelected = ::toPage,
                    onToggle = { sidebarExpanded = !sidebarExpanded },
                )
                Box(Modifier.weight(1f)) { body() }
            }
            return@Surface
        }
        Column(Modifier.fillMaxSize()) {
            Box(Modifier.weight(1f).fillMaxWidth()) {
                CompositionLocalProvider(LocalBottomInset provides if (floating) NavigationDockDefaults.inset() else 0f) {
                    RemovePadding(left = true, right = true, bottom = true) { body() }
                }
                Box(Modifier.align(Alignment.BottomCenter).fillMaxWidth()) {
                    AnimatedVisibility(visible = floating, motion = VisibilityMotion.BottomNavigation) {
                        BarItemPresence {
                            RemovePadding(top = true, left = true, right = true) {
                                NavigationDock(
                                    destinations = tabs.map { NavigationDockDestination(it.glyph, it.label) },
                                    selectedIndex = selected,
                                    onSelected = ::toPage,
                                )
                            }
                        }
                    }
                }
            }
            AnimatedVisibility(visible = !floating, motion = VisibilityMotion.BottomNavigation) {
                RemovePadding(top = true, left = true, right = true) {
                    NavigationBar(
                        destinations = tabs.mapIndexed { i, t ->
                            NavigationDestination({ AnimatedGlyph(t.glyph, filled = i == selected) }, t.label)
                        },
                        selectedIndex = selected,
                        onDestinationSelected = ::toPage,
                    )
                }
            }
        }
    }
}

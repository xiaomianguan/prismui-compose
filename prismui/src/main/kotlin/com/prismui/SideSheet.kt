package com.prismui

import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.ui.Modifier
import androidx.compose.ui.draw.clipToBounds
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.layout.Layout
import androidx.compose.ui.unit.Constraints
import com.prismui.animation.CurvedAnimation
import com.prismui.animation.Easings
import com.prismui.foundation.BoxConstraints
import com.prismui.navigation.NavigatorState
import com.prismui.navigation.Route
import kotlinx.coroutines.CompletableDeferred
import kotlinx.coroutines.launch
import kotlin.math.min
import kotlin.math.roundToInt

private const val SIDE_ENTER = 300L
private const val SIDE_EXIT = 200L
private const val SIDE_MIN_WIDTH = 360f
private const val SIDE_MAX_WIDTH = 560f
private const val SIDE_WIDTH_FACTOR = 0.4f

private fun sideWidthFor(viewWidthDp: Float) = (viewWidthDp * SIDE_WIDTH_FACTOR).coerceIn(SIDE_MIN_WIDTH, SIDE_MAX_WIDTH)

/** A sheet at the trailing edge, sliding in over a scrim, for a wide view. */
class ModalSideSheetRoute<T>(
    private val builder: @Composable () -> Unit,
    private val backgroundColor: Color? = null,
    private val modalBarrierColor: Color? = null,
) : com.prismui.navigation.DragBackRoute<T>() {
    override val opaque = false
    override val barrierDismissible = true
    override val transitionDurationMillis = SIDE_ENTER
    override val reverseTransitionDurationMillis = SIDE_EXIT
    override val barrierColor: Color get() = modalBarrierColor ?: Color(0x8A000000)

    @Composable
    override fun BuildPage() {
        val cs = Theme.colorScheme
        val curved = androidx.compose.runtime.remember { CurvedAnimation(animation, Easings.standardDecelerate) }
        val rtl = androidx.compose.ui.platform.LocalLayoutDirection.current == androidx.compose.ui.unit.LayoutDirection.Rtl
        ElevatedSurfaceTheme {
            Layout(
                modifier = Modifier.fillMaxSize().clipToBounds(),
                content = {
                    // A drag toward the trailing edge closes it, following the finger.
                    Surface(modifier = dragBackModifier(rtl), color = backgroundColor ?: SurfaceLevel.Page.colorOf(cs), shape = AppShape.none) {
                        CompositionLocalProvider(LocalSheet provides SheetInfo(SheetType.SideSheet)) { builder() }
                    }
                },
            ) { ms, c ->
                val w = min(sideWidthFor(c.maxWidth / density) * density, c.maxWidth.toFloat())
                val p = ms.first().measure(Constraints.fixed(w.roundToInt(), c.maxHeight))
                layout(c.maxWidth, c.maxHeight) {
                    p.placeWithLayer(0, 0) {
                        val t = if (isDragBackActive) animation.value.toFloat() else curved.value.toFloat()
                        translationX = c.maxWidth - w * t
                    }
                }
            }
        }
    }
}

fun <T> NavigatorState.showModalSideSheet(backgroundColor: Color? = null, barrierColor: Color? = null, builder: @Composable () -> Unit): CompletableDeferred<T?> {
    val route = ModalSideSheetRoute<T>(builder, backgroundColor, barrierColor)
    push(route)
    return route.completer
}

private const val FORM_WIDTH = 440f
private const val FORM_MAX_HEIGHT = 720f
private const val FORM_MARGIN = 40f

/** The card a form sheet stands on. */
val formSheetShape = AppShape.all(AppCorner.alert)

/** A form in a card centered over the navigator, moving as a dialog does. */
class FormSheetRoute<T>(
    private val builder: @Composable () -> Unit,
    override val barrierColor: Color,
    private val backgroundColor: Color? = null,
) : AlertMotionRoute<T>() {
    override val barrierDismissible = true
    internal val dismissHandler = SheetDismissHandlerHolder()

    override fun onBarrierTap() {
        navigator.scope.launch {
            val h = dismissHandler.handler
            if (h != null) h() else navigator.maybePop()
        }
    }

    @Composable
    override fun BuildPage() {
        val cs = Theme.colorScheme
        val keyboard = viewInsets.bottom
        ElevatedSurfaceTheme {
            SafeArea {
                Padded(EdgeInsets(FORM_MARGIN, FORM_MARGIN, FORM_MARGIN, FORM_MARGIN + keyboard), Modifier.fillMaxSize()) {
                    ExactAlign(Modifier.fillMaxSize()) {
                        ConstrainedBoxExact(BoxConstraints(maxWidth = FORM_WIDTH, maxHeight = FORM_MAX_HEIGHT)) {
                            SizedBoxExact(widthDp = Float.POSITIVE_INFINITY) {
                                Surface(color = backgroundColor ?: SurfaceLevel.Page.colorOf(cs), shape = formSheetShape, clip = true) {
                                    RemoveViewInsets {
                                        CompositionLocalProvider(
                                            LocalSheet provides SheetInfo(SheetType.FormSheet),
                                            LocalSheetDismiss provides dismissHandler,
                                        ) { builder() }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
    }
}

/**
 * Opens [builder] as a sheet: a bottom sheet that fits its content in the
 * mobile layout, a side sheet elsewhere.
 */
fun <T> NavigatorState.showSheet(
    colorScheme: ColorScheme,
    isMobile: Boolean,
    detents: List<Double> = snapSheetDetents,
    backgroundColor: Color? = null,
    builder: @Composable () -> Unit,
): CompletableDeferred<T?> =
    if (isMobile) showSnapSheet(colorScheme.modalScrim, detents, fitsContent = true) { builder() }
    else showModalSideSheet(backgroundColor, colorScheme.modalScrim) {
        CompositionLocalProvider(LocalSheet provides SheetInfo(SheetType.SideSheet)) { builder() }
    }

/** Opens a form: a bottom sheet in the mobile layout, a centered card elsewhere. */
fun <T> NavigatorState.showFormSheet(
    colorScheme: ColorScheme,
    isMobile: Boolean,
    detents: List<Double> = snapSheetDetents,
    backgroundColor: Color? = null,
    builder: @Composable () -> Unit,
): CompletableDeferred<T?> {
    if (isMobile) return showSnapSheet(colorScheme.modalScrim, detents, fitsContent = true) { builder() }
    val route = FormSheetRoute<T>(builder, colorScheme.modalScrim, backgroundColor)
    push(route)
    return route.completer
}

/** Opens [builder] as a page on a phone (or when [forceFull]) and as a side sheet elsewhere. */
fun <T> NavigatorState.showExtend(isMobile: Boolean, forceFull: Boolean = false, builder: @Composable () -> Unit): CompletableDeferred<T?> {
    if (isMobile || forceFull) {
        val route = com.prismui.navigation.CardRoute<T> {
            CompositionLocalProvider(LocalSheet provides SheetInfo(SheetType.Page)) { builder() }
        }
        push(route)
        return route.completer
    }
    return showModalSideSheet(null, null, builder)
}

@Suppress("unused") private val unusedBox: @Composable () -> Unit = { Box {} }

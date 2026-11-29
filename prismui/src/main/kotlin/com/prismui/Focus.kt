package com.prismui

import androidx.compose.foundation.focusGroup
import androidx.compose.foundation.layout.Box
import androidx.compose.runtime.Composable
import androidx.compose.runtime.CompositionLocalProvider
import androidx.compose.runtime.State
import androidx.compose.runtime.compositionLocalOf
import androidx.compose.ui.Modifier
import androidx.compose.ui.focus.FocusDirection
import androidx.compose.ui.input.key.Key
import androidx.compose.ui.input.key.KeyEventType
import androidx.compose.ui.input.key.key
import androidx.compose.ui.input.key.onPreviewKeyEvent
import androidx.compose.ui.input.key.type

/**
 * A page's own focus scope: traversal leaving its edge goes on to the
 * controls around it (a sidebar, a bar) rather than wrapping inside.
 */
@Composable
fun PageFocusScope(modifier: Modifier = Modifier, content: @Composable () -> Unit) =
    Box(modifier.focusGroup()) { content() }

/** The keys a remote's select sends. */
val remoteSelectKeys = setOf(Key.DirectionCenter, Key.Enter, Key.NumPadEnter, Key.ButtonA)

/** Whether the app is driven by a remote: focus lands in each route, and fields open their keyboard on select. */
internal val LocalRemoteFocus = compositionLocalOf { false }

/** Whether a keyboard is up that covers the screen without insetting it. */
internal val LocalFloatingKeyboard = compositionLocalOf<State<Boolean>?> { null }

/**
 * Drives the app by remote when [enabled]: a route that opens moves focus to
 * its first control, a text field opens the keyboard only on select, and
 * arrows at a field's edges leave it instead of stalling the caret.
 */
@Composable
fun RemoteFocusAdapter(enabled: Boolean, floatingKeyboard: State<Boolean>? = null, content: @Composable () -> Unit) {
    CompositionLocalProvider(LocalRemoteFocus provides enabled, LocalFloatingKeyboard provides floatingKeyboard, content = content)
}

/** Whether a remote drives the app here. */
val isRemoteFocus: Boolean @Composable get() = LocalRemoteFocus.current

/**
 * For a text field under a remote: left at its start or right at its end,
 * and up or down, move focus out; select opens the keyboard.
 */
internal fun Modifier.remoteFieldKeys(
    enabled: Boolean,
    atStart: () -> Boolean,
    atEnd: () -> Boolean,
    moveFocus: (FocusDirection) -> Boolean,
    openKeyboard: () -> Unit,
): Modifier = if (!enabled) this else this.then(
    Modifier.onPreviewKeyEvent { e ->
        if (e.type != KeyEventType.KeyDown) return@onPreviewKeyEvent false
        when (e.key) {
            Key.DirectionLeft -> atStart() && moveFocus(FocusDirection.Left)
            Key.DirectionRight -> atEnd() && moveFocus(FocusDirection.Right)
            Key.DirectionUp -> moveFocus(FocusDirection.Up)
            Key.DirectionDown -> moveFocus(FocusDirection.Down)
            in remoteSelectKeys -> { openKeyboard(); true }
            else -> false
        }
    },
)

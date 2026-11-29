package com.prismui

import androidx.compose.foundation.layout.Arrangement
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.runtime.Composable
import androidx.compose.runtime.Immutable
import androidx.compose.runtime.ReadOnlyComposable
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.geometry.Size
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.style.TextOverflow
import androidx.compose.ui.unit.dp
import com.prismui.foundation.BoxConstraints
import com.prismui.foundation.ShapeBorder
import com.prismui.icons.Glyph
import com.prismui.icons.GlyphIcon
import kotlin.math.max

@Immutable
class Info(val label: String, val glyph: Glyph? = null)

const val appBarActionSpace = 4f

/** A section's header: a glyph, a label and its actions. */
@Composable
fun InfoHeader(
    info: Info,
    modifier: Modifier = Modifier,
    padding: EdgeInsets? = null,
    space: Float? = null,
    actions: List<@Composable () -> Unit> = emptyList(),
) {
    val actionInset = 8f.mAp()
    var next = padding ?: EdgeInsets.all(16f.mAp())
    if (actions.isNotEmpty()) next = next - EdgeInsets.symmetric(vertical = actionInset)
    val lineHeight = rememberMeasure().cardHeaderHeight
    val rowHeight = if (info.glyph == null) lineHeight else max(lineHeight, LocalIconTheme.current.size ?: Glyph.SIZE)
    Row(
        modifier.padding(next.toPadding()),
        horizontalArrangement = Arrangement.SpaceBetween,
        verticalAlignment = Alignment.CenterVertically,
    ) {
        Row(Modifier.weight(1f, fill = false), verticalAlignment = Alignment.CenterVertically) {
            if (info.glyph != null) {
                GlyphIcon(info.glyph, color = Theme.colorScheme.onSurfaceVariant)
                Spacer(Modifier.width(12.dp))
            }
            Box(Modifier.weight(1f, fill = false)) {
                TooltipText(info.label, maxLines = 1, overflow = TextOverflow.Ellipsis, style = cardHeaderStyle)
            }
        }
        Spacer(Modifier.width(8.dp))
        if (actions.isNotEmpty()) {
            Row(
                Modifier.height((rowHeight + actionInset * 2).dp),
                horizontalArrangement = Arrangement.spacedBy((space ?: appBarActionSpace).dp, Alignment.End),
                verticalAlignment = Alignment.CenterVertically,
            ) { actions.forEach { it() } }
        }
    }
}

const val commonCardIconSize = 20f

/** A pressable card or grouped row, highlighted as iOS 27 highlights a list cell. */
object Card {
    private val minimumSize = Size(64f, 40f)
    private const val MINIMUM_TAP_TARGET = 48f

    /** The smallest a card draws, which a compact visual density shrinks. */
    fun minimumOf(theme: ThemeData): BoxConstraints =
        theme.visualDensity.effectiveConstraints(BoxConstraints(minWidth = minimumSize.width, minHeight = minimumSize.height))

    /** [padding] as a card lays it out: density can shorten it, never narrow it. */
    fun paddingOf(theme: ThemeData, padding: EdgeInsets): EdgeInsets {
        val adj = theme.visualDensity.baseSizeAdjustment
        val dx = max(0f, adj.x)
        return EdgeInsets(
            max(0f, padding.left + dx), max(0f, padding.top + adj.y),
            max(0f, padding.right + dx), max(0f, padding.bottom + adj.y),
        )
    }

    fun tapTargetOf(theme: ThemeData): Size {
        if (theme.tapTargetSize != TapTargetSize.Padded) return Size.Zero
        val adj = theme.visualDensity.baseSizeAdjustment
        return Size(MINIMUM_TAP_TARGET + adj.x, MINIMUM_TAP_TARGET + adj.y)
    }

    /** The least a card takes up, whatever it draws. */
    @Composable
    @ReadOnlyComposable
    fun tapTarget(): Size = tapTargetOf(Theme.data)
}

@Composable
fun Card(
    modifier: Modifier = Modifier,
    isSelected: Boolean = false,
    onPressed: (() -> Unit)? = null,
    radius: Float? = null,
    padding: EdgeInsets? = null,
    enterAnimated: Boolean = false,
    shape: ShapeBorder? = null,
    isError: Boolean = false,
    statesController: WidgetStatesController? = null,
    inert: Boolean = false,
    fillsSelection: Boolean = false,
    fill: Color? = null,
    content: @Composable () -> Unit,
) {
    val theme = Theme.data
    val cs = theme.colorScheme
    val level = raisedSurfaceLevel
    val filled = isSelected && fillsSelection
    val (text, icon) = when {
        onPressed == null && !inert -> cs.onSurface.opacity38.let { it to it }
        isError -> cs.onErrorContainer to cs.onErrorContainer
        filled -> cs.onPrimary to cs.onPrimary
        else -> cs.onSurfaceVariant to cs.primary
    }
    val textStyle = AppTextStyle.Subheadline.of(emphasized = true).copy(color = text)
    val card: @Composable () -> Unit = {
        PressSurface(
            fill = when {
                isError -> cs.errorContainer
                filled -> cs.primary
                else -> fill ?: level.colorOf(cs)
            },
            shape = shape ?: AppShape.all(radius ?: AppCorner.md),
            modifier = if (enterAnimated) Modifier else modifier,
            inkColor = if (filled) text else null,
            ringColor = if (isError) cs.error else null,
            padding = Card.paddingOf(theme, padding ?: EdgeInsets.Zero),
            minimum = Card.minimumOf(theme),
            tapTarget = Card.tapTargetOf(theme),
            onPressed = onPressed,
            inert = inert,
            selected = isSelected,
            statesController = statesController,
        ) {
            DefaultTextStyle(textStyle) {
                IconTheme(IconThemeData(color = icon, size = commonCardIconSize)) {
                    SurfaceScope(level, content)
                }
            }
        }
    }
    if (enterAnimated) FadeScaleEnterBox(modifier) { card() } else card()
}

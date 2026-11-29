package com.prismui.sample

import androidx.compose.ui.geometry.Offset
import com.prismui.icons.*

private val PIf = kotlin.math.PI.toFloat()

/** FlClash's glyphs (lib/ui/icons/app_glyphs.dart, GPL-3.0), on prism's glyph grid. */
object AppGlyphs {
    val dashboard = Glyph(listOf(
    GlyphBox(3.5f, 3.5f, 10.5f, 11.5f, 2f),
    GlyphBox(13.5f, 3.5f, 20.5f, 9.5f, 2f),
    GlyphBox(3.5f, 14.5f, 10.5f, 20.5f, 2f),
    GlyphBox(13.5f, 12.5f, 20.5f, 20.5f, 2f),
  ))
    val proxies = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphOval(8.2f, 3.2f, 15.8f, 20.8f, role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(3.2f, 12f),
      v(20.8f, 12f),
    ), role = GlyphRole.Detail),
  ))
    val profiles = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5f, 3f, 2.5f),
      v(13.5f, 3f, 1f),
      v(19f, 8.5f, 1f),
      v(19f, 21f, 2.5f),
      v(5f, 21f, 2.5f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(13.5f, 3.2f),
      v(13.5f, 8.5f, 1.5f),
      v(18.8f, 8.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(8.5f, 12.5f),
      v(15.5f, 12.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(8.5f, 16f),
      v(13f, 16f),
    ), role = GlyphRole.Detail),
  ))
    val requests = Glyph(listOf(
    GlyphBox(3.5f, 3.5f, 20.5f, 20.5f, 5f),
    GlyphPolyline(listOf(
      v(9f, 16.5f),
      v(9f, 7.8f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(6.4f, 10.4f),
      v(9f, 7.8f, 0.4f),
      v(11.6f, 10.4f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(15f, 7.5f),
      v(15f, 16.2f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(12.4f, 13.6f),
      v(15f, 16.2f, 0.4f),
      v(17.6f, 13.6f),
    ), role = GlyphRole.Detail),
  ))
    val exchanges = Glyph(listOf(
    GlyphBox(3.5f, 3.5f, 20.5f, 20.5f, 5f),
    GlyphPolyline(listOf(
      v(7.5f, 9.2f),
      v(16.2f, 9.2f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(13.6f, 6.6f),
      v(16.2f, 9.2f, 0.4f),
      v(13.6f, 11.8f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(16.5f, 14.8f),
      v(7.8f, 14.8f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(10.4f, 12.2f),
      v(7.8f, 14.8f, 0.4f),
      v(10.4f, 17.4f),
    ), role = GlyphRole.Detail),
  ))
    val clock = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphPolyline(listOf(
      v(12f, 7.2f),
      v(12f, 12f, 0.6f),
      v(15.2f, 14f),
    ), role = GlyphRole.Detail),
  ))
    val connections = Glyph(listOf(
    GlyphCircle(12f, 5.2f, 2.4f),
    GlyphCircle(5.2f, 17.6f, 2.4f),
    GlyphCircle(18.8f, 17.6f, 2.4f),
    GlyphLink(Offset(12f, 5.2f), Offset(5.2f, 17.6f), 2.4f),
    GlyphLink(Offset(12f, 5.2f), Offset(18.8f, 17.6f), 2.4f),
    GlyphLink(Offset(5.2f, 17.6f), Offset(18.8f, 17.6f), 2.4f),
  ))
    val dns = Glyph(listOf(
    GlyphBox(3.5f, 3.5f, 20.5f, 10.5f, 2.5f),
    GlyphBox(3.5f, 13.5f, 20.5f, 20.5f, 2.5f),
    GlyphCircle(7.2f, 7f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(7.2f, 17f, 1.1f, role = GlyphRole.Detail, solid = true),
  ))
    val resources = Glyph(listOf(
    GlyphBox(3f, 3.5f, 21f, 8.5f, 1.8f),
    GlyphBox(4.5f, 10.8f, 19.5f, 20.5f, 2.2f),
    GlyphPolyline(listOf(
      v(10f, 14.2f),
      v(14f, 14.2f),
    ), role = GlyphRole.Detail),
  ))
    val logs = Glyph(listOf(
    GlyphBox(3f, 4.5f, 21f, 19.5f, 3.5f),
    GlyphPolyline(listOf(
      v(7.3f, 9.3f),
      v(9.9f, 11.9f, 0.4f),
      v(7.3f, 14.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(12.2f, 14.5f),
      v(16.2f, 14.5f),
    ), role = GlyphRole.Detail),
  ))
    val tools = Glyph(listOf(
    GlyphBox(3f, 7f, 21f, 20f, 2.8f),
    GlyphPolyline(listOf(
      v(9f, 7f),
      v(9f, 4.6f, 1.4f),
      v(15f, 4.6f, 1.4f),
      v(15f, 7f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(3.2f, 12.6f),
      v(9.6f, 12.6f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(14.4f, 12.6f),
      v(20.8f, 12.6f),
    ), role = GlyphRole.Detail),
    GlyphBox(10.4f, 11f, 13.6f, 14.4f, 1f, role = GlyphRole.Detail),
  ))
    val target = Glyph(listOf(
    GlyphArc(
      12f,
      12f,
      8.8f,
      PIf * -0.93f,
      PIf * 0.86f,
      role = GlyphRole.Line,
    ),
    GlyphArc(12f, 12f, 8.8f, PIf * 0.07f, PIf * 0.86f, role = GlyphRole.Line),
    GlyphCircle(12f, 12f, 2f),
  ))
    val arrowBack = Glyphs.arrowBack
    val chevronBack = Glyphs.chevronBack
    val chevronForward = Glyphs.chevronForward
    val chevronDown = Glyphs.chevronDown
    val chevronUp = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5.5f, 15.25f),
      v(12f, 8.75f, 0.4f),
      v(18.5f, 15.25f),
    ), role = GlyphRole.Line),
  ))
    val picker = Glyphs.picker
    val caretDown = Glyphs.caretDown
    val arrowUp = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 5f),
      v(12f, 19f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.5f, 11.5f),
      v(12f, 5f, 0.4f),
      v(18.5f, 11.5f),
    ), role = GlyphRole.Line),
  ))
    val arrowDown = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 5f),
      v(12f, 19f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.5f, 12.5f),
      v(12f, 19f, 0.4f),
      v(18.5f, 12.5f),
    ), role = GlyphRole.Line),
  ))
    val openExternal = Glyph(listOf(
    GlyphBox(3f, 3f, 21f, 21f, 3f),
    GlyphPolyline(listOf(
      v(7.6f, 16.4f),
      v(16.4f, 7.6f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(11f, 7.6f),
      v(16.4f, 7.6f, 0.4f),
      v(16.4f, 13f),
    ), role = GlyphRole.Detail),
  ))
    val undo = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5f, 9f),
      v(19f, 9f, 4.8f),
      v(19f, 18.6f, 4.8f),
      v(9f, 18.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8.8f, 5.2f),
      v(5f, 9f, 0.4f),
      v(8.8f, 12.8f),
    ), role = GlyphRole.Line),
  ), matchTextDirection = true)
    val redo = Glyph(listOf(
    GlyphPolyline(listOf(
      v(19f, 9f),
      v(5f, 9f, 4.8f),
      v(5f, 18.6f, 4.8f),
      v(15f, 18.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(15.2f, 5.2f),
      v(19f, 9f, 0.4f),
      v(15.2f, 12.8f),
    ), role = GlyphRole.Line),
  ), matchTextDirection = true)
    val sync = Glyph(listOf(
    GlyphArc(
      12f,
      12f,
      7.78f,
      PIf * 1.144f,
      PIf * 0.889f,
      role = GlyphRole.Line,
    ),
    GlyphPolyline(listOf(
      v(5f, 5f),
      v(5f, 8.6f, 0.4f),
      v(8.6f, 8.6f),
    ), role = GlyphRole.Line),
    GlyphArc(
      12f,
      12f,
      7.78f,
      PIf * 0.144f,
      PIf * 0.889f,
      role = GlyphRole.Line,
    ),
    GlyphPolyline(listOf(
      v(19f, 19f),
      v(19f, 15.4f, 0.4f),
      v(15.4f, 15.4f),
    ), role = GlyphRole.Line),
  ))
    val refresh = Glyph(listOf(
    GlyphArc(
      12f,
      12f,
      7.78f,
      PIf * 0.19f,
      PIf * 1.666f,
      role = GlyphRole.Line,
    ),
    GlyphPolyline(listOf(
      v(19f, 5f),
      v(19f, 8.6f, 0.4f),
      v(15.4f, 8.6f),
    ), role = GlyphRole.Line),
  ))
    val reset = Glyph(listOf(
    GlyphArc(
      12f,
      13.77f,
      7.07f,
      PIf * 1.15f,
      PIf * -1.65f,
      role = GlyphRole.Line,
    ),
    GlyphPolyline(listOf(
      v(12f, 6.7f),
      v(9.9f, 6.7f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(13.7f, 10.5f),
      v(9.9f, 6.7f, 0.4f),
      v(13.7f, 2.9f),
    ), role = GlyphRole.Line),
  ))
    val autoCheckUpdate = Glyph(listOf(
    GlyphArc(12f, 12f, 8.2f, 0f, PIf * 1.75f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.8f, 6.2f),
      v(20.2f, 8.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(20.2f, 3.8f),
      v(20.2f, 8.4f, 0.4f),
      v(15.6f, 8.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 8f),
      v(12f, 12f, 0.6f),
      v(14.6f, 13.6f),
    ), role = GlyphRole.Line),
  ))
    val export = Glyph(listOf(
    GlyphPolyline(listOf(
      v(8.4f, 10.5f),
      v(5f, 10.5f, 1.5f),
      v(5f, 21f, 2.8f),
      v(19f, 21f, 2.8f),
      v(19f, 10.5f, 1.5f),
      v(15.6f, 10.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 15.6f),
      v(12f, 3f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8.2f, 6.8f),
      v(12f, 3f, 0.4f),
      v(15.8f, 6.8f),
    ), role = GlyphRole.Line),
  ))
    val upload = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4.5f, 16.4f),
      v(4.5f, 20f, 2.2f),
      v(19.5f, 20f, 2.2f),
      v(19.5f, 16.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 15.4f),
      v(12f, 3.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8.2f, 7.3f),
      v(12f, 3.5f, 0.4f),
      v(15.8f, 7.3f),
    ), role = GlyphRole.Line),
  ))
    val add = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 5f),
      v(12f, 19f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5f, 12f),
      v(19f, 12f),
    ), role = GlyphRole.Line),
  ))
    val remove = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5f, 12f),
      v(19f, 12f),
    ), role = GlyphRole.Line),
  ))
    val addCircle = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 7.8f),
      v(12f, 16.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(7.8f, 12f),
      v(16.2f, 12f),
    ), role = GlyphRole.Line),
  ))
    val removeCircle = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(7.8f, 12f),
      v(16.2f, 12f),
    ), role = GlyphRole.Line),
  ))
    val close = Glyphs.close
    val clearField = Glyphs.clearField
    val check = Glyphs.check
    val checkDouble = Glyph(listOf(
    GlyphPolyline(listOf(
      v(2.9f, 12.5f),
      v(6.7f, 16.3f),
      v(14.45f, 7.9f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(11.8f, 16.3f),
      v(13.2f, 17.7f),
      v(20.95f, 9.3f),
    ), role = GlyphRole.Line),
  ))
    val checkCircle = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphPolyline(listOf(
      v(7.59f, 12.3f),
      v(10.49f, 15.2f),
      v(16.41f, 8.79f),
    ), role = GlyphRole.Detail),
  ))
    val block = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.78f, 5.78f),
      v(18.22f, 18.22f),
    ), role = GlyphRole.Line),
  ))
    val info = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphCircle(12f, 7.5f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(12f, 11.8f),
      v(12f, 16.7f),
    ), role = GlyphRole.Detail),
  ))
    val warning = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 1.6f, 3f),
      v(21.9f, 20.3f, 2.5f),
      v(2.1f, 20.3f, 2.5f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(12f, 9f),
      v(12f, 12.1f),
    ), role = GlyphRole.Detail),
    GlyphCircle(12f, 16.2f, 1.4f, role = GlyphRole.Detail, solid = true),
  ))
    val error = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphPolyline(listOf(
      v(12f, 7.3f),
      v(12f, 12.2f),
    ), role = GlyphRole.Detail),
    GlyphCircle(12f, 16.5f, 1.4f, role = GlyphRole.Detail, solid = true),
  ))
    val more = Glyphs.more
    val moreCircle = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphCircle(7.4f, 12f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(12f, 12f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(16.6f, 12f, 1.4f, role = GlyphRole.Detail, solid = true),
  ))
    val dragHandle = Glyphs.dragHandle
    val sort = Glyphs.sort
    val filter = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4f, 7f),
      v(20f, 7f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(7f, 12f),
      v(17f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(10f, 17f),
      v(14f, 17f),
    ), role = GlyphRole.Line),
  ))
    val textShort = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4f, 9f),
      v(20f, 9f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4f, 15f),
      v(13f, 15f),
    ), role = GlyphRole.Line),
  ), matchTextDirection = true)
    val wrap = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4f, 6f),
      v(20f, 6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4f, 12f),
      v(20f, 12f, 3f),
      v(20f, 18f, 3f),
      v(11f, 18f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(13.8f, 15.2f),
      v(11f, 18f, 0.4f),
      v(13.8f, 20.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4f, 18f),
      v(6.5f, 18f),
    ), role = GlyphRole.Line),
  ), matchTextDirection = true)
    val listAdd = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4f, 4.4f),
      v(20f, 4.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4f, 9.2f),
      v(20f, 9.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4f, 14f),
      v(10f, 14f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17f, 13.4f),
      v(17f, 20.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(13.6f, 16.8f),
      v(20.4f, 16.8f),
    ), role = GlyphRole.Line),
  ), matchTextDirection = true)
    val edit = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4f, 20f, 1f),
      v(8.75f, 18.75f, 1f),
      v(20.25f, 7.25f, 1.5f),
      v(16.75f, 3.75f, 1.5f),
      v(5.25f, 15.25f, 1f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(13.25f, 7.25f),
      v(16.75f, 10.75f),
    ), role = GlyphRole.Detail),
  ))
    val compose = Glyph(listOf(
    GlyphPolyline(listOf(
      v(9.4f, 6.2f),
      v(4f, 6.2f, 2.5f),
      v(4f, 20.2f, 2.5f),
      v(18f, 20.2f, 2.5f),
      v(18f, 14.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(9f, 15.2f, 1f),
      v(13.75f, 13.95f, 1f),
      v(20.75f, 6.95f, 1.5f),
      v(17.25f, 3.45f, 1.5f),
      v(10.25f, 10.45f, 1f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(13.75f, 6.95f),
      v(17.25f, 10.45f),
    ), role = GlyphRole.Detail),
  ))
    val delete = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5.8f, 6.8f),
      v(18.2f, 6.8f),
      v(17.2f, 21f, 2.5f),
      v(6.8f, 21f, 2.5f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(10f, 10.5f),
      v(10f, 17.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(14f, 10.5f),
      v(14f, 17.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(3.8f, 6.8f),
      v(20.2f, 6.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(9f, 6.8f),
      v(9f, 3.2f, 1.4f),
      v(15f, 3.2f, 1.4f),
      v(15f, 6.8f),
    ), role = GlyphRole.Line),
  ))
    val clearAll = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4.24f, 8.6f),
      v(13.16f, 8.6f),
      v(12.44f, 18.8f, 1.8f),
      v(4.96f, 18.8f, 1.8f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(8.7f, 12f),
      v(8.7f, 15.3f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(3f, 8.6f),
      v(14.4f, 8.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(6.2f, 8.6f),
      v(6.2f, 5f, 1.4f),
      v(11.2f, 5f, 1.4f),
      v(11.2f, 8.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17f, 11.2f),
      v(21f, 11.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17f, 14.9f),
      v(20.4f, 14.9f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17f, 18.6f),
      v(19.8f, 18.6f),
    ), role = GlyphRole.Line),
  ))
    val copy = Glyphs.copy
    val cut = Glyphs.cut
    val paste = Glyphs.paste
    val selectAll = Glyphs.selectAll
    val deselect = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3.5f, 7f),
      v(3.5f, 3.5f, 2.5f),
      v(7f, 3.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(20.5f, 7f),
      v(20.5f, 3.5f, 2.5f),
      v(17f, 3.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(20.5f, 17f),
      v(20.5f, 20.5f, 2.5f),
      v(17f, 20.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(3.5f, 17f),
      v(3.5f, 20.5f, 2.5f),
      v(7f, 20.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(10.6f, 3.5f),
      v(13.4f, 3.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(20.5f, 10.6f),
      v(20.5f, 13.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(13.4f, 20.5f),
      v(10.6f, 20.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(3.5f, 13.4f),
      v(3.5f, 10.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8f, 8f),
      v(16f, 16f),
    ), role = GlyphRole.Line),
  ))
    val search = Glyphs.search
    val matchCase = Glyph(listOf(
    GlyphPolyline(listOf(
      v(2.4f, 18.5f),
      v(7.4f, 5.5f, 0.6f),
      v(12.4f, 18.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4.13f, 14f),
      v(10.67f, 14f),
    ), role = GlyphRole.Line),
    GlyphCircle(18.1f, 15.1f, 3.4f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(21.5f, 11.7f),
      v(21.5f, 18.5f),
    ), role = GlyphRole.Line),
  ))
    val regex = Glyph(listOf(
    GlyphCircle(5.5f, 17.5f, 0.9f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(15.5f, 4f),
      v(15.5f, 13f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(11.6f, 6.25f),
      v(19.4f, 10.75f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(11.6f, 10.75f),
      v(19.4f, 6.25f),
    ), role = GlyphRole.Line),
  ))
    val importFile = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5f, 3f, 2.5f),
      v(13.5f, 3f, 1f),
      v(19f, 8.5f, 1f),
      v(19f, 21f, 2.5f),
      v(5f, 21f, 2.5f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(13.5f, 3.2f),
      v(13.5f, 8.5f, 1.5f),
      v(18.8f, 8.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(12f, 17.6f),
      v(12f, 11.4f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(9f, 14.4f),
      v(12f, 11.4f, 0.4f),
      v(15f, 14.4f),
    ), role = GlyphRole.Detail),
  ))
    val cloudDownload = Glyph(listOf(
    GlyphPath(
      "M7 19.4A4.2 4.2 0 0 1 5.06 11.47A6 6 0 1 1 16.95 9.83A4.8 4.8 0 0 1 16.4 19.4Z",
    ),
    GlyphPolyline(listOf(
      v(12f, 8.4f),
      v(12f, 16f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(9f, 13f),
      v(12f, 16f, 0.4f),
      v(15f, 13f),
    ), role = GlyphRole.Detail),
  ))
    val cloudSync = Glyph(listOf(
    GlyphPath(
      "M7 19.4A4.2 4.2 0 0 1 5.06 11.47A6 6 0 1 1 16.95 9.83A4.8 4.8 0 0 1 16.4 19.4Z",
    ),
    GlyphArc(
      11f,
      13.2f,
      3f,
      PIf * 0.1944f,
      PIf * 1.5f,
      role = GlyphRole.Detail,
    ),
    GlyphPolyline(listOf(
      v(12.72f, 10.74f),
      v(13.46f, 11.26f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(13.01f, 8.7f),
      v(13.46f, 11.26f, 0.4f),
      v(10.9f, 11.71f),
    ), role = GlyphRole.Detail),
  ))
    val link = Glyph(listOf(
    GlyphPath(
      "M11.01 8.46L14.55 4.93A3.2 3.2 0 0 1 19.07 9.45L15.54 12.99",
      role = GlyphRole.Line,
    ),
    GlyphPath(
      "M12.99 15.54L9.45 19.07A3.2 3.2 0 0 1 4.93 14.55L8.46 11.01",
      role = GlyphRole.Line,
    ),
    GlyphPolyline(listOf(
      v(9.17f, 14.83f),
      v(14.83f, 9.17f),
    ), role = GlyphRole.Line),
  ))
    val send = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3.2f, 10.8f, 1f),
      v(20.6f, 3.4f, 1f),
      v(13.2f, 20.8f, 1f),
      v(10.6f, 13.4f, 0.6f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(10.6f, 13.4f),
      v(15.2f, 8.8f),
    ), role = GlyphRole.Detail),
  ))
    val rules = Glyph(listOf(
    GlyphBox(3f, 4f, 21f, 20f, 3f),
    GlyphCircle(7f, 8f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(10.8f, 8f),
      v(17.2f, 8f),
    ), role = GlyphRole.Detail),
    GlyphCircle(7f, 12f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(10.8f, 12f),
      v(17.2f, 12f),
    ), role = GlyphRole.Detail),
    GlyphCircle(7f, 16f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(10.8f, 16f),
      v(17.2f, 16f),
    ), role = GlyphRole.Detail),
  ), matchTextDirection = true)
    val rulePresets = Glyph(listOf(
    GlyphBox(3f, 9.5f, 21f, 21f, 3f),
    GlyphPolyline(listOf(
      v(5.5f, 6.2f),
      v(18.5f, 6.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8f, 3f),
      v(16f, 3f),
    ), role = GlyphRole.Line),
    GlyphCircle(7f, 13.4f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(10.8f, 13.4f),
      v(17.2f, 13.4f),
    ), role = GlyphRole.Detail),
    GlyphCircle(7f, 17.1f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(10.8f, 17.1f),
      v(17.2f, 17.1f),
    ), role = GlyphRole.Detail),
  ), matchTextDirection = true)
    val code = Glyph(listOf(
    GlyphPolyline(listOf(
      v(7.5f, 7.5f),
      v(3f, 12f, 0.5f),
      v(7.5f, 16.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(16.5f, 7.5f),
      v(21f, 12f, 0.5f),
      v(16.5f, 16.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(13.8f, 5f),
      v(10.2f, 19f),
    ), role = GlyphRole.Line),
  ))
    val settings = Glyph(listOf(
    GlyphPolyline(listOf(
      v(9.87f, 5.44f, 0.6f),
      v(10.09f, 3f, 0.9f),
      v(13.91f, 3f, 0.9f),
      v(14.13f, 5.44f, 0.6f),
      v(16.62f, 6.87f, 0.6f),
      v(18.84f, 5.84f, 0.9f),
      v(20.75f, 9.16f, 0.9f),
      v(18.75f, 10.57f, 0.6f),
      v(18.75f, 13.43f, 0.6f),
      v(20.75f, 14.84f, 0.9f),
      v(18.84f, 18.16f, 0.9f),
      v(16.62f, 17.13f, 0.6f),
      v(14.13f, 18.56f, 0.6f),
      v(13.91f, 21f, 0.9f),
      v(10.09f, 21f, 0.9f),
      v(9.87f, 18.56f, 0.6f),
      v(7.38f, 17.13f, 0.6f),
      v(5.16f, 18.16f, 0.9f),
      v(3.25f, 14.84f, 0.9f),
      v(5.25f, 13.43f, 0.6f),
      v(5.25f, 10.57f, 0.6f),
      v(3.25f, 9.16f, 0.9f),
      v(5.16f, 5.84f, 0.9f),
      v(7.38f, 6.87f, 0.6f),
    ), closed = true),
    GlyphCircle(12f, 12f, 3f, role = GlyphRole.Detail),
  ))
    val sliders = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3.2f, 5.5f),
      v(10.4f, 5.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.6f, 5.5f),
      v(20.8f, 5.5f),
    ), role = GlyphRole.Line),
    GlyphCircle(14.5f, 5.5f, 2.5f),
    GlyphPolyline(listOf(
      v(3.2f, 12f),
      v(4.4f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12.6f, 12f),
      v(20.8f, 12f),
    ), role = GlyphRole.Line),
    GlyphCircle(8.5f, 12f, 2.5f),
    GlyphPolyline(listOf(
      v(3.2f, 18.5f),
      v(11.4f, 18.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(19.6f, 18.5f),
      v(20.8f, 18.5f),
    ), role = GlyphRole.Line),
    GlyphCircle(15.5f, 18.5f, 2.5f),
  ))
    val wrench = Glyph(listOf(
    GlyphPath(
      "M3.58 17.59L10.1 11.07A1.2 1.2 0 0 0 10.41 9.89" +
      "A5.4 5.4 0 0 1 16.36 3.05A0.9 0.9 0 0 1 16.87 4.58L14.04 7.41" +
      "A1.8 1.8 0 0 0 16.59 9.96L19.42 7.13A0.9 0.9 0 0 1 20.95 7.64" +
      "A5.4 5.4 0 0 1 14.11 13.59A1.2 1.2 0 0 0 12.93 13.9L6.41 20.42" +
      "A2 2 0 0 1 3.58 17.59Z",
    ),
  ))
    val toggle = Glyph(listOf(
    GlyphBox(2.9f, 6.5f, 21.1f, 17.5f, 5.5f),
    GlyphCircle(8.4f, 12f, 2.8f, role = GlyphRole.Detail, solid = true),
  ))
    val toggleOn = Glyph(listOf(
    GlyphBox(2.9f, 6.5f, 21.1f, 17.5f, 5.5f),
    GlyphCircle(15.6f, 12f, 2.8f, role = GlyphRole.Detail, solid = true),
  ))
    val pin = Glyphs.pin
    val eye = Glyphs.eye
    val eyeOff = Glyphs.eyeOff
    val lock = Glyph(listOf(
    GlyphBox(5f, 10.5f, 19f, 20.8f, 2.5f),
    GlyphPath("M8.5 10.5V7A3.5 3.5 0 0 1 15.5 7V10.5", role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 14.4f),
      v(12f, 17f),
    ), role = GlyphRole.Detail),
  ))
    val lockOpen = Glyph(listOf(
    GlyphBox(5f, 10.5f, 19f, 20.8f, 2.5f),
    GlyphPath("M8.5 10.5V7A3.5 3.5 0 0 1 15.5 7", role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 14.4f),
      v(12f, 17f),
    ), role = GlyphRole.Detail),
  ))
    val key = Glyph(listOf(
    GlyphCircle(9.27f, 7.99f, 5f),
    GlyphCircle(9.27f, 7.99f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(12.8f, 11.53f),
      v(19.73f, 18.46f, 0.8f),
      v(17.19f, 21.01f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.19f, 15.91f),
      v(15.07f, 18.04f),
    ), role = GlyphRole.Line),
  ))
    val password = Glyph(listOf(
    GlyphBox(2.9f, 6f, 21.1f, 18f, 3f),
    GlyphCircle(7.4f, 12f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(12f, 12f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(16.6f, 12f, 1.4f, role = GlyphRole.Detail, solid = true),
  ))
    val account = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.8f),
    GlyphCircle(12f, 9.4f, 2.8f, role = GlyphRole.Detail),
    GlyphArc(
      12f,
      22.6f,
      7f,
      PIf * -0.8087f,
      PIf * 0.6173f,
      role = GlyphRole.Detail,
    ),
  ))
    val sparkle = Glyph(listOf(
    GlyphPolyline(listOf(
      v(10f, 6.4f, 0.9f),
      v(11.48f, 12.32f, 3f),
      v(17.4f, 13.8f, 0.9f),
      v(11.48f, 15.28f, 3f),
      v(10f, 21.2f, 0.9f),
      v(8.52f, 15.28f, 3f),
      v(2.6f, 13.8f, 0.9f),
      v(8.52f, 12.32f, 3f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(17.8f, 2.9f, 0.6f),
      v(18.58f, 5.42f, 1.2f),
      v(21.1f, 6.2f, 0.6f),
      v(18.58f, 6.98f, 1.2f),
      v(17.8f, 9.5f, 0.6f),
      v(17.02f, 6.98f, 1.2f),
      v(14.5f, 6.2f, 0.6f),
      v(17.02f, 5.42f, 1.2f),
    ), closed = true),
  ))
    val bolt = Glyph(listOf(
    GlyphPolyline(listOf(
      v(8.4f, 2.8f, 2f),
      v(16.8f, 2.8f, 2f),
      v(13.8f, 9.4f, 1.2f),
      v(19.2f, 9.4f, 2.2f),
      v(9.4f, 21.2f, 4.2f),
      v(11f, 13.6f, 1.2f),
      v(5.2f, 13.6f, 2.2f),
    ), closed = true),
  ))
    val locate = Glyph(listOf(
    GlyphCircle(12f, 12f, 6.2f),
    GlyphCircle(12f, 12f, 1.8f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(12f, 2.9f),
      v(12f, 5.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 18.2f),
      v(12f, 21.1f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(2.9f, 12f),
      v(5.8f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.2f, 12f),
      v(21.1f, 12f),
    ), role = GlyphRole.Line),
  ))
    val star = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 3.2f, 1.2f),
      v(14.41f, 9.48f, 0.6f),
      v(21.13f, 9.83f, 1.2f),
      v(15.9f, 14.07f, 0.6f),
      v(17.64f, 20.57f, 1.2f),
      v(12f, 16.9f, 0.6f),
      v(6.36f, 20.57f, 1.2f),
      v(8.1f, 14.07f, 0.6f),
      v(2.87f, 9.83f, 1.2f),
      v(9.59f, 9.48f, 0.6f),
    ), closed = true),
  ))
    val puzzle = Glyph(listOf(
    GlyphPath(
      "M3 10A2.2 2.2 0 0 1 5.2 7.8H7.94A2.6 2.6 0 1 1 11.26 7.8H14" +
      "A2.2 2.2 0 0 1 16.2 10V12.74A2.6 2.6 0 1 1 16.2 16.06V18.8" +
      "A2.2 2.2 0 0 1 14 21H5.2A2.2 2.2 0 0 1 3 18.8V17.58" +
      "A0.8 0.8 0 0 1 4.08 16.83A2.6 2.6 0 1 0 4.08 11.97" +
      "A0.8 0.8 0 0 1 3 11.22Z",
    ),
  ))
    val customize = Glyph(listOf(
    GlyphBox(3.5f, 3.5f, 10.5f, 10.5f, 2f),
    GlyphBox(3.5f, 13.5f, 10.5f, 20.5f, 2f),
    GlyphBox(13.5f, 13.5f, 20.5f, 20.5f, 2f),
    GlyphPolyline(listOf(
      v(17f, 4f),
      v(17f, 10f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(14f, 7f),
      v(20f, 7f),
    ), role = GlyphRole.Line),
  ))
    val layers = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 3f, 1.5f),
      v(20.8f, 7.6f, 1.2f),
      v(12f, 12.2f, 1.5f),
      v(3.2f, 7.6f, 1.2f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(3.2f, 12f),
      v(12f, 16.6f, 1.5f),
      v(20.8f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(3.2f, 16.4f),
      v(12f, 21f, 1.5f),
      v(20.8f, 16.4f),
    ), role = GlyphRole.Line),
  ))
    val radar = Glyph(listOf(
    GlyphCircle(12f, 12f, 8.6f),
    GlyphCircle(12f, 12f, 4.4f, role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 12f),
      v(18.1f, 5.9f),
    ), role = GlyphRole.Line),
    GlyphCircle(15.2f, 15.6f, 1.1f, solid = true),
  ))
    val nodeGroup = Glyph(listOf(
    GlyphCircle(12f, 5.4f, 2.3f),
    GlyphCircle(4.8f, 18f, 2.3f),
    GlyphCircle(19.2f, 18f, 2.3f),
    GlyphLink(Offset(12f, 5.4f), Offset(4.8f, 18f), 2.3f),
    GlyphLink(Offset(12f, 5.4f), Offset(19.2f, 18f), 2.3f),
    GlyphLink(Offset(4.8f, 18f), Offset(19.2f, 18f), 2.3f),
  ))
    val sun = Glyph(listOf(
    GlyphCircle(12f, 12f, 4f),
    GlyphPolyline(listOf(
      v(12f, 2.9f),
      v(12f, 4.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 19.6f),
      v(12f, 21.1f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(2.9f, 12f),
      v(4.4f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(19.6f, 12f),
      v(21.1f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.57f, 5.57f),
      v(6.63f, 6.63f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.43f, 5.57f),
      v(17.37f, 6.63f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.57f, 18.43f),
      v(6.63f, 17.37f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.43f, 18.43f),
      v(17.37f, 17.37f),
    ), role = GlyphRole.Line),
  ))
    val pureBlack = Glyph(listOf(
    GlyphBox(3f, 3.5f, 21f, 16.5f, 2.5f),
    GlyphPath(
      "M7 6H17A1.5 1.5 0 0 1 18.5 7.5V12.5A1.5 1.5 0 0 1 17 14H7A1.5 1.5 0 0 1 5.5 12.5V7.5A1.5 1.5 0 0 1 7 6Z",
      role = GlyphRole.Detail,
      solid = true,
    ),
    GlyphPolyline(listOf(
      v(12f, 16.5f),
      v(12f, 20.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8f, 20.4f),
      v(16f, 20.4f),
    ), role = GlyphRole.Line),
  ))
    val palette = Glyph(listOf(
    GlyphPath(
      "M20.59 13.9A8.8 8.8 0 1 0 13.9 20.59A1.2 1.2 0 0 0 14.83 19.28A4 4 0 0 1 19.28 14.83A1.2 1.2 0 0 0 20.59 13.9Z",
    ),
    GlyphCircle(7.54f, 13.89f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(7.96f, 9.32f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(12f, 7.15f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(16.04f, 9.32f, 1.4f, role = GlyphRole.Detail, solid = true),
  ))
    val paintbrush = Glyph(listOf(
    GlyphPolyline(listOf(
      v(9.1f, 10.51f, 1.2f),
      v(13.49f, 14.9f, 1.2f),
      v(9.95f, 18.43f, 3.6f),
      v(4.08f, 20.2f, 1f),
      v(5.57f, 14.05f, 3.6f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(12.64f, 8.96f, 0.6f),
      v(15.04f, 11.36f, 0.6f),
      v(21.4f, 5f, 1.7f),
      v(19f, 2.6f, 1.7f),
    ), closed = true),
  ))
    val eyedropper = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4.79f, 19.21f, 0.9f),
      v(8.46f, 18.08f, 1.2f),
      v(14.4f, 12.14f, 0.5f),
      v(16.24f, 13.98f, 1f),
      v(18.79f, 11.43f, 1f),
      v(17.73f, 10.37f, 0.5f),
      v(21.4f, 6.7f, 2.9f),
      v(17.3f, 2.6f, 2.9f),
      v(13.63f, 6.27f, 0.5f),
      v(12.57f, 5.21f, 1f),
      v(10.02f, 7.76f, 1f),
      v(11.86f, 9.6f, 0.5f),
      v(5.92f, 15.54f, 1.2f),
    ), closed = true),
  ))
    val motion = Glyph(listOf(
    GlyphCircle(15.6f, 12f, 5.3f),
    GlyphPolyline(listOf(
      v(4.4f, 8f),
      v(7.6f, 8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(2.9f, 12f),
      v(6.5f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4.4f, 16f),
      v(7.6f, 16f),
    ), role = GlyphRole.Line),
  ))
    val blur = Glyph(listOf(
    GlyphCircle(9.4f, 9.4f, 1.6f, role = GlyphRole.Line, solid = true),
    GlyphCircle(14.6f, 9.4f, 1.6f, role = GlyphRole.Line, solid = true),
    GlyphCircle(9.4f, 14.6f, 1.6f, role = GlyphRole.Line, solid = true),
    GlyphCircle(14.6f, 14.6f, 1.6f, role = GlyphRole.Line, solid = true),
    GlyphCircle(9.4f, 4.2f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(14.6f, 4.2f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(4.2f, 9.4f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(19.8f, 9.4f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(4.2f, 14.6f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(19.8f, 14.6f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(9.4f, 19.8f, 1.1f, role = GlyphRole.Line, solid = true),
    GlyphCircle(14.6f, 19.8f, 1.1f, role = GlyphRole.Line, solid = true),
  ))
    val liquidGlass = Glyph(listOf(
    GlyphPath(
      "M12 3.4C14.6 6.2 18.4 10.2 18.4 14.4A6.4 6.4 0 0 1 5.6 14.4" +
      "C5.6 10.2 9.4 6.2 12 3.4Z",
    ),
    GlyphArc(
      12f,
      14.4f,
      3.4f,
      PIf * 0.6f,
      PIf * 0.36f,
      role = GlyphRole.Detail,
    ),
  ))
    val font = Glyph(listOf(
    GlyphPolyline(listOf(
      v(5.2f, 19.6f),
      v(12f, 4.4f, 0.6f),
      v(18.8f, 19.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(7.7f, 14f),
      v(16.3f, 14f),
    ), role = GlyphRole.Line),
  ))
    val textSize = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3.2f, 4.4f),
      v(14f, 4.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8.6f, 4.4f),
      v(8.6f, 19.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(14.8f, 10.8f),
      v(21f, 10.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.9f, 10.8f),
      v(17.9f, 19.6f),
    ), role = GlyphRole.Line),
  ))
    val language = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3.2f, 3.9f, 3f),
      v(20.8f, 3.9f, 3f),
      v(20.8f, 17.5f, 3f),
      v(10f, 17.5f, 0.8f),
      v(6.2f, 21f, 0.6f),
      v(6.2f, 17.5f, 0.6f),
      v(3.2f, 17.5f, 3f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(8.6f, 14.1f),
      v(12f, 7.3f, 0.4f),
      v(15.4f, 14.1f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(9.85f, 11.6f),
      v(14.15f, 11.6f),
    ), role = GlyphRole.Detail),
  ))
    val keyboard = Glyph(listOf(
    GlyphBox(3f, 4.6f, 21f, 19.4f, 2.8f),
    GlyphCircle(6.75f, 8.3f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(10.25f, 8.3f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(13.75f, 8.3f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(17.25f, 8.3f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(6.75f, 11.9f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(10.25f, 11.9f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(13.75f, 11.9f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphCircle(17.25f, 11.9f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(8.6f, 15.6f),
      v(15.4f, 15.6f),
    ), role = GlyphRole.Detail),
  ))
    val photos = Glyph(listOf(
    GlyphBox(3f, 6.4f, 17.6f, 21f, 2.6f),
    GlyphPolyline(listOf(
      v(6.4f, 3f),
      v(21f, 3f, 2.6f),
      v(21f, 17.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(3f, 17.2f),
      v(7.8f, 12.4f, 0.8f),
      v(12.2f, 16.8f, 0.8f),
      v(14f, 15f, 0.8f),
      v(17.6f, 18.6f),
    ), role = GlyphRole.Detail),
    GlyphCircle(13.4f, 10.6f, 1.4f, role = GlyphRole.Detail, solid = true),
  ))
    val camera = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3f, 7.5f, 2.6f),
      v(8.2f, 7.5f, 0.6f),
      v(9.6f, 5f, 0.8f),
      v(14.4f, 5f, 0.8f),
      v(15.8f, 7.5f, 0.6f),
      v(21f, 7.5f, 2.6f),
      v(21f, 19.5f, 2.6f),
      v(3f, 19.5f, 2.6f),
    ), closed = true),
    GlyphCircle(12f, 13.4f, 3.4f, role = GlyphRole.Detail),
  ))
    val qrCode = Glyph(listOf(
    GlyphBox(3f, 3f, 10.2f, 10.2f, 2.2f),
    GlyphBox(13.8f, 3f, 21f, 10.2f, 2.2f),
    GlyphBox(3f, 13.8f, 10.2f, 21f, 2.2f),
    GlyphPath(
      "M6.1 5.5H7.1A0.6 0.6 0 0 1 7.7 6.1V7.1A0.6 0.6 0 0 1 7.1 7.7H6.1A0.6 0.6 0 0 1 5.5 7.1V6.1A0.6 0.6 0 0 1 6.1 5.5Z",
      role = GlyphRole.Detail,
      solid = true,
    ),
    GlyphPath(
      "M16.9 5.5H17.9A0.6 0.6 0 0 1 18.5 6.1V7.1A0.6 0.6 0 0 1 17.9 7.7H16.9A0.6 0.6 0 0 1 16.3 7.1V6.1A0.6 0.6 0 0 1 16.9 5.5Z",
      role = GlyphRole.Detail,
      solid = true,
    ),
    GlyphPath(
      "M6.1 16.3H7.1A0.6 0.6 0 0 1 7.7 16.9V17.9A0.6 0.6 0 0 1 7.1 18.5H6.1A0.6 0.6 0 0 1 5.5 17.9V16.9A0.6 0.6 0 0 1 6.1 16.3Z",
      role = GlyphRole.Detail,
      solid = true,
    ),
    GlyphPath(
      "M14.5 13.8H15.5A0.7 0.7 0 0 1 16.2 14.5V15.5A0.7 0.7 0 0 1 15.5 16.2H14.5A0.7 0.7 0 0 1 13.8 15.5V14.5A0.7 0.7 0 0 1 14.5 13.8Z",
      role = GlyphRole.Line,
      solid = true,
    ),
    GlyphPath(
      "M19.3 13.8H20.3A0.7 0.7 0 0 1 21 14.5V15.5A0.7 0.7 0 0 1 20.3 16.2H19.3A0.7 0.7 0 0 1 18.6 15.5V14.5A0.7 0.7 0 0 1 19.3 13.8Z",
      role = GlyphRole.Line,
      solid = true,
    ),
    GlyphPath(
      "M19.3 18.6H20.3A0.7 0.7 0 0 1 21 19.3V20.3A0.7 0.7 0 0 1 20.3 21H19.3A0.7 0.7 0 0 1 18.6 20.3V19.3A0.7 0.7 0 0 1 19.3 18.6Z",
      role = GlyphRole.Line,
      solid = true,
    ),
  ))
    val torch = Glyph(listOf(
    GlyphPolyline(listOf(
      v(2.24f, 17.66f, 1.8f),
      v(6.34f, 21.76f, 1.8f),
      v(12.92f, 15.18f, 1.2f),
      v(15.61f, 14.76f, 0.8f),
      v(16.74f, 13.63f, 1.2f),
      v(10.37f, 7.26f, 1.2f),
      v(9.24f, 8.39f, 0.8f),
      v(8.82f, 11.08f, 1.2f),
    ), closed = true),
    GlyphCircle(8.68f, 15.32f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(13.27f, 5.64f),
      v(15.25f, 3.66f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(15.82f, 8.18f),
      v(17.8f, 6.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.36f, 10.73f),
      v(20.34f, 8.75f),
    ), role = GlyphRole.Line),
  ))
    val torchOff = Glyph(listOf(
    GlyphPolyline(listOf(
      v(2.24f, 17.66f, 1.8f),
      v(6.34f, 21.76f, 1.8f),
      v(12.92f, 15.18f, 1.2f),
      v(15.61f, 14.76f, 0.8f),
      v(16.74f, 13.63f, 1.2f),
      v(10.37f, 7.26f, 1.2f),
      v(9.24f, 8.39f, 0.8f),
      v(8.82f, 11.08f, 1.2f),
    ), closed = true),
    GlyphCircle(8.68f, 15.32f, 1.1f, role = GlyphRole.Detail, solid = true),
  ))
    val torchAuto = Glyph(listOf(
    GlyphPolyline(listOf(
      v(2.24f, 17.66f, 1.8f),
      v(6.34f, 21.76f, 1.8f),
      v(12.92f, 15.18f, 1.2f),
      v(15.61f, 14.76f, 0.8f),
      v(16.74f, 13.63f, 1.2f),
      v(10.37f, 7.26f, 1.2f),
      v(9.24f, 8.39f, 0.8f),
      v(8.82f, 11.08f, 1.2f),
    ), closed = true),
    GlyphCircle(8.68f, 15.32f, 1.1f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(16.3f, 8f),
      v(18.7f, 2.9f, 0.4f),
      v(21.1f, 8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.1f, 6.3f),
      v(20.3f, 6.3f),
    ), role = GlyphRole.Line),
  ))
    val vpn = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 2.9f, 1.5f),
      v(19.6f, 5.5f, 2f),
      v(19.6f, 12.5f, 5f),
      v(12f, 21.1f, 2.5f),
      v(4.4f, 12.5f, 5f),
      v(4.4f, 5.5f, 2f),
    ), closed = true),
    GlyphCircle(12f, 10.2f, 1.6f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(12f, 11f),
      v(12f, 14.6f),
    ), role = GlyphRole.Detail),
  ))
    val status = Glyph(listOf(
    GlyphBox(3f, 4.2f, 21f, 19.8f, 4.5f),
    GlyphPolyline(listOf(
      v(6.4f, 12.3f),
      v(8.8f, 12.3f, 0.5f),
      v(10.4f, 8.2f, 0.5f),
      v(13.4f, 16.4f, 0.5f),
      v(15f, 12.3f, 0.5f),
      v(17.6f, 12.3f),
    ), role = GlyphRole.Detail),
  ))
    val verified = Glyph(listOf(
    GlyphPolyline(listOf(
      v(12f, 2.9f, 1.5f),
      v(19.6f, 5.5f, 2f),
      v(19.6f, 12.5f, 5f),
      v(12f, 21.1f, 2.5f),
      v(4.4f, 12.5f, 5f),
      v(4.4f, 5.5f, 2f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(8.7f, 11.8f),
      v(11f, 14.1f),
      v(15.3f, 9.6f),
    ), role = GlyphRole.Detail),
  ))
    val certificate = Glyph(listOf(
    GlyphPath(
      "M11.95 17H5A2.5 2.5 0 0 1 2.5 14.5V6.5A2.5 2.5 0 0 1 5 4H19" +
      "A2.5 2.5 0 0 1 21.5 6.5V11.1A5.8 5.8 0 0 0 11.95 17Z",
    ),
    GlyphPolyline(listOf(
      v(6f, 8.5f),
      v(13f, 8.5f),
    ), role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(6f, 12f),
      v(9f, 12f),
    ), role = GlyphRole.Detail),
    GlyphCircle(17.5f, 15.3f, 2.7f),
    GlyphPolyline(listOf(
      v(16.2f, 17.6f),
      v(16.2f, 22f, 0.4f),
      v(17.5f, 21f),
      v(18.8f, 22f, 0.4f),
      v(18.8f, 17.6f),
    ), role = GlyphRole.Line),
  ))
    val swap = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3.5f, 8f),
      v(20.5f, 8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.5f, 5f),
      v(20.5f, 8f, 0.4f),
      v(17.5f, 11f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(20.5f, 16f),
      v(3.5f, 16f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(6.5f, 13f),
      v(3.5f, 16f, 0.4f),
      v(6.5f, 19f),
    ), role = GlyphRole.Line),
  ))
    val shuffle = Glyph(listOf(
    GlyphPolyline(listOf(
      v(3f, 7f),
      v(7f, 7f, 2f),
      v(15f, 17f, 2f),
      v(20.5f, 17f),
    ), role = GlyphRole.Line),
    GlyphPath("M3 17H5Q7 17 8.25 15.44L8.69 14.88", role = GlyphRole.Line),
    GlyphPath("M13.31 9.12L13.75 8.56Q15 7 17 7H20.5", role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.5f, 4f),
      v(20.5f, 7f, 0.4f),
      v(17.5f, 10f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(17.5f, 14f),
      v(20.5f, 17f, 0.4f),
      v(17.5f, 20f),
    ), role = GlyphRole.Line),
  ))
    val split = Glyph(listOf(
    GlyphPolyline(listOf(
      v(4.5f, 4f),
      v(12f, 11.5f, 2.5f),
      v(12f, 20.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(19.5f, 4f),
      v(12f, 11.5f, 2.5f),
      v(12f, 20.5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(4.5f, 9.5f),
      v(4.5f, 4f, 0.5f),
      v(10f, 4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(14f, 4f),
      v(19.5f, 4f, 0.5f),
      v(19.5f, 9.5f),
    ), role = GlyphRole.Line),
  ))
    val updateChannel = Glyph(listOf(
    GlyphCircle(7f, 5.6f, 2.2f),
    GlyphCircle(7f, 18.4f, 2.2f),
    GlyphCircle(17f, 7.4f, 2.2f),
    GlyphPolyline(listOf(
      v(7f, 7.8f),
      v(7f, 16.2f),
    ), role = GlyphRole.Line),
    GlyphPath("M17 9.6C17 13.4 7 12 7 16.2", role = GlyphRole.Line),
  ))
    val speed = Glyph(listOf(
    GlyphPath(
      "M6.759 19.057 Q5.259 19.057 4.396 17.83 A8.8 8.8 0 1 1 19.604 17.83 " +
      "Q18.741 19.057 17.241 19.057 Z",
    ),
    GlyphCircle(12f, 13.4f, 1.4f, role = GlyphRole.Detail, solid = true),
    GlyphPolyline(listOf(
      v(12f, 13.4f),
      v(15.47f, 9.26f),
    ), role = GlyphRole.Detail),
  ))
    val dataUsage = Glyph(listOf(
    GlyphPath(
      "M10 14 H15.8 Q17 14 16.897 15.194 " +
      "A7 7 0 1 1 8.806 7.103 Q10 7 10 8.2 Z",
    ),
    GlyphPath(
      "M13.6 9.4 V4.6 Q13.6 3.4 14.794 3.503 " +
      "A7 7 0 0 1 20.497 9.206 Q20.6 10.4 19.4 10.4 " +
      "H14.6 Q13.6 10.4 13.6 9.4 Z",
    ),
  ))
    val memory = Glyph(listOf(
    GlyphBox(3.5f, 7.2f, 20.5f, 16.8f, 2.5f),
    GlyphPolyline(listOf(
      v(8f, 7.2f),
      v(8f, 3.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 7.2f),
      v(12f, 3.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(16f, 7.2f),
      v(16f, 3.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8f, 16.8f),
      v(8f, 20.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 16.8f),
      v(12f, 20.2f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(16f, 16.8f),
      v(16f, 20.2f),
    ), role = GlyphRole.Line),
  ))
    val cpu = Glyph(listOf(
    GlyphBox(5.5f, 5.5f, 18.5f, 18.5f, 2.2f),
    GlyphBox(9.2f, 9.2f, 14.8f, 14.8f, 1.2f, role = GlyphRole.Detail),
    GlyphPolyline(listOf(
      v(8.4f, 5.5f),
      v(8.4f, 2.9f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 5.5f),
      v(12f, 2.9f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(15.6f, 5.5f),
      v(15.6f, 2.9f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(8.4f, 18.5f),
      v(8.4f, 21.1f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(12f, 18.5f),
      v(12f, 21.1f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(15.6f, 18.5f),
      v(15.6f, 21.1f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.5f, 8.4f),
      v(2.9f, 8.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.5f, 12f),
      v(2.9f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(5.5f, 15.6f),
      v(2.9f, 15.6f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.5f, 8.4f),
      v(21.1f, 8.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.5f, 12f),
      v(21.1f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(18.5f, 15.6f),
      v(21.1f, 15.6f),
    ), role = GlyphRole.Line),
  ))
    val devices = Glyph(listOf(
    GlyphPolyline(listOf(
      v(11.4f, 14.5f),
      v(4f, 14.5f, 2f),
      v(4f, 4f, 2f),
      v(18.8f, 4f, 2f),
      v(18.8f, 6.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(2.9f, 18.2f),
      v(11.4f, 18.2f),
    ), role = GlyphRole.Line),
    GlyphBox(15f, 10f, 20.8f, 20.5f, 2f),
  ))
    val broom = Glyph(listOf(
    GlyphPolyline(listOf(
      v(20.1f, 3.9f),
      v(13.6f, 10.4f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(15.44f, 12.24f, 1f),
      v(11.76f, 8.56f, 1f),
      v(9.78f, 10.54f),
      v(13.46f, 14.22f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(14.02f, 14.78f, 1f),
      v(9.22f, 9.98f, 1f),
      v(3.28f, 13.09f, 1.5f),
      v(10.91f, 20.72f, 1.5f),
    ), closed = true),
  ))
    val wifi = Glyph(listOf(
    GlyphPath("M3.32 9.56 A13.5 13.5 0 0 1 20.68 9.56", role = GlyphRole.Line),
    GlyphPath("M6.54 13.39 A8.5 8.5 0 0 1 17.46 13.39", role = GlyphRole.Line),
    GlyphCircle(12f, 18.6f, 1.7f, role = GlyphRole.Line, solid = true),
  ))
    val wifiOff = Glyph(listOf(
    GlyphPath("M3.32 9.56 A13.5 13.5 0 0 1 6.15 7.73", role = GlyphRole.Line),
    GlyphPath("M10.75 6.46 A13.5 13.5 0 0 1 20.68 9.56", role = GlyphRole.Line),
    GlyphPath("M6.54 13.39 A8.5 8.5 0 0 1 10.56 11.52", role = GlyphRole.Line),
    GlyphPath("M15.27 12.05 A8.5 8.5 0 0 1 17.46 13.39", role = GlyphRole.Line),
    GlyphCircle(12f, 18.6f, 1.7f, role = GlyphRole.Line, solid = true),
    GlyphPolyline(listOf(
      v(4.5f, 3f),
      v(20.5f, 19f),
    ), role = GlyphRole.Line),
  ))
    val gavel = Glyph(listOf(
    GlyphPolyline(listOf(
      v(14.93f, 7.15f, 1.5f),
      v(11.25f, 3.47f, 1.5f),
      v(3.47f, 11.25f, 1.5f),
      v(7.15f, 14.93f, 1.5f),
    ), closed = true),
    GlyphPolyline(listOf(
      v(11.04f, 11.04f),
      v(19.8f, 19.8f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(3.2f, 20.5f),
      v(11.5f, 20.5f),
    ), role = GlyphRole.Line),
  ))
    val appsList = Glyph(listOf(
    GlyphBox(3.5f, 3.3f, 6.9f, 6.7f, 1f),
    GlyphBox(3.5f, 10.3f, 6.9f, 13.7f, 1f),
    GlyphBox(3.5f, 17.3f, 6.9f, 20.7f, 1f),
    GlyphPolyline(listOf(
      v(10.5f, 5f),
      v(20.5f, 5f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(10.5f, 12f),
      v(20.5f, 12f),
    ), role = GlyphRole.Line),
    GlyphPolyline(listOf(
      v(10.5f, 19f),
      v(20.5f, 19f),
    ), role = GlyphRole.Line),
  ))
    val iconTile = Glyph(listOf(
    GlyphBox(3f, 3f, 21f, 21f, 5f),
    GlyphPolyline(listOf(
      v(5.6f, 16.8f),
      v(9.6f, 12.8f, 0.8f),
      v(12.8f, 16f, 0.8f),
      v(14.6f, 14.2f, 0.8f),
      v(18.4f, 18f),
    ), role = GlyphRole.Detail),
    GlyphCircle(15.2f, 8.8f, 1.5f, role = GlyphRole.Detail, solid = true),
  ))
    val all: List<Pair<String, Glyph>> by lazy { listOf("dashboard" to dashboard, "proxies" to proxies, "profiles" to profiles, "requests" to requests, "exchanges" to exchanges, "clock" to clock, "connections" to connections, "dns" to dns, "resources" to resources, "logs" to logs, "tools" to tools, "target" to target, "arrowBack" to arrowBack, "chevronBack" to chevronBack, "chevronForward" to chevronForward, "chevronDown" to chevronDown, "chevronUp" to chevronUp, "picker" to picker, "caretDown" to caretDown, "arrowUp" to arrowUp, "arrowDown" to arrowDown, "openExternal" to openExternal, "undo" to undo, "redo" to redo, "sync" to sync, "refresh" to refresh, "reset" to reset, "autoCheckUpdate" to autoCheckUpdate, "export" to export, "upload" to upload, "add" to add, "remove" to remove, "addCircle" to addCircle, "removeCircle" to removeCircle, "close" to close, "clearField" to clearField, "check" to check, "checkDouble" to checkDouble, "checkCircle" to checkCircle, "block" to block, "info" to info, "warning" to warning, "error" to error, "more" to more, "moreCircle" to moreCircle, "dragHandle" to dragHandle, "sort" to sort, "filter" to filter, "textShort" to textShort, "wrap" to wrap, "listAdd" to listAdd, "edit" to edit, "compose" to compose, "delete" to delete, "clearAll" to clearAll, "copy" to copy, "cut" to cut, "paste" to paste, "selectAll" to selectAll, "deselect" to deselect, "search" to search, "matchCase" to matchCase, "regex" to regex, "importFile" to importFile, "cloudDownload" to cloudDownload, "cloudSync" to cloudSync, "link" to link, "send" to send, "rules" to rules, "rulePresets" to rulePresets, "code" to code, "settings" to settings, "sliders" to sliders, "wrench" to wrench, "toggle" to toggle, "toggleOn" to toggleOn, "pin" to pin, "eye" to eye, "eyeOff" to eyeOff, "lock" to lock, "lockOpen" to lockOpen, "key" to key, "password" to password, "account" to account, "sparkle" to sparkle, "bolt" to bolt, "locate" to locate, "star" to star, "puzzle" to puzzle, "customize" to customize, "layers" to layers, "radar" to radar, "nodeGroup" to nodeGroup, "sun" to sun, "pureBlack" to pureBlack, "palette" to palette, "paintbrush" to paintbrush, "eyedropper" to eyedropper, "motion" to motion, "blur" to blur, "liquidGlass" to liquidGlass, "font" to font, "textSize" to textSize, "language" to language, "keyboard" to keyboard, "photos" to photos, "camera" to camera, "qrCode" to qrCode, "torch" to torch, "torchOff" to torchOff, "torchAuto" to torchAuto, "vpn" to vpn, "status" to status, "verified" to verified, "certificate" to certificate, "swap" to swap, "shuffle" to shuffle, "split" to split, "updateChannel" to updateChannel, "speed" to speed, "dataUsage" to dataUsage, "memory" to memory, "cpu" to cpu, "devices" to devices, "broom" to broom, "wifi" to wifi, "wifiOff" to wifiOff, "gavel" to gavel, "appsList" to appsList, "iconTile" to iconTile) }
}

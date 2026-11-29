package com.prismui

import androidx.compose.ui.graphics.Color
import androidx.compose.ui.graphics.toArgb
import org.junit.Test
import java.io.File

class SchemeDumpTest {
    private fun h(c: Color) = "%08x".format(c.toArgb())

    @Test
    fun dump() {
        val seeds = listOf(0xFF007AFF, 0xFF6750A4, 0xFF34C759, 0xFFFF9500, 0xFFFF2D55, 0xFF8E8E93, 0xFFA2845E, 0xFF30B0C7)
        val b = StringBuilder()
        for (s in seeds) for (st in ColorStyle.entries) for (br in Brightness.entries) {
            val c = ColorScheme.fromSeed(Color(s), br, st)
            b.appendLine(listOf(s.toString(16), st.name.lowercase(), br.name.lowercase(), h(c.primary), h(c.onPrimary), h(c.primaryContainer), h(c.onPrimaryContainer),
                h(c.secondary), h(c.secondaryContainer), h(c.tertiary), h(c.tertiaryContainer), h(c.error), h(c.surface), h(c.onSurface),
                h(c.surfaceBright), h(c.surfaceDim), h(c.surfaceContainerLowest), h(c.surfaceContainerLow), h(c.surfaceContainer),
                h(c.surfaceContainerHigh), h(c.surfaceContainerHighest), h(c.onSurfaceVariant), h(c.outline), h(c.outlineVariant),
                h(c.inverseSurface), h(c.inversePrimary), h(c.primaryFixed), h(c.onTertiaryFixedVariant), h(c.success), h(c.warningContainer),
                h(c.elevated.surfaceContainerHighest)).joinToString(" "))
        }
        File("/tmp/claude-1000/-home-puffercat-prismui-compose/ce3b57cb-9ca6-4e49-8140-aafdfc98bb32/scratchpad/kotlin_schemes.txt").writeText(b.toString())
    }
}

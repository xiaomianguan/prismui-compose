package com.prismui.showcase

import android.net.Uri
import android.os.Bundle
import androidx.activity.ComponentActivity
import androidx.activity.compose.setContent
import androidx.activity.enableEdgeToEdge
import androidx.compose.ui.graphics.Color
import com.prismui.Brightness
import com.prismui.ColorStyle

/** Showcase settings, shared with the Flutter showcase. */
object ShowcaseSettings {
    var seed = Color(0xFF007AFF)
    var style = ColorStyle.Vivid
    var brightness = Brightness.Light
    /** EmptyIllustration's entrance, shape and layout, to match a Flutter capture. */
    var picks: Triple<Int, Int, Int>? = null
    var glass: com.prismui.LiquidGlassQuality? = null
    var remote = false
}

class MainActivity : ComponentActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        enableEdgeToEdge()
        super.onCreate(savedInstanceState)
        // The same launch route the Flutter showcase reads: a path and a query.
        val route = Uri.parse(intent.getStringExtra("route") ?: "/")
        if (route.getQueryParameter("dark") == "1") ShowcaseSettings.brightness = Brightness.Dark
        route.getQueryParameter("style")?.let { s ->
            ShowcaseSettings.style = ColorStyle.entries.first { it.name.equals(s, ignoreCase = true) }
        }
        route.getQueryParameter("seed")?.let { ShowcaseSettings.seed = Color(it.toLong(16).toInt() or 0xFF000000.toInt()) }
        route.getQueryParameter("picks")?.split(",")?.map { it.toInt() }?.let { ShowcaseSettings.picks = Triple(it[0], it[1], it[2]) }
        route.getQueryParameter("glass")?.let { g -> ShowcaseSettings.glass = com.prismui.LiquidGlassQuality.entries.first { it.name.equals(g, ignoreCase = true) } }
        if (route.getQueryParameter("remote") == "1") ShowcaseSettings.remote = true
        if (route.getQueryParameter("dumptext") == "1") com.prismui.PrismDebug.dumpText = true
        val page = route.path ?: "/"
        setContent { ShowcaseApp(page) }
    }
}

package com.prismui.prism_showcase

import io.flutter.embedding.android.FlutterActivity
import io.flutter.embedding.engine.FlutterEngine
import io.flutter.plugin.common.MethodChannel

class MainActivity : FlutterActivity() {
    // The page a launch names reaches Dart through a channel; the navigator
    // itself always starts at "/".
    override fun configureFlutterEngine(flutterEngine: FlutterEngine) {
        super.configureFlutterEngine(flutterEngine)
        MethodChannel(flutterEngine.dartExecutor.binaryMessenger, "showcase").setMethodCallHandler { call, result ->
            if (call.method == "route") result.success(intent.getStringExtra("route") ?: "/") else result.notImplemented()
        }
    }
}

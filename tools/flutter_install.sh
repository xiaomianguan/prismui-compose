#!/usr/bin/env bash
# Builds and installs the Flutter showcase (release, arm64).
set -e
cd "$(dirname "$0")/../flutter_showcase"
export PATH=$HOME/flutter/bin:$PATH JAVA_HOME=${JAVA_HOME:-/opt/android-studio/jbr} ANDROID_HOME=${ANDROID_HOME:-$HOME/Android/Sdk}
flutter build apk --release --target-platform android-arm64 2>&1 | grep -E "error|Error|✓" | head -20
adb install -r build/app/outputs/flutter-apk/app-release.apk >/dev/null

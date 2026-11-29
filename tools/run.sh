#!/usr/bin/env bash
# Rebuilds and installs the Compose showcase, then compares the given routes.
set -e
cd "$(dirname "$0")/.."
export JAVA_HOME=${JAVA_HOME:-/opt/android-studio/jbr}
./gradlew :showcase:assembleDebug -q 2>&1 | grep -E "^e:|FAILED" && exit 1
adb install -r showcase/build/outputs/apk/debug/showcase-debug.apk >/dev/null
for r in "$@"; do tools/compare.sh "$r"; done

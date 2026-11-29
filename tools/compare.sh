#!/usr/bin/env bash
# Opens the same showcase route in the Flutter and the Compose app, screenshots
# both and writes a side-by-side + diff image with the share of differing pixels.
# Usage: tools/compare.sh <route> [out-dir] [settle-seconds]
set -euo pipefail
route="$1"
out="${2:-${SHOTS_DIR:-/tmp/prism-shots}}"
settle="${3:-2.5}"
mkdir -p "$out"
name=$(echo "$route" | tr '/?=&' '____' | sed 's/^_//')
shot() {
  local pkg="$1" activity="$2" file="$3"
  adb shell am force-stop "$pkg"
  adb shell am start -W -n "$pkg/$activity" --es route "'$route'" >/dev/null
  sleep "$settle"
  if ! adb shell dumpsys activity activities | grep -m1 "topResumedActivity" | grep -q "$pkg"; then
    echo "ERROR: $pkg is not in front (crashed?)" >&2
    adb logcat -d -b crash | grep -A6 "FATAL EXCEPTION" | tail -8 >&2
    exit 1
  fi
  adb exec-out screencap -p > "$file"
}
shot com.prismui.prism_showcase .MainActivity "$out/${name}_flutter.png"
shot com.prismui.showcase.compose com.prismui.showcase.MainActivity "$out/${name}_compose.png"
PY="${PY:-python3}"
"$PY" "$(dirname "$0")/diff.py" "$out/${name}_flutter.png" "$out/${name}_compose.png" "$out/${name}_diff.png"

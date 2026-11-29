#!/usr/bin/env bash
# Like compare.sh, but runs adb input commands after launch before the
# screenshot. Usage: tools/compare_after.sh <route> <name> "<input cmd>;<input cmd>" [wait]
set -euo pipefail
route="$1"; name="$2"; cmds="$3"; wait="${4:-1.5}"
out="${SHOTS_DIR:-/tmp/prism-shots}"; mkdir -p "$out"
shot() {
  local pkg="$1" activity="$2" file="$3"
  adb shell am force-stop "$pkg"
  adb shell am start -W -n "$pkg/$activity" --es route "'$route'" >/dev/null
  sleep 2
  IFS=';' read -ra parts <<< "$cmds"
  for c in "${parts[@]}"; do
    if [[ "$c" == sleep* ]]; then eval "$c"; else adb shell "input $c"; fi
  done
  sleep "$wait"
  if ! adb shell dumpsys activity activities | grep -m1 "topResumedActivity" | grep -q "$pkg"; then
    echo "ERROR: $pkg is not in front (crashed?)" >&2
    adb logcat -d -b crash | grep -A6 "FATAL EXCEPTION" | tail -8 >&2
    exit 1
  fi
  adb exec-out screencap -p > "$file"
}
shot com.prismui.prism_showcase .MainActivity "$out/${name}_flutter.png"
shot com.prismui.showcase.compose com.prismui.showcase.MainActivity "$out/${name}_compose.png"
"${PY:-python3}" "$(dirname "$0")/diff.py" "$out/${name}_flutter.png" "$out/${name}_compose.png" "$out/${name}_diff.png"

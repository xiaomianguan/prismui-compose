#!/usr/bin/env bash
# Lays out a showcase route in both libraries and lists each text's offset in
# device pixels (Compose − Flutter): box x/y/w/h and baseline.
# Flutter numbers come from a widget test with the device's Roboto; Compose
# numbers from the running showcase with ?dumptext=1.
# Usage: tools/textdiff.sh <route>
set -euo pipefail
cd "$(dirname "$0")/.."
route="$1"
tmp=$(mktemp -d)
(cd flutter_showcase && PATH=$HOME/flutter/bin:$PATH flutter test test/layout_dump_test.dart --dart-define=ROUTE="$route" 2>&1 | grep '^TEXT' > "$tmp/f.txt" || true)
sep='?'; [[ "$route" == *\?* ]] && sep='&'
adb logcat -c
adb shell am force-stop com.prismui.showcase.compose
adb shell am start -W -n com.prismui.showcase.compose/com.prismui.showcase.MainActivity --es route "'${route}${sep}dumptext=1'" >/dev/null
sleep 4
adb logcat -d -s PRISMTXT | sed -n 's/.*PRISMTXT: //p' > "$tmp/c.txt"
"${PY:-python3}" - "$tmp/f.txt" "$tmp/c.txt" <<'PYEOF'
import re, sys
rx = re.compile(r'TEXT x=(-?[\d.]+) y=(-?[\d.]+) w=(-?[\d.]+) h=(-?[\d.]+) baseline=(-?[\d.]+) "(.*)"')
def load(p, last):
    out = {}
    order = []
    for line in open(p):
        m = rx.search(line)
        if not m: continue
        v = list(map(float, m.groups()[:5])); t = m.group(6)
        out.setdefault(t, [])
        if last: out[t] = [v]  # keep the final placement
        else: out[t].append(v)
        if t not in order: order.append(t)
    return out, order
f, order = load(sys.argv[1], False)
c, _ = load(sys.argv[2], True)
for t in order:
    fv = f[t][0]
    if t not in c:
        print(f'{t[:34]:34s} missing in Compose'); continue
    cv = c[t][0]
    d = [b - a for a, b in zip(fv, cv)]
    flag = '  <<' if max(abs(x) for x in d) > 0.05 else ''
    print(f'{t[:34]:34s} dx={d[0]:+7.3f} dy={d[1]:+7.3f} dw={d[2]:+7.3f} dh={d[3]:+7.3f} dbase={d[4]:+7.3f}{flag}')
PYEOF
rm -rf "$tmp"

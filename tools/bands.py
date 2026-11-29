"""Prints the vertical bands of content (rows unlike the background) in two
screenshots side by side, to see where layouts drift apart."""
import sys
from PIL import Image
import numpy as np

def bands(path, x0=0, x1=None):
    a = np.asarray(Image.open(path).convert("RGB")).astype(int)
    a = a[:, x0:x1]
    bg = a[a.shape[0] // 2, -5]
    rows = (np.abs(a - bg).max(axis=2) > 12).any(axis=1)
    out, start = [], None
    for y, r in enumerate(rows):
        if r and start is None:
            start = y
        if not r and start is not None:
            out.append((start, y - 1)); start = None
    return [b for b in out if b[0] > 80]

f, c = sys.argv[1], sys.argv[2]
x0 = int(sys.argv[3]) if len(sys.argv) > 3 else 0
x1 = int(sys.argv[4]) if len(sys.argv) > 4 else None
bf, bc = bands(f, x0, x1), bands(c, x0, x1)
for i in range(max(len(bf), len(bc))):
    a = bf[i] if i < len(bf) else None
    b = bc[i] if i < len(bc) else None
    d = (b[0] - a[0], (b[1]-b[0]) - (a[1]-a[0])) if a and b else None
    print(f"{str(a):>14} {str(b):>14}  shift/height-delta {d}")

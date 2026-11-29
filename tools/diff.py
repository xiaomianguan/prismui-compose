"""Writes flutter | compose | diff side by side and prints mismatch stats.

The status bar (top 3%) is ignored; a pixel differs when any channel differs
by more than the tolerance.
"""
import sys
from PIL import Image
import numpy as np

a_path, b_path, out_path = sys.argv[1:4]
tol = int(sys.argv[4]) if len(sys.argv) > 4 else 8
a = np.asarray(Image.open(a_path).convert("RGB")).astype(int)
b = np.asarray(Image.open(b_path).convert("RGB")).astype(int)
h = min(a.shape[0], b.shape[0])
w = min(a.shape[1], b.shape[1])
a, b = a[:h, :w], b[:h, :w]
top = int(h * 0.03)
d = np.abs(a - b).max(axis=2)
d[:top] = 0
mask = d > tol
share = mask.mean() * 100
diff = np.zeros_like(a)
diff[..., 0] = np.where(mask, 255, (a.mean(axis=2) * 0.25).astype(int))
diff[..., 1] = np.where(mask, 0, (a.mean(axis=2) * 0.25).astype(int))
diff[..., 2] = np.where(mask, 0, (a.mean(axis=2) * 0.25).astype(int))
img = np.concatenate([a, b, diff], axis=1).astype(np.uint8)
Image.fromarray(img).save(out_path)
ys, xs = np.nonzero(mask)
box = f"bbox x{xs.min()}-{xs.max()} y{ys.min()}-{ys.max()}" if len(xs) else "no diff"
print(f"{out_path}: {share:.3f}% pixels differ (tol {tol}); {box}")

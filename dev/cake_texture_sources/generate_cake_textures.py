#!/usr/bin/env python3
"""从灰度奶油源图生成静态着色蛋糕贴图。

用法:
  python3 generate_cake_textures.py <variant_id> <RRGGBB>

奶油像素由 *_cream_mask.png 标出。非奶油像素保持原版蛋糕颜色。
输出写到 src/main/resources/assets/tiths/textures/{blocks,items}/ 以及 items/、blocks/ 副本。
"""
import sys
from pathlib import Path
from PIL import Image

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[1]
RES = ROOT / "src/main/resources/assets/tiths"

SOURCES = [
    ("cake_top", "textures/blocks/cake_{vid}_top.png", "blocks/cake_{vid}_top.png"),
    ("cake_side", "textures/blocks/cake_{vid}_side.png", "blocks/cake_{vid}_side.png"),
    ("cake_inner", "textures/blocks/cake_{vid}_inner.png", "blocks/cake_{vid}_inner.png"),
    ("cake_bottom", "textures/blocks/cake_{vid}_bottom.png", "blocks/cake_{vid}_bottom.png"),
    ("cake_item", "textures/items/cake_{vid}.png", "items/cake_{vid}.png"),
    ("cake_slice", "textures/items/cake_slice_{vid}.png", "items/cake_slice_{vid}.png"),
]

def main():
    if len(sys.argv) != 3:
        raise SystemExit("usage: generate_cake_textures.py <variant_id> <RRGGBB>")
    vid = sys.argv[1]
    hexcol = sys.argv[2].lstrip("#")
    color = tuple(int(hexcol[i:i+2], 16) for i in (0, 2, 4))
    ref = 223.0
    for name, tex, legacy in SOURCES:
        base = Image.open(HERE / f"{name}.png").convert("RGBA")
        mask = Image.open(HERE / f"{name}_cream_mask.png").convert("L")
        px, mp = base.load(), mask.load()
        w, h = base.size
        cr, cg, cb = color
        for y in range(h):
            for x in range(w):
                if mp[x, y] < 128:
                    continue
                r, g, b, a = px[x, y]
                lum = 0.299 * r + 0.587 * g + 0.114 * b
                scale = lum / ref
                px[x, y] = (
                    max(0, min(255, int(round(cr * scale)))),
                    max(0, min(255, int(round(cg * scale)))),
                    max(0, min(255, int(round(cb * scale)))),
                    a,
                )
        for rel in (tex, legacy):
            out = RES / rel.format(vid=vid)
            out.parent.mkdir(parents=True, exist_ok=True)
            base.save(out)
            print(out)

if __name__ == "__main__":
    main()

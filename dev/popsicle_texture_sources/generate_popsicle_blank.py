#!/usr/bin/env python3
"""从灰度源图生成静态的棒冰坯贴图。

用法（项目任意目录）:
  python3 dev/popsicle_texture_sources/generate_popsicle_blank.py
"""
from pathlib import Path
from PIL import Image, ImageDraw

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[1]
RES = ROOT / "src/main/resources/assets/tiths"

# 灰度值 -> 原始原版木棍颜色
WOOD = {
    31: (40, 30, 11),
    56: (73, 54, 21),
    80: (104, 78, 30),
    106: (137, 103, 39),
}


def colorize(name, palette=None):
    src = Image.open(HERE / name).convert("LA")
    out = Image.new("RGBA", src.size, (0, 0, 0, 0))
    for y in range(src.height):
        for x in range(src.width):
            lum, alpha = src.getpixel((x, y))
            if not alpha:
                continue
            if palette is not None:
                color = palette[lum]
            else:
                # 深色边缘到浅蓝色，再到近白色的高光。
                low, high = (91, 145, 165), (239, 250, 255)
                t = max(0.0, min(1.0, (lum - 100) / 155.0))
                color = tuple(round(a + (b - a) * t) for a, b in zip(low, high))
            out.putpixel((x, y), (*color, alpha))
    return out


def main():
    wood = colorize("popsicle_blank_stick.png", WOOD)
    ice = colorize("popsicle_blank_ice_gray.png")
    core = Image.alpha_composite(wood, ice)
    cast = Image.open(HERE / "cast_ingot.png").convert("RGBA")
    result = Image.alpha_composite(cast, core)
    for folder in ("textures/items", "items"):
        out = RES / folder / "popsicle_blank.png"
        out.parent.mkdir(parents=True, exist_ok=True)
        result.save(out)
        print(out.relative_to(ROOT))

    panels = [
        ("Cast", Image.open(HERE / "cast_ingot.png").convert("RGBA")),
        ("Stick+Ice", core),
        ("Popsicle Blank", result),
    ]
    scale, size = 16, 256
    preview = Image.new("RGB", (3 * size + 4 * 20, size + 76), (48, 50, 54))
    draw = ImageDraw.Draw(preview)
    for i, (label, im) in enumerate(panels):
        x0, y0 = 20 + i * (size + 20), 20
        for y in range(16):
            for x in range(16):
                shade = (116, 118, 122) if (x + y) % 2 == 0 else (96, 98, 102)
                draw.rectangle(
                    (x0 + x * scale, y0 + y * scale,
                     x0 + (x + 1) * scale - 1, y0 + (y + 1) * scale - 1),
                    fill=shade,
                )
        big = im.resize((size, size), Image.Resampling.NEAREST)
        preview.paste(big, (x0, y0), big)
        draw.text((x0, y0 + size + 14), label, fill=(240, 240, 240))
    out = ROOT / "tmp/270101 fluid food inspect/previews/popsicle_blank_preview.png"
    out.parent.mkdir(parents=True, exist_ok=True)
    preview.save(out)
    print(out.relative_to(ROOT))


if __name__ == "__main__":
    main()

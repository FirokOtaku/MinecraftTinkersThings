#!/usr/bin/env python3
"""生成浓稠液体 (thick_liquid / thick_liquid_flow) 的灰度动态贴图。

特点:
- 所有波形的空间频率都是整数, 因此每一帧左右、上下都能无缝拼接。
- 动画是完整循环: 每个波形的时间相位在整个循环内前进整数个周期, 首尾相接不会突变。
- 帧数比 indev-4 版本更多, 配合更大的 frametime 让流动更慢、更顺滑。

输出:
- 灰度源图 (竖向帧条) 保存在本目录。
- 同时写入 src/main/resources/assets/tiths/textures/blocks/fluids/ 与
  src/main/resources/assets/tiths/blocks/fluids/ (后者是项目里保留的同内容副本)。

用法: python3 generate_thick_liquid_textures.py
"""
import math
from pathlib import Path

from PIL import Image

HERE = Path(__file__).resolve().parent
ROOT = HERE.parents[1]
RES = ROOT / "src/main/resources/assets/tiths"
OUT_DIRS = [RES / "textures/blocks/fluids", RES / "blocks/fluids"]

TAU = 2.0 * math.pi

# (振幅, x 频率, y 频率, 时间周期数, 初始相位)
# 时间周期数为整数且不为 0, 保证循环闭合; 正负决定流动方向。
STILL_WAVES = [
    (1.00, 1, 1, 1, 0.0),
    (0.85, 1, -1, -1, 1.9),
    (0.60, 0, 2, 1, 3.1),
    (0.50, 2, 0, -1, 0.7),
    (0.35, 2, 1, 1, 4.2),
    (0.30, -1, 2, -1, 2.4),
]
STILL_FRAMES = 48
STILL_MEAN = 186.0
STILL_SPAN = 26.0  # 目标标准差附近的幅度系数

FLOW_WAVES = [
    (1.00, 1, 1, 1, 0.0),
    (0.80, 2, 1, 1, 2.2),
    (0.55, 1, 2, 1, 4.0),
    (0.45, 3, -1, 1, 1.1),
    (0.35, 2, 2, 2, 5.0),
    (0.25, 0, 3, 1, 0.3),
]
FLOW_FRAMES = 32
FLOW_MEAN = 162.0
FLOW_SPAN = 32.0


def sample(waves, size, frames):
    out = []
    for f in range(frames):
        t = f / frames
        frame = []
        for y in range(size):
            row = []
            for x in range(size):
                v = 0.0
                for amp, fx, fy, ft, ph in waves:
                    v += amp * math.sin(TAU * (fx * x / size + fy * y / size + ft * t) + ph)
                row.append(v)
            frame.append(row)
        out.append(frame)
    return out


def normalize(frames, mean, span):
    vals = [v for fr in frames for row in fr for v in row]
    m = sum(vals) / len(vals)
    sd = math.sqrt(sum((v - m) ** 2 for v in vals) / len(vals))
    k = span / sd
    res = []
    for fr in frames:
        res.append([[int(max(0, min(255, round(mean + (v - m) * k)))) for v in row] for row in fr])
    return res


def write_strip(frames, size, path):
    img = Image.new("L", (size, size * len(frames)))
    px = img.load()
    for i, fr in enumerate(frames):
        for y in range(size):
            for x in range(size):
                px[x, i * size + y] = fr[y][x]
    img.save(path)


def main():
    still = normalize(sample(STILL_WAVES, 16, STILL_FRAMES), STILL_MEAN, STILL_SPAN)
    flow = normalize(sample(FLOW_WAVES, 32, FLOW_FRAMES), FLOW_MEAN, FLOW_SPAN)
    write_strip(still, 16, HERE / "thick_liquid_gray.png")
    write_strip(flow, 32, HERE / "thick_liquid_flow_gray.png")
    for d in OUT_DIRS:
        d.mkdir(parents=True, exist_ok=True)
        write_strip(still, 16, d / "thick_liquid.png")
        write_strip(flow, 32, d / "thick_liquid_flow.png")
    print("still frames", STILL_FRAMES, "flow frames", FLOW_FRAMES)


if __name__ == "__main__":
    main()

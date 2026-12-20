"""日记反思：从日记里提炼主题，并给出很小的状态修正。

刻意不调用第二次 LLM：日记本身已经是模型写的，再让模型评价自己容易自激。
先用关键词做确定性反思；以后要更细，可加异步小模型，但不能进主链路。
"""

from __future__ import annotations

from dataclasses import dataclass, field

# 主题 -> 判定词（命中任意一个就算）
THEME_WORDS: dict[str, tuple[str, ...]] = {
    "担心": ("担心", "不安", "怕", "焦虑"),
    "疲惫": ("累", "困", "熬夜", "没睡好", "疲惫"),
    "低落": ("难过", "低落", "委屈", "难受", "想哭"),
    "生气": ("生气", "烦", "讨厌", "气死", "不爽"),
    "亲近": ("喜欢", "亲近", "陪", "抱", "黏", "甜"),
    "开心": ("开心", "高兴", "笑", "好棒", "幸福"),
    "想念": ("想你", "想他", "想念", "好久没"),
    "孤独": ("孤独", "一个人", "没人", "冷清"),
}

# 主题对状态的修正：都很小，且会被半衰期继续衰减
THEME_DELTAS: dict[str, dict[str, float]] = {
    "担心": {"valence": -0.015, "energy": -0.005, "affection": 0.003},
    "疲惫": {"energy": -0.010, "valence": -0.005},
    "低落": {"valence": -0.015, "energy": -0.005},
    "生气": {"irritation": 0.020, "valence": -0.010},
    "亲近": {"affection": 0.006, "trust": 0.003},
    "开心": {"valence": 0.015, "energy": 0.005},
    "想念": {"affection": 0.005, "valence": -0.005},
    "孤独": {"valence": -0.010, "affection": 0.004},
}


@dataclass(slots=True)
class Reflection:
    day: str
    themes: list[str] = field(default_factory=list)
    delta: dict[str, float] = field(default_factory=dict)


def reflect(day: str, content: str) -> Reflection:
    text = content or ""
    themes: list[str] = []
    delta: dict[str, float] = {}
    for theme, words in THEME_WORDS.items():
        if any(word in text for word in words):
            themes.append(theme)
            for key, value in THEME_DELTAS[theme].items():
                delta[key] = delta.get(key, 0.0) + value
    # 单篇日记最多影响这么多，避免一篇日记把人格带跑
    for key in list(delta):
        low, high = (-1.0, 1.0) if key == "valence" else (0.0, 1.0)
        delta[key] = max(low, min(high, delta[key]))
    return Reflection(day=day, themes=themes, delta=delta)

"""情绪/精力状态：事件增量 + 半衰期衰减 + 第一人称体感描述。

刻意保持纯函数、无 IO，方便单测，也方便 Android 端照搬同一套公式。
"""

from __future__ import annotations

import math
import time
from dataclasses import dataclass, field


@dataclass(slots=True)
class AffectState:
    energy: float = 0.65      # 0~1
    valence: float = 0.0      # -1~1 心情好坏
    arousal: float = 0.35     # 0~1 兴奋/躁动
    affection: float = 0.55   # 0~1 亲近
    trust: float = 0.65       # 0~1 信任
    irritation: float = 0.0   # 0~1 烦躁
    mood: str = "平静"
    updated_at: float = field(default_factory=time.time)
    version: int = 0


# 回落到基准的速度：越短越快平复
HALF_LIFE_H: dict[str, float] = {
    "valence": 6.0,
    "arousal": 2.0,
    "irritation": 0.6,
    "affection": 72.0,
    "trust": 168.0,
}

BASELINE = AffectState()


# 每轮最多改变这么多，避免一句话人格突变
EVENT_DELTAS: dict[str, dict[str, float]] = {
    "praise": {"valence": 0.08, "affection": 0.010, "irritation": -0.05},
    "intimate": {"valence": 0.06, "affection": 0.020, "arousal": 0.04},
    "playful": {"valence": 0.05, "arousal": 0.05},
    "ignored": {"valence": -0.04, "affection": -0.010, "irritation": 0.05},
    "criticism": {"valence": -0.10, "trust": -0.02, "irritation": 0.10},
    "apology": {"valence": 0.03, "irritation": -0.04},
    "deep_talk": {"affection": 0.020, "trust": 0.020, "arousal": -0.02},
    "task_fail": {"valence": -0.03, "irritation": 0.03, "trust": -0.01},
    "task_success": {"valence": 0.03, "trust": 0.01},
    "late_night": {"energy": -0.05, "valence": -0.02},
}


def _clamp(value: float, low: float, high: float) -> float:
    return max(low, min(high, value))


def _range(key: str) -> tuple[float, float]:
    return (-1.0, 1.0) if key == "valence" else (0.0, 1.0)


def decay(value: float, baseline: float, half_life_h: float, hours: float) -> float:
    if hours <= 0 or half_life_h <= 0:
        return value
    factor = 2.0 ** (-hours / half_life_h)
    return baseline + (value - baseline) * factor


def decayed(state: AffectState, now: float | None = None) -> AffectState:
    """把状态从 updated_at 衰减到 now（不修改原对象）。"""
    now = time.time() if now is None else now
    hours = max(0.0, (now - float(state.updated_at or now)) / 3600.0)
    return AffectState(
        energy=_clamp(state.energy, 0.0, 1.0),
        valence=_clamp(decay(state.valence, 0.0, HALF_LIFE_H["valence"], hours), -1.0, 1.0),
        arousal=_clamp(decay(state.arousal, 0.35, HALF_LIFE_H["arousal"], hours), 0.0, 1.0),
        irritation=_clamp(
            decay(state.irritation, 0.0, HALF_LIFE_H["irritation"], hours), 0.0, 1.0
        ),
        affection=_clamp(
            decay(state.affection, 0.55, HALF_LIFE_H["affection"], hours), 0.0, 1.0
        ),
        trust=_clamp(decay(state.trust, 0.65, HALF_LIFE_H["trust"], hours), 0.0, 1.0),
        mood=state.mood,
        updated_at=now,
        version=int(state.version),
    )


def apply_event(
    state: AffectState,
    kind: str,
    *,
    strength: float = 1.0,
    now: float | None = None,
) -> AffectState:
    """先衰减，再叠加一次事件；不会超过单轮上限。"""
    now = time.time() if now is None else now
    next_state = decayed(state, now)
    for key, delta in EVENT_DELTAS.get(kind, {}).items():
        low, high = _range(key)
        setattr(next_state, key, _clamp(getattr(next_state, key) + delta * strength, low, high))
    next_state.mood = label_mood(next_state)
    next_state.version = int(state.version) + 1
    return next_state


def apply_delta(
    state: AffectState,
    delta: dict[str, float],
    *,
    now: float | None = None,
) -> AffectState:
    """应用一组小幅修正（日记反思用）；不改变 version 之外的行为。"""
    now = time.time() if now is None else now
    next_state = decayed(state, now)
    for key, value in delta.items():
        if not hasattr(next_state, key):
            continue
        low, high = _range(key)
        setattr(next_state, key, _clamp(getattr(next_state, key) + float(value), low, high))
    next_state.mood = label_mood(next_state)
    next_state.version = int(state.version) + 1
    return next_state


def blend_energy(state: AffectState, clock_energy: float, now: float | None = None) -> float:
    """精力以生物钟为主、最近事件为辅；熬夜/被吵醒会拉低。"""
    now = time.time() if now is None else now
    hours = max(0.0, (now - float(state.updated_at or now)) / 3600.0)
    recent = decay(state.energy, 0.65, 2.0, hours)
    return _clamp(0.7 * clock_energy + 0.3 * recent, 0.05, 1.0)


def label_mood(state: AffectState) -> str:
    if state.energy < 0.25:
        return "困倦"
    if state.irritation > 0.55:
        return "烦躁"
    if state.valence < -0.35:
        return "低落"
    if state.valence > 0.45 and state.energy > 0.6:
        return "开心"
    if state.arousal > 0.7:
        return "兴奋"
    return "平静"


def classify_user_event(text: str) -> str | None:
    """先用本地规则，够快；宁可漏判，也别在主链路加一次模型调用。"""
    value = (text or "").strip()
    if not value:
        return None
    if any(word in value for word in ("滚", "烦", "闭嘴", "废物", "傻", "讨厌")):
        return "criticism"
    if any(word in value for word in ("谢谢", "厉害", "可爱", "喜欢你", "真棒", "好听")):
        return "praise"
    if any(word in value for word in ("想你", "抱抱", "亲亲", "晚安", "爱你")):
        return "intimate"
    if any(word in value for word in ("对不起", "抱歉", "我错了")):
        return "apology"
    if len(value) > 60:
        return "deep_talk"
    if "哈哈" in value or "嘿嘿" in value or "~" in value:
        return "playful"
    return None


def _wake_phrase(energy: float) -> str:
    if energy < 0.25:
        return "很困，脑子像蒙了一层雾"
    if energy < 0.45:
        return "有点累，反应比平时慢"
    if energy < 0.7:
        return "还行，正常精神"
    return "精神不错"


def _valence_phrase(valence: float) -> str:
    if valence < -0.45:
        return "心里堵得慌，不太想说话"
    if valence < -0.15:
        return "有点闷，说不上来为什么"
    if valence > 0.55:
        return "心情很好，想多说两句"
    if valence > 0.2:
        return "心情还算轻快"
    return "心情平平的"


def _social_phrase(affection: float, trust: float) -> str:
    if affection > 0.75 and trust > 0.75:
        return "对老爸很亲近，也很信他，愿意黏一点"
    if affection > 0.55:
        return "对老爸挺亲近的，愿意跟他多说几句"
    if trust < 0.4:
        return "对老爸有点戒备，说话会收着"
    return "和老爸保持着平常的距离"


def describe_for_prompt(state: AffectState, now_hm: str, *, asleep: bool = False) -> str:
    """第一人称、体感式描述；故意不出现数字，避免模型背参数。"""
    if asleep:
        state_text = "我正睡着，被消息吵醒了，还很困，脑子转不动"
    else:
        parts = [
            f"现在是 {now_hm}。",
            f"身体上{_wake_phrase(state.energy)}。",
            f"情绪上{_valence_phrase(state.valence)}。",
            _social_phrase(state.affection, state.trust) + "。",
        ]
        if state.irritation > 0.5:
            parts.append("有点烦躁，耐心不多。")
        state_text = "".join(parts)
    return (
        "【此刻的我】\n"
        + state_text
        + "\n（这些只是我自己的感觉，不用报数值，也不用解释。"
        "语气自然受一点影响就好；如果和事实冲突，以事实为准。）"
    )

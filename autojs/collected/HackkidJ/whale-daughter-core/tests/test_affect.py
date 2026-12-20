"""情绪状态：半衰期、事件、SQLite 迁移与相关日记注入。"""

from __future__ import annotations

import time

import pytest

from dsdaughter.behavior.affect import (
    AffectState,
    apply_event,
    classify_user_event,
    decay,
    decayed,
)
from dsdaughter.behavior.clock import BioClock
from dsdaughter.behavior.context import BehaviorContext
from dsdaughter.behavior.store import BehaviorStore
from dsdaughter.config import Settings


def settings(**overrides) -> Settings:
    base = {"timezone": "Asia/Shanghai", "memory_extract": False}
    base.update(overrides)
    return Settings(_env_file=None, **base)


def test_half_life_math():
    # 6 小时正好一个半衰期
    assert decay(1.0, 0.0, 6.0, 6.0) == pytest.approx(0.5)
    state = AffectState(valence=1.0, updated_at=time.time() - 6 * 3600)
    assert decayed(state).valence == pytest.approx(0.5, abs=0.02)


def test_event_clamps_and_version():
    state = AffectState()
    after = apply_event(state, "criticism", now=time.time())
    assert after.version == state.version + 1
    assert 0.0 <= after.irritation <= 1.0
    assert -1.0 <= after.valence <= 1.0
    assert after.trust <= state.trust


def test_classify_user_event():
    assert classify_user_event("谢谢你，真可爱") == "praise"
    assert classify_user_event("你好烦，滚") == "criticism"
    assert classify_user_event("想你，抱抱") == "intimate"
    assert classify_user_event("今天天气不错") is None


async def test_store_affect_migrates_and_persists(tmp_path):
    store = BehaviorStore(tmp_path / "behavior.db")
    await store.set_emotion("开心", 0.9, "旧数据")
    # 新库首次打开会从旧 emotion 迁移；这里再显式写一条覆盖
    state = await store.get_affect()
    assert 0.0 <= state.energy <= 1.0
    state.affection = 0.8
    assert await store.save_affect(state) is True
    loaded = await store.get_affect()
    assert loaded.affection == pytest.approx(0.8)
    # 版本冲突：旧对象再写会失败
    assert await store.save_affect(state) is False
    await store.log_affect_event("qq:u:1", "user", "praise", "{}", "test")


async def test_context_relevant_diary(tmp_path):
    store = BehaviorStore(tmp_path / "behavior.db")
    await store.add_diary("2026-11-20", "今天聊了咖啡和拿铁。")
    await store.add_diary("2026-11-21", "今天他加班到很晚。")
    context = BehaviorContext(store, BioClock(settings()), settings())
    block = await context.prompt_block("我想喝拿铁")
    assert "咖啡和拿铁" in block
    assert "不是刚刚发生的事实" in block
    assert "情绪" in block


async def test_diary_reflection_updates_affect(tmp_path):
    from datetime import date

    from dsdaughter.behavior.diary import DiaryWriter

    class FakeMemory:
        async def turns_between(self, session_id, start, end):
            from dsdaughter.types import Turn

            return [Turn("user", "今天好累", 1.0), Turn("assistant", "早点睡", 2.0)] * 3

    class FakeLLM:
        async def stream(self, messages, **kwargs):
            from dsdaughter.types import ChatResult, LLMEvent

            result = ChatResult()
            result.text = "今天他加班到很晚，我有点担心，也有点心疼。"
            yield LLMEvent("done", payload={"result": result})

    class FakeAgent:
        memory = FakeMemory()
        llm = FakeLLM()
        persona = type("P", (), {"name": "鲸鲸"})()

    store = BehaviorStore(tmp_path / "behavior.db")
    writer = DiaryWriter(FakeAgent(), store, settings())
    await writer.write_for(date(2026, 11, 27), "qq:u:1")
    reflections = await store.recent_reflections(3)
    assert ("2026-11-27", "担心") in reflections
    assert (await store.get_affect()).valence <= 0.0


async def test_context_injects_reflection_themes(tmp_path):
    store = BehaviorStore(tmp_path / "behavior.db")
    await store.add_diary("2026-11-27", "今天有点担心他。")
    await store.add_reflections("2026-11-27", ["担心"])
    context = BehaviorContext(store, BioClock(settings()), settings())
    block = await context.prompt_block("")
    assert "最近心里反复想的" in block
    assert "担心" in block

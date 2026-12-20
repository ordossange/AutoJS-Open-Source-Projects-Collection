"""拟人化行为调度：生物钟、情绪、晚安、想念、失眠、日记。

设计约束：独立 asyncio 任务；每个任务异常隔离，绝不影响主对话。
"""

from __future__ import annotations

import asyncio
import json
import random
from datetime import date, datetime, timedelta
from zoneinfo import ZoneInfo

import structlog

from .affect import (
    EVENT_DELTAS,
    AffectState,
    apply_event,
    blend_energy,
    classify_user_event,
    decayed,
    label_mood,
)
from .clock import BioClock
from .diary import DiaryWriter
from .store import BehaviorStore

log = structlog.get_logger(__name__)


class BehaviorScheduler:
    def __init__(
        self,
        *,
        agent,
        channel,
        settings,
        store: BehaviorStore,
        clock: BioClock,
        diary: DiaryWriter,
        rng: random.Random | None = None,
    ) -> None:
        self.agent = agent
        self.channel = channel
        self.settings = settings
        self.store = store
        self.clock = clock
        self.diary = diary
        self.tz = ZoneInfo(settings.timezone)
        self._rng = rng or random.Random()
        self.owner = int(getattr(channel.contacts, "owner", 0) or 0)
        self.session_id = f"qq:u:{self.owner}"
        self._diary_task: asyncio.Task[None] | None = None
        self._diary_attempted_day: str | None = None

    # ------------------------------------------------------------------ 用户活动
    async def on_user_message(self, session_id: str = "", text: str = "") -> None:
        now = datetime.now(self.tz)
        await self.store.set_state(last_user_at=now.timestamp())
        # 先按本地规则识别事件并更新状态；这一步不调用模型，毫秒级
        kind = classify_user_event(text)
        if kind:
            current = await self.store.get_affect()
            next_state = apply_event(current, kind, now=now.timestamp())
            saved = await self.store.save_affect(next_state)
            if not saved:  # 版本冲突：重读一次再写
                current = await self.store.get_affect()
                next_state = apply_event(current, kind, now=now.timestamp())
                await self.store.save_affect(next_state)
            await self.store.log_affect_event(
                session_id or self.session_id,
                "user",
                kind,
                json.dumps(EVENT_DELTAS.get(kind, {}), ensure_ascii=False),
                (text or "")[:120],
            )
            log.info("affect_event", kind=kind, mood=next_state.mood,
                     energy=round(next_state.energy, 2), affection=round(next_state.affection, 2))
        if self.clock.is_asleep(now):
            delay = self._rng.uniform(
                float(self.settings.wake_reply_delay_min),
                float(self.settings.wake_reply_delay_max),
            )
            log.info("asleep_reply_delay", seconds=round(delay, 1))
            await asyncio.sleep(delay)

    # ------------------------------------------------------------------ 主循环
    async def run(self) -> None:
        if not self.settings.behavior_enabled:
            return
        log.info(
            "行为调度启动",
            tick_seconds=self.settings.behavior_tick_seconds,
            sleep=f"{self.settings.sleep_start}-{self.settings.sleep_end}",
            goodnight=f"{self.settings.goodnight_window_start}-{self.settings.goodnight_window_end}",
        )
        while True:
            try:
                await self.tick()
            except asyncio.CancelledError:
                raise
            except Exception as exc:
                log.warning("behavior_tick_failed", error=str(exc))
            await asyncio.sleep(float(self.settings.behavior_tick_seconds))

    async def tick(self, now: datetime | None = None) -> None:
        now = now or datetime.now(self.tz)
        await self._safe(self._update_emotion, now)
        if self.clock.in_goodnight_window(now):
            await self._safe(self._goodnight, now)
        if self.clock.insomnia(now):
            await self._safe(self._insomnia, now)
        await self._safe(self._miss, now)
        await self._safe(self._diary, now)

    async def _safe(self, job, now: datetime) -> None:
        try:
            await job(now)
        except asyncio.CancelledError:
            raise
        except Exception as exc:
            log.warning("behavior_job_failed", job=getattr(job, "__name__", "?"), error=str(exc))

    # ------------------------------------------------------------------ 情绪
    async def _update_emotion(self, now: datetime) -> None:
        """每 tick 先按时间衰减，再让精力跟生物钟混合，最后派生出 mood。"""
        current = await self.store.get_affect()
        state = decayed(current, now.timestamp())
        state.energy = blend_energy(state, self.clock.energy(now), now.timestamp())
        jitter = float(getattr(self.settings, "behavior_jitter", 0.0) or 0.0)
        if jitter > 0:
            state.valence = max(-1.0, min(1.0, state.valence + self._rng.uniform(-jitter, jitter)))
            state.arousal = max(0.0, min(1.0, state.arousal + self._rng.uniform(-jitter, jitter)))
        state.mood = label_mood(state)
        state.updated_at = now.timestamp()
        saved = await self.store.save_affect(state)
        if not saved:
            current = await self.store.get_affect()
            state = decayed(current, now.timestamp())
            state.energy = blend_energy(state, self.clock.energy(now), now.timestamp())
            state.mood = label_mood(state)
            state.updated_at = now.timestamp()
            await self.store.save_affect(state)
        # 旧 UI/接口仍读 emotion 表，保持兼容
        old = await self.store.get_emotion()
        if abs(old.energy - state.energy) >= 0.08 or old.mood != state.mood:
            await self.store.set_emotion(state.mood, state.energy, "情绪衰减")

    # ------------------------------------------------------------------ 主动消息
    async def _cap_reached(self) -> bool:
        count = await self.store.count_proactive_today()
        return count >= int(self.settings.behavior_proactive_daily_limit)

    async def _send(self, kind: str, hint: str, now: datetime) -> bool:
        if await self._cap_reached():
            return False
        result = await self.agent.proactive_message(self.session_id, hint)
        text = str(getattr(result, "text", "") or "").strip()
        if not text:
            return False
        await self.channel.send_text_to(self.owner, text)
        await self.store.log_proactive(kind, text)
        log.info("behavior_proactive_sent", kind=kind, chars=len(text))
        return True

    async def _goodnight(self, now: datetime) -> None:
        key = self._night_key(now)
        if await self.store.get_value("last_goodnight_night") == key:
            return
        hint = (
            f"已经 {now.strftime('%H:%M')} 了，到该睡觉的时间了。你想跟他说一句晚安，"
            "可以顺便提醒他别熬太晚。不要编造刚做过的事。"
        )
        if await self._send("goodnight", hint, now):
            await self.store.set_state(last_goodnight_night=key)

    async def _insomnia(self, now: datetime) -> None:
        last_user = float(await self.store.get_value("last_user_at", "0") or 0)
        if not last_user or now.timestamp() - last_user > 90 * 60:
            return
        key = self._night_key(now)
        if await self.store.get_value("last_insomnia_night") == key:
            return
        hint = (
            f"现在都 {now.strftime('%H:%M')} 了，他还没睡——他失眠了。"
            "你有点担心，也有点困，想问他一句怎么还不睡。不要编造做过的事。"
        )
        if await self._send("insomnia", hint, now):
            await self.store.set_state(last_insomnia_night=key)

    async def _miss(self, now: datetime) -> None:
        last_user = float(await self.store.get_value("last_user_at", "0") or 0)
        if not self.clock.miss_due(last_user, now):
            return
        last_miss = await self.store.last_proactive_at("miss")
        if now.timestamp() - last_miss < float(self.settings.miss_cooldown_hours) * 3600:
            return
        mood = (await self.store.get_emotion()).mood
        if mood in {"低落", "委屈"}:
            hint = "你好几个小时没跟他说话了，有点委屈、有点想他。想主动发一句。不要编造做过的事。"
        else:
            hint = "你好几个小时没跟他说话了，有点想他。想主动关心一句。不要编造做过的事。"
        await self._send("miss", hint, now)

    # ------------------------------------------------------------------ 日记
    def _spawn_diary(self, now: datetime) -> None:
        """日记会调用 LLM，永远后台跑，不卡 tick。"""
        if self._diary_task is not None and not self._diary_task.done():
            return
        if now.strftime("%H:%M") < self.settings.diary_at:
            return
        today = datetime.now(self.tz).date()
        if self._diary_attempted_day == today.isoformat():
            return
        if self._diary_task is not None:  # 已完成，清掉引用
            self._diary_task = None
        self._diary_attempted_day = today.isoformat()
        self._diary_task = asyncio.create_task(self._diary_safe(now, today))

    async def _diary_safe(self, now: datetime, today: date) -> None:
        try:
            await asyncio.wait_for(self._diary(now, today), timeout=120)
        except asyncio.CancelledError:
            raise
        except Exception as exc:  # noqa: BLE001
            log.warning("diary_job_failed", error=str(exc))

    async def _diary(self, now: datetime, today: date | None = None) -> None:
        if now.strftime("%H:%M") < self.settings.diary_at:
            return
        today = today or datetime.now(self.tz).date()
        if await self.store.get_value("last_diary_day") == today.isoformat():
            return
        await self.diary.write_for(self.diary.yesterday(), self.session_id)

    def _night_key(self, now: datetime) -> str:
        return (now - timedelta(hours=12)).strftime("%Y-%m-%d")

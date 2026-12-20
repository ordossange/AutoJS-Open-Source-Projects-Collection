"""行为上下文：把当前状态 + 相关日记注入 Prompt（第一人称、体感式）。"""

from __future__ import annotations

from datetime import datetime
from zoneinfo import ZoneInfo

from .affect import decayed, describe_for_prompt


class BehaviorContext:
    def __init__(self, store, clock, settings) -> None:
        self.store = store
        self.clock = clock
        self.settings = settings
        self.tz = ZoneInfo(settings.timezone)

    async def prompt_block(self, user_text: str = "") -> str:
        now = datetime.now(self.tz)
        state = decayed(await self.store.get_affect(), now.timestamp())
        asleep = self.clock.is_asleep(now)
        state_block = describe_for_prompt(state, now.strftime("%H:%M"), asleep=asleep)

        diaries = await self.store.recent_diaries(30)
        picked = self._pick_diaries(diaries, user_text)
        parts = [state_block]
        if picked:
            lines = ["【我写过的日记】"]
            for diary in picked:
                text = " ".join(diary.content.split())[: self.settings.diary_inject_chars]
                lines.append(f"- {diary.day}：{text}")
            lines.append(
                "- 这些只是我自己的感觉和回忆，不是刚刚发生的事实；"
                "不要把日记内容说成刚做过的事，也不用逐条复述。"
            )
            parts.append("\n".join(lines))
        reflections = await self.store.recent_reflections(3)
        if reflections:
            themes = []
            for _, theme in reflections:
                if theme not in themes:
                    themes.append(theme)
            parts.append("【最近心里反复想的】" + "、".join(themes[:5]))
        return "\n".join(parts)

    def _pick_diaries(self, diaries, user_text: str):
        """相关日记 2 篇 + 最近 1 篇兜底；没有相关就取最近 3 篇。"""
        if not diaries:
            return []
        limit = max(1, int(self.settings.diary_inject_limit))
        latest = diaries[:limit]
        query = (user_text or "").strip()
        if not query:
            return latest

        query_chars = {ch for ch in query if "\u4e00" <= ch <= "\u9fff" or ch.isalnum()}
        scored = []
        for diary in diaries:
            chars = set(diary.content)
            if not query_chars:
                break
            score = len(query_chars & chars) / max(1, len(query_chars))
            if score > 0:
                scored.append((score, diary))
        scored.sort(key=lambda item: (item[0], item[1].day), reverse=True)
        picked = [diary for _, diary in scored[: max(0, limit - 1)]]
        for diary in latest:
            if diary not in picked:
                picked.append(diary)
            if len(picked) >= limit:
                break
        return picked

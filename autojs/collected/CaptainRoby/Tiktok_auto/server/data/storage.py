import json
import os
import time
import hashlib
from datetime import datetime, timedelta

from ..core.paths import runtime_data_path

class DataManager:
    def __init__(self):
        self.results_file = runtime_data_path("TARGET_CUSTOMERS_FILE", "target_customers.jsonl")
        self.lead_meta_file = runtime_data_path("LEAD_METADATA_FILE", "lead_metadata.json")
        self.crm_sync_config_file = runtime_data_path("CRM_SYNC_CONFIG_FILE", "crm_sync_config.json")
        for file_path in (self.results_file, self.lead_meta_file, self.crm_sync_config_file):
            parent_dir = os.path.dirname(file_path)
            if parent_dir:
                os.makedirs(parent_dir, exist_ok=True)
        
        # Ensure files exist
        if not os.path.exists(self.results_file):
            with open(self.results_file, "w", encoding="utf-8") as f: pass
        if not os.path.exists(self.lead_meta_file):
            with open(self.lead_meta_file, "w", encoding="utf-8") as f:
                json.dump({}, f, ensure_ascii=False)
        if not os.path.exists(self.crm_sync_config_file):
            with open(self.crm_sync_config_file, "w", encoding="utf-8") as f:
                json.dump(self._default_crm_sync_config(), f, ensure_ascii=False, indent=2)

        self.seen_target_ids = self._load_existing_target_ids()
        self.lead_meta = self._load_lead_meta()
        self.crm_sync_config = self._load_crm_sync_config()

    def _normalize_text(self, value) -> str:
        if value is None:
            return ""
        return str(value).strip().lower()

    def _build_target_id(self, user_data: dict) -> str:
        """Builds a stable id for deduplication across runs."""
        if not isinstance(user_data, dict):
            return f"target_{hashlib.sha1(str(user_data).encode('utf-8')).hexdigest()[:16]}"

        strong_key = self._normalize_text(user_data.get("douyin_id"))
        if strong_key:
            return f"target_douyin_{hashlib.sha1(strong_key.encode('utf-8')).hexdigest()[:16]}"

        # Fallback signature when no explicit account id is available.
        signature = {
            "nickname": self._normalize_text(user_data.get("nickname")),
            "contact_info": self._normalize_text(user_data.get("contact_info")),
            "bio": self._normalize_text(user_data.get("bio")),
            "screen_type": self._normalize_text(user_data.get("screen_type")),
        }
        canonical = json.dumps(signature, ensure_ascii=False, sort_keys=True)
        return f"target_sig_{hashlib.sha1(canonical.encode('utf-8')).hexdigest()[:16]}"

    def _entry_target_id(self, entry: dict) -> str:
        data = entry.get("data", {}) if isinstance(entry, dict) else {}
        existing = entry.get("id") if isinstance(entry, dict) else None
        if existing:
            return str(existing)
        return self._build_target_id(data)

    def _load_existing_target_ids(self) -> set[str]:
        ids = set()
        if not os.path.exists(self.results_file):
            return ids

        with open(self.results_file, "r", encoding="utf-8") as f:
            for line in f:
                if not line.strip():
                    continue
                try:
                    entry = json.loads(line)
                except json.JSONDecodeError:
                    continue
                ids.add(self._entry_target_id(entry))
        return ids

    def _load_lead_meta(self) -> dict[str, dict]:
        if not os.path.exists(self.lead_meta_file):
            return {}
        try:
            with open(self.lead_meta_file, "r", encoding="utf-8") as f:
                payload = json.load(f)
            if isinstance(payload, dict):
                return payload
        except (OSError, json.JSONDecodeError):
            pass
        return {}

    def _save_lead_meta(self):
        with open(self.lead_meta_file, "w", encoding="utf-8") as f:
            json.dump(self.lead_meta, f, ensure_ascii=False, indent=2)

    def _default_crm_sync_config(self) -> dict:
        return {
            "enabled": False,
            "target_name": "默认 Webhook",
            "webhook_url": "",
            "auth_token": "",
            "last_synced_at": None,
            "last_sync_status": None,
            "last_sync_message": None,
        }

    def _load_crm_sync_config(self) -> dict:
        if not os.path.exists(self.crm_sync_config_file):
            return self._default_crm_sync_config()
        try:
            with open(self.crm_sync_config_file, "r", encoding="utf-8") as f:
                payload = json.load(f)
            if isinstance(payload, dict):
                config = self._default_crm_sync_config()
                config.update(payload)
                return config
        except (OSError, json.JSONDecodeError):
            pass
        return self._default_crm_sync_config()

    def _save_crm_sync_config(self):
        with open(self.crm_sync_config_file, "w", encoding="utf-8") as f:
            json.dump(self.crm_sync_config, f, ensure_ascii=False, indent=2)

    def get_crm_sync_config(self) -> dict:
        config = dict(self._default_crm_sync_config())
        config.update(self.crm_sync_config)
        return config

    def update_crm_sync_config(
        self,
        *,
        enabled: bool,
        target_name: str | None = None,
        webhook_url: str | None = None,
        auth_token: str | None = None,
    ) -> dict:
        next_config = self.get_crm_sync_config()
        next_config["enabled"] = bool(enabled)
        next_config["target_name"] = str(target_name or "").strip() or "默认 Webhook"
        next_config["webhook_url"] = str(webhook_url or "").strip()
        next_config["auth_token"] = str(auth_token or "").strip()
        self.crm_sync_config = next_config
        self._save_crm_sync_config()
        return self.get_crm_sync_config()

    def record_crm_sync_result(self, *, status: str, message: str | None = None) -> dict:
        self.crm_sync_config["last_synced_at"] = time.strftime("%Y-%m-%d %H:%M:%S")
        self.crm_sync_config["last_sync_status"] = status
        self.crm_sync_config["last_sync_message"] = (str(message).strip() or None) if message is not None else None
        self._save_crm_sync_config()
        return self.get_crm_sync_config()

    def _default_meta(self, entry: dict) -> dict:
        data = entry.get("data", {}) if isinstance(entry, dict) else {}
        is_target = bool(data.get("is_target_customer"))
        return {
            "status": "qualified" if is_target else "new",
            "tags": [],
            "notes": "",
            "starred": is_target,
            "updated_at": None,
            "updated_by": None,
            "timeline": [],
            "advice": None,
            "follow_up_due_at": None,
            "follow_up_completed": False,
            "follow_up_completed_at": None,
        }

    def _parse_datetime(self, raw: str | None) -> datetime | None:
        if raw is None:
            return None
        value = str(raw).strip()
        if not value:
            return None
        for fmt in ("%Y-%m-%d %H:%M", "%Y-%m-%d %H:%M:%S", "%Y-%m-%d"):
            try:
                return datetime.strptime(value, fmt)
            except ValueError:
                continue
        return None

    def _normalize_follow_up_due_at(self, raw: str | None) -> str | None:
        value = str(raw).strip() if raw is not None else ""
        if not value:
            return None
        parsed = self._parse_datetime(value)
        if parsed is None:
            raise ValueError("跟进时间格式需为 YYYY-MM-DD HH:MM")
        return parsed.strftime("%Y-%m-%d %H:%M")

    def _compute_follow_up_state(self, *, due_at: str | None, completed: bool) -> str:
        if not due_at:
            return "none"
        if completed:
            return "done"
        parsed = self._parse_datetime(due_at)
        if parsed is None:
            return "pending"
        return "overdue" if parsed < datetime.now() else "pending"

    def _build_meta(self, entry: dict, target_id: str) -> dict:
        meta = dict(self._default_meta(entry))
        meta.update(self.lead_meta.get(target_id, {}))
        timeline = meta.get("timeline")
        if not isinstance(timeline, list):
            timeline = []
        meta["timeline"] = timeline
        advice = meta.get("advice")
        if not isinstance(advice, dict):
            advice = None
        meta["advice"] = advice
        meta["follow_up_due_at"] = meta.get("follow_up_due_at") or None
        meta["follow_up_completed"] = bool(meta.get("follow_up_completed"))
        meta["follow_up_completed_at"] = meta.get("follow_up_completed_at") or None
        meta["follow_up_state"] = self._compute_follow_up_state(
            due_at=meta["follow_up_due_at"],
            completed=meta["follow_up_completed"],
        )
        return meta

    def _append_timeline_event(
        self,
        meta: dict,
        *,
        event_type: str,
        summary: str,
        details: str | None,
        actor: str | None,
    ) -> None:
        timeline = meta.get("timeline")
        if not isinstance(timeline, list):
            timeline = []
        timeline.append(
            {
                "timestamp": time.strftime("%Y-%m-%d %H:%M:%S"),
                "actor": actor,
                "event_type": event_type,
                "summary": summary,
                "details": details,
            }
        )
        meta["timeline"] = timeline[-50:]

    def _normalized_tags(self, tags: list[str] | None) -> list[str]:
        if not tags:
            return []
        normalized = []
        seen = set()
        for raw in tags:
            tag = str(raw).strip()
            if not tag:
                continue
            key = tag.lower()
            if key in seen:
                continue
            seen.add(key)
            normalized.append(tag)
        return normalized

    def _score_lead(self, entry: dict, meta: dict) -> dict:
        data = entry.get("data", {}) if isinstance(entry, dict) else {}
        score = 15
        reasons: list[str] = []

        if data.get("is_target_customer"):
            score += 25
            reasons.append("模型已判断为目标线索")

        contact_info = str(data.get("contact_info") or "").strip()
        if contact_info:
            score += 28
            reasons.append("已提取明确联系方式")

        bio = str(data.get("bio") or "").strip()
        combined_text = f"{bio} {contact_info}".lower()
        keyword_hits = [
            keyword for keyword in ["合作", "商务", "微信", "vx", "v:", "收徒", "招生", "代理", "mcn", "直播"]
            if keyword in combined_text
        ]
        if keyword_hits:
            score += min(18, 6 * len(set(keyword_hits)))
            reasons.append("简介或联系方式里存在商务/合作信号")

        if meta.get("starred"):
            score += 8
            reasons.append("已被标记为重点线索")

        status = str(meta.get("status") or "").strip().lower()
        if status == "qualified":
            score += 10
            reasons.append("当前处于已确认状态")
        elif status == "contacted":
            score += 6
            reasons.append("已经进入联系阶段")
        elif status == "nurturing":
            score += 4
            reasons.append("正在培育中")
        elif status == "won":
            score -= 8
            reasons.append("已成交，优先级自然下降")
        elif status == "archived":
            score -= 18
            reasons.append("已归档，不建议优先跟进")

        tags = meta.get("tags") or []
        if tags:
            score += min(8, len(tags) * 2)
            reasons.append("已有标签沉淀，线索画像更完整")

        notes = str(meta.get("notes") or "").strip()
        if notes:
            score += 4
            reasons.append("已有跟进备注")

        score = max(0, min(100, score))
        if score >= 75:
            priority = "high"
            priority_label = "高优先级"
        elif score >= 50:
            priority = "medium"
            priority_label = "中优先级"
        else:
            priority = "low"
            priority_label = "低优先级"

        return {
            "score": score,
            "priority": priority,
            "priority_label": priority_label,
            "reasons": reasons[:4],
        }

    def get_target_entry(self, target_id: str) -> dict | None:
        for entry in self.get_all_targets():
            if entry.get("id") == target_id:
                return entry
        return None

    def get_target_entries(self, target_ids: list[str]) -> list[dict]:
        wanted = {str(target_id).strip() for target_id in target_ids if str(target_id).strip()}
        if not wanted:
            return []
        return [entry for entry in self.get_all_targets() if entry.get("id") in wanted]

    def update_target_meta(
        self,
        target_id: str,
        *,
        status: str | None = None,
        tags: list[str] | None = None,
        notes: str | None = None,
        starred: bool | None = None,
        follow_up_due_at: str | None = None,
        follow_up_completed: bool | None = None,
        updated_by: str | None = None,
    ) -> dict:
        entry = self.get_target_entry(target_id)
        if not entry:
            raise ValueError(f"Unknown target_id: {target_id}")

        current = self._build_meta(entry, target_id)
        changed_fragments: list[str] = []

        if status is not None:
            next_status = str(status).strip() or current["status"]
            if next_status != current["status"]:
                changed_fragments.append(f"状态：{current['status']} -> {next_status}")
                current["status"] = next_status
        if tags is not None:
            next_tags = self._normalized_tags(tags)
            if next_tags != current["tags"]:
                changed_fragments.append(
                    "标签：" + ("、".join(next_tags) if next_tags else "已清空")
                )
                current["tags"] = next_tags
        if notes is not None:
            next_notes = str(notes).strip()
            if next_notes != current["notes"]:
                changed_fragments.append("更新了跟进备注")
                current["notes"] = next_notes
        if starred is not None:
            next_starred = bool(starred)
            if next_starred != current["starred"]:
                changed_fragments.append("设为重点" if next_starred else "取消重点")
                current["starred"] = next_starred
        if follow_up_due_at is not None:
            next_due_at = self._normalize_follow_up_due_at(follow_up_due_at)
            if next_due_at != current.get("follow_up_due_at"):
                changed_fragments.append(
                    f"下次跟进时间：{current.get('follow_up_due_at') or '未设置'} -> {next_due_at or '未设置'}"
                )
                current["follow_up_due_at"] = next_due_at
                if next_due_at is None:
                    current["follow_up_completed"] = False
                    current["follow_up_completed_at"] = None
                elif current.get("follow_up_completed"):
                    changed_fragments.append("重新安排下一次跟进")
                    current["follow_up_completed"] = False
                    current["follow_up_completed_at"] = None
        if follow_up_completed is not None:
            if not current.get("follow_up_due_at"):
                raise ValueError("请先设置下次跟进时间，再标记跟进完成。")
            next_completed = bool(follow_up_completed)
            if next_completed != current.get("follow_up_completed", False):
                changed_fragments.append("已完成本轮跟进" if next_completed else "恢复为待跟进")
                current["follow_up_completed"] = next_completed
                current["follow_up_completed_at"] = (
                    time.strftime("%Y-%m-%d %H:%M:%S") if next_completed else None
                )

        current["updated_at"] = time.strftime("%Y-%m-%d %H:%M:%S")
        current["updated_by"] = updated_by
        current["follow_up_state"] = self._compute_follow_up_state(
            due_at=current.get("follow_up_due_at"),
            completed=bool(current.get("follow_up_completed")),
        )
        if changed_fragments:
            self._append_timeline_event(
                current,
                event_type="meta_update",
                summary="更新线索信息",
                details="；".join(changed_fragments),
                actor=updated_by,
            )
        self.lead_meta[target_id] = current
        self._save_lead_meta()
        return current

    def append_timeline_event(
        self,
        target_id: str,
        *,
        summary: str,
        details: str | None = None,
        event_type: str = "follow_up",
        updated_by: str | None = None,
    ) -> dict:
        entry = self.get_target_entry(target_id)
        if not entry:
            raise ValueError(f"Unknown target_id: {target_id}")

        current = self._build_meta(entry, target_id)
        self._append_timeline_event(
            current,
            event_type=event_type,
            summary=str(summary).strip() or "记录跟进事件",
            details=(str(details).strip() or None) if details is not None else None,
            actor=updated_by,
        )
        current["updated_at"] = time.strftime("%Y-%m-%d %H:%M:%S")
        current["updated_by"] = updated_by
        self.lead_meta[target_id] = current
        self._save_lead_meta()
        return current

    def save_lead_advice(
        self,
        target_id: str,
        *,
        advice: dict,
        updated_by: str | None = None,
    ) -> dict:
        entry = self.get_target_entry(target_id)
        if not entry:
            raise ValueError(f"Unknown target_id: {target_id}")

        current = self._build_meta(entry, target_id)
        advice_payload = dict(advice or {})
        advice_payload["generated_at"] = time.strftime("%Y-%m-%d %H:%M:%S")
        advice_payload["generated_by"] = updated_by
        current["advice"] = advice_payload
        current["updated_at"] = advice_payload["generated_at"]
        current["updated_by"] = updated_by
        self._append_timeline_event(
            current,
            event_type="advice_generated",
            summary="生成跟进建议",
            details=f"渠道：{advice_payload.get('recommended_channel') or '待定'}；来源：{advice_payload.get('source') or 'unknown'}",
            actor=updated_by,
        )
        self.lead_meta[target_id] = current
        self._save_lead_meta()
        return current

    def record_crm_sync(
        self,
        target_ids: list[str],
        *,
        target_name: str,
        updated_by: str | None = None,
    ) -> int:
        normalized_ids = []
        seen_ids = set()
        for target_id in target_ids:
            key = str(target_id).strip()
            if not key or key in seen_ids:
                continue
            seen_ids.add(key)
            normalized_ids.append(key)

        updated_count = 0
        for target_id in normalized_ids:
            entry = self.get_target_entry(target_id)
            if not entry:
                continue
            current = self._build_meta(entry, target_id)
            current["updated_at"] = time.strftime("%Y-%m-%d %H:%M:%S")
            current["updated_by"] = updated_by
            self._append_timeline_event(
                current,
                event_type="crm_sync",
                summary="同步到 CRM",
                details=f"目标：{target_name}",
                actor=updated_by,
            )
            self.lead_meta[target_id] = current
            updated_count += 1

        if updated_count:
            self._save_lead_meta()
        return updated_count

    def bulk_update_target_meta(
        self,
        target_ids: list[str],
        *,
        status: str | None = None,
        add_tags: list[str] | None = None,
        starred: bool | None = None,
        updated_by: str | None = None,
    ) -> dict:
        normalized_ids = []
        seen_ids = set()
        for target_id in target_ids:
            key = str(target_id).strip()
            if not key or key in seen_ids:
                continue
            seen_ids.add(key)
            normalized_ids.append(key)

        if not normalized_ids:
            raise ValueError("lead_ids is empty")

        add_tags_normalized = self._normalized_tags(add_tags)
        updated_count = 0
        for target_id in normalized_ids:
            entry = self.get_target_entry(target_id)
            if not entry:
                continue

            current = self._build_meta(entry, target_id)
            changed_fragments: list[str] = []

            if status is not None:
                next_status = str(status).strip() or current["status"]
                if next_status != current["status"]:
                    changed_fragments.append(f"状态：{current['status']} -> {next_status}")
                    current["status"] = next_status

            if add_tags is not None:
                merged_tags = self._normalized_tags([*current.get("tags", []), *add_tags_normalized])
                if merged_tags != current.get("tags", []):
                    changed_fragments.append("追加标签：" + ("、".join(add_tags_normalized) if add_tags_normalized else "无"))
                    current["tags"] = merged_tags

            if starred is not None:
                next_starred = bool(starred)
                if next_starred != current["starred"]:
                    changed_fragments.append("设为重点" if next_starred else "取消重点")
                    current["starred"] = next_starred

            if not changed_fragments:
                continue

            current["updated_at"] = time.strftime("%Y-%m-%d %H:%M:%S")
            current["updated_by"] = updated_by
            self._append_timeline_event(
                current,
                event_type="batch_update",
                summary="批量更新线索",
                details="；".join(changed_fragments),
                actor=updated_by,
            )
            self.lead_meta[target_id] = current
            updated_count += 1

        self._save_lead_meta()
        return {
            "updated_count": updated_count,
            "requested_count": len(normalized_ids),
        }

    def save_target(self, user_data: dict):
        """Saves a target customer's data to a JSON Lines file."""
        target_id = self._build_target_id(user_data)
        if target_id in self.seen_target_ids:
            return False

        entry = {
            "id": target_id,
            "timestamp": time.strftime("%Y-%m-%d %H:%M:%S"),
            "data": user_data
        }
        with open(self.results_file, "a", encoding="utf-8") as f:
            f.write(json.dumps(entry, ensure_ascii=False) + "\n")
        self.seen_target_ids.add(target_id)
        meta = self._build_meta(entry, target_id)
        if not meta.get("timeline"):
            source_fragments = [
                user_data.get("screen_type"),
                user_data.get("nickname") or user_data.get("douyin_id"),
                user_data.get("contact_info"),
            ]
            details = " · ".join(str(fragment).strip() for fragment in source_fragments if fragment)
            self._append_timeline_event(
                meta,
                event_type="captured",
                summary="线索入库",
                details=details or None,
                actor="system",
            )
            self.lead_meta[target_id] = meta
            self._save_lead_meta()
        return True

    def get_all_targets(self) -> list[dict]:
        """Reads all saved targets from the JSONL file."""
        targets = []
        if os.path.exists(self.results_file):
            with open(self.results_file, "r", encoding="utf-8") as f:
                for line in f:
                    try:
                        if line.strip():
                            entry = json.loads(line)
                            entry["id"] = self._entry_target_id(entry)
                            targets.append(entry)
                    except json.JSONDecodeError:
                        continue

        # Return newest first and remove duplicates by id.
        unique_targets = []
        seen = set()
        for entry in reversed(targets):
            target_id = entry.get("id")
            if target_id in seen:
                continue
            seen.add(target_id)
            meta = self._build_meta(entry, target_id)
            entry["meta"] = meta
            entry["insight"] = self._score_lead(entry, meta)
            unique_targets.append(entry)
        return unique_targets

    def get_growth_analytics(self, window_days: int | None = None) -> dict:
        leads = self.get_all_targets()

        if window_days is not None and window_days > 0:
            now = datetime.now()
            if window_days == 1:
                cutoff = datetime(now.year, now.month, now.day)
                window_label = "今日"
            else:
                cutoff = now - timedelta(days=window_days)
                window_label = f"近{window_days}天"

            filtered_leads = []
            for lead in leads:
                captured_at = self._parse_datetime(lead.get("timestamp"))
                if captured_at is None:
                    continue
                if captured_at >= cutoff:
                    filtered_leads.append(lead)
            leads = filtered_leads
        else:
            window_days = 0
            window_label = "全部"

        def lead_status(entry: dict) -> str:
            meta = entry.get("meta") or {}
            data = entry.get("data") or {}
            return str(meta.get("status") or ("qualified" if data.get("is_target_customer") else "new")).strip().lower()

        def has_contact(entry: dict) -> bool:
            return bool(str((entry.get("data") or {}).get("contact_info") or "").strip())

        def is_high_priority(entry: dict) -> bool:
            return str((entry.get("insight") or {}).get("priority") or "").strip().lower() == "high"

        total = len(leads)
        qualified_like = {"qualified", "contacted", "nurturing", "won"}
        contacted_like = {"contacted", "nurturing", "won"}
        nurturing_like = {"nurturing", "won"}

        status_counts = {
            "captured": total,
            "qualified": sum(1 for lead in leads if lead_status(lead) in qualified_like),
            "contacted": sum(1 for lead in leads if lead_status(lead) in contacted_like),
            "nurturing": sum(1 for lead in leads if lead_status(lead) in nurturing_like),
            "won": sum(1 for lead in leads if lead_status(lead) == "won"),
            "archived": sum(1 for lead in leads if lead_status(lead) == "archived"),
        }

        def ratio(numerator: int, denominator: int) -> float:
            if denominator <= 0:
                return 0.0
            return round((numerator / denominator) * 100, 1)

        funnel = [
            {
                "stage": "captured",
                "label": "已采集",
                "count": status_counts["captured"],
                "conversion_rate": 100.0 if status_counts["captured"] > 0 else 0.0,
            },
            {
                "stage": "qualified",
                "label": "已确认",
                "count": status_counts["qualified"],
                "conversion_rate": ratio(status_counts["qualified"], status_counts["captured"]),
            },
            {
                "stage": "contacted",
                "label": "已联系",
                "count": status_counts["contacted"],
                "conversion_rate": ratio(status_counts["contacted"], status_counts["qualified"]),
            },
            {
                "stage": "nurturing",
                "label": "培育中",
                "count": status_counts["nurturing"],
                "conversion_rate": ratio(status_counts["nurturing"], status_counts["contacted"]),
            },
            {
                "stage": "won",
                "label": "已成交",
                "count": status_counts["won"],
                "conversion_rate": ratio(status_counts["won"], status_counts["nurturing"]),
            },
        ]

        source_metrics: dict[str, dict] = {}
        channel_metrics: dict[str, dict] = {}
        for lead in leads:
            data = lead.get("data") or {}
            meta = lead.get("meta") or {}
            insight = lead.get("insight") or {}
            status = lead_status(lead)
            source_name = str(data.get("screen_type") or "未知页面").strip() or "未知页面"
            source_entry = source_metrics.setdefault(
                source_name,
                {
                    "name": source_name,
                    "lead_count": 0,
                    "target_count": 0,
                    "contact_count": 0,
                    "high_priority_count": 0,
                    "qualified_count": 0,
                    "won_count": 0,
                },
            )
            source_entry["lead_count"] += 1
            if data.get("is_target_customer"):
                source_entry["target_count"] += 1
            if has_contact(lead):
                source_entry["contact_count"] += 1
            if is_high_priority(lead):
                source_entry["high_priority_count"] += 1
            if status in qualified_like:
                source_entry["qualified_count"] += 1
            if status == "won":
                source_entry["won_count"] += 1

            advice = meta.get("advice") or {}
            channel_name = str(advice.get("recommended_channel") or "未生成建议").strip() or "未生成建议"
            channel_entry = channel_metrics.setdefault(
                channel_name,
                {
                    "name": channel_name,
                    "lead_count": 0,
                    "first_touch_ready_count": 0,
                    "contacted_count": 0,
                    "nurturing_count": 0,
                    "won_count": 0,
                    "high_priority_count": 0,
                },
            )
            channel_entry["lead_count"] += 1
            if advice.get("first_touch_message"):
                channel_entry["first_touch_ready_count"] += 1
            if status in contacted_like:
                channel_entry["contacted_count"] += 1
            if status in nurturing_like:
                channel_entry["nurturing_count"] += 1
            if status == "won":
                channel_entry["won_count"] += 1
            if str(insight.get("priority") or "").strip().lower() == "high":
                channel_entry["high_priority_count"] += 1

        source_breakdown = []
        for item in source_metrics.values():
            source_breakdown.append(
                {
                    **item,
                    "target_rate": ratio(item["target_count"], item["lead_count"]),
                    "contact_rate": ratio(item["contact_count"], item["lead_count"]),
                    "win_rate": ratio(item["won_count"], item["lead_count"]),
                }
            )
        source_breakdown.sort(key=lambda item: (-item["lead_count"], -item["won_count"], item["name"]))

        channel_breakdown = []
        for item in channel_metrics.values():
            channel_breakdown.append(
                {
                    **item,
                    "contact_conversion_rate": ratio(item["contacted_count"], item["lead_count"]),
                    "win_rate": ratio(item["won_count"], item["lead_count"]),
                }
            )
        channel_breakdown.sort(key=lambda item: (-item["lead_count"], -item["won_count"], item["name"]))

        overdue_count = sum(1 for lead in leads if str((lead.get("meta") or {}).get("follow_up_state") or "") == "overdue")
        follow_up_pending_count = sum(
            1 for lead in leads
            if str((lead.get("meta") or {}).get("follow_up_state") or "") in {"pending", "overdue"}
        )

        return {
            "window_days": window_days,
            "window_label": window_label,
            "window_lead_count": total,
            "summary": {
                "captured_count": status_counts["captured"],
                "qualified_count": status_counts["qualified"],
                "contacted_count": status_counts["contacted"],
                "nurturing_count": status_counts["nurturing"],
                "won_count": status_counts["won"],
                "archived_count": status_counts["archived"],
                "high_priority_count": sum(1 for lead in leads if is_high_priority(lead)),
                "contact_ready_count": sum(1 for lead in leads if has_contact(lead)),
                "overdue_follow_up_count": overdue_count,
                "pending_follow_up_count": follow_up_pending_count,
            },
            "funnel": funnel,
            "source_breakdown": source_breakdown[:8],
            "channel_breakdown": channel_breakdown[:8],
        }

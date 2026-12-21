# Copyright (c) 2026, Sapphire Fountains and contributors
# For license information, please see license.txt

"""The Systems Hub's rules (v1.938.0). Pure: no ``frappe`` import, so
``tests/test_systems_hub.py`` runs every one of them bench-free.

The Systems Hub (``/desk/systems-hub``, ``integration_hub/page/systems_hub/``) shows every desk
user how the AI tools, ERPNext and the other systems are coming along: workstreams from the
systems tracker, a status word per system, the staff requests sent through /feedback, and the
headlines of the last releases. ``api/systems_hub.get_hub`` reads the records and hands them here.
Everything that decides a word, a number, or what a person may see is in this file.

**What staff see and what only System Managers see**, the operations manager's picks of 2026-12-20:

* Every desk user sees each workstream's name, status, progress and status note; its finished and
  next task names unless the group Task has "Hide task names from staff" ticked; a status word per
  system; the versions and the last update; the release headlines; every request's title and stage.
* Only System Managers also see the task names of a hidden workstream, the Integrations Health
  detail behind a status word, who sent each request, and the group Tasks not on the hub yet.
  Request reviewers (Product Feedback Settings) also see who sent each request.
* No cost or money figure appears anywhere.

Indentation is tabs, per ``CLAUDE.md``.
"""

from __future__ import annotations

import datetime
import re
from collections.abc import Iterable, Iterator
from typing import Any

#: The three columns of the hub, in order. The values of the Task field ``custom_systems_hub_area``.
AREAS = ("AI", "ERPNext", "Other systems")

#: A finished workstream stays on the hub this many days after its group Task was completed.
DONE_WINDOW_DAYS = 90

#: "Tasks finished" counts the tasks completed in this many days.
FINISHED_WINDOW_DAYS = 30

#: Task has both spellings on this site: ERPNext's own "Cancelled" and the property-setter "Canceled".
CANCELED = frozenset({"Canceled", "Cancelled"})

#: How many finished and next tasks a workstream shows when it is opened.
RECENT_LIMIT = 3
NEXT_LIMIT = 4

#: The longest status note, request title and release headline the page shows.
NOTE_LIMIT = 140
TITLE_LIMIT = 140
HEADLINE_LIMIT = 100

#: How many releases and how many headlines per release.
RELEASE_LIMIT = 5
HEADLINES_PER_RELEASE = 3


# ------------------------------------------------------------------------------- small helpers


def as_date(value: Any) -> datetime.date | None:
	"""A date from a date, a datetime or an ISO string (``"2026-12-18"`` or ``"2026-12-18 09:12:00"``).

	Anything else is ``None``, never an exception: one odd value must not blank the page.
	"""
	if value is None or value == "":
		return None
	if isinstance(value, datetime.datetime):
		return value.date()
	if isinstance(value, datetime.date):
		return value
	text = str(value).strip()[:10]
	try:
		return datetime.date.fromisoformat(text)
	except ValueError:
		return None


def iso(value: Any) -> str | None:
	day = as_date(value)
	return day.isoformat() if day else None


_TAG = re.compile(r"<[^>]*>")
_SPACE = re.compile(r"\s+")


def one_line(value: Any, limit: int) -> str:
	"""Tags dropped, whitespace collapsed to single spaces, at most ``limit`` characters (an
	ellipsis marks a cut). The page escapes it again; this keeps a pasted paragraph to one line."""
	text = _SPACE.sub(" ", _TAG.sub(" ", str(value or ""))).strip()
	if len(text) > limit:
		text = text[: limit - 1].rstrip() + "…"
	return text


def version_key(version: Any) -> tuple[int, int, int] | None:
	"""``(major, minor, patch)`` as ints, or ``None``. Compared as ints, never as text, as
	``product_feedback/release_sync.version_key`` does: ``"1.99.0" < "1.100.0"`` is false as strings."""
	match = re.match(r"^(\d+)\.(\d+)\.(\d+)$", str(version or "").strip())
	if not match:
		return None
	return int(match.group(1)), int(match.group(2)), int(match.group(3))


# ---------------------------------------------------------------------------------- workstreams


def workstream_state(status: Any) -> str | None:
	"""A group Task's status as the hub says it: ``in_progress``, ``in_review`` or ``done``.

	``None`` for a canceled group Task, a template, or a status this does not know, which keeps
	it off the hub.
	"""
	status = str(status or "").strip()
	if status in CANCELED:
		return None
	if status == "Completed":
		return "done"
	if status == "Pending Review":
		return "in_review"
	if status in ("Open", "Working", "Overdue"):
		return "in_progress"
	return None


def task_state(status: Any) -> str | None:
	"""A task inside a workstream: ``done``, ``in_progress``, ``in_review`` or ``not_started``.

	``None`` for a canceled task (not counted at all) or an unknown status.
	"""
	status = str(status or "").strip()
	if status in CANCELED:
		return None
	if status == "Completed":
		return "done"
	if status == "Working":
		return "in_progress"
	if status == "Pending Review":
		return "in_review"
	if status in ("Open", "Overdue"):
		return "not_started"
	return None


def progress(statuses: Iterable[Any]) -> dict[str, int]:
	"""Done of total, the canceled ones counted apart and left out of both.

	The percentage is rounded down, so a workstream reads 100% only when every task is done.
	"""
	done = total = canceled = 0
	for status in statuses:
		if str(status or "").strip() in CANCELED:
			canceled += 1
			continue
		state = task_state(status)
		if state is None:
			continue
		total += 1
		if state == "done":
			done += 1
	percent = (done * 100) // total if total else 0
	return {"done": done, "total": total, "canceled": canceled, "percent": percent}


def on_the_hub(group: dict[str, Any], today: datetime.date) -> bool:
	"""Whether a group Task with an area shows: active, or completed in the last 90 days.

	A completed group Task with no Completed On falls back to its last change.
	"""
	state = workstream_state(group.get("status"))
	if state is None:
		return False
	if str(group.get("area") or "") not in AREAS:
		return False
	if state != "done":
		return True
	when = as_date(group.get("completed_on")) or as_date(group.get("modified"))
	return when is not None and 0 <= (today - when).days <= DONE_WINDOW_DAYS


_NEXT_ORDER = {"in_progress": 0, "in_review": 1, "not_started": 2}


def build_workstream(
	group: dict[str, Any], tasks: list[dict[str, Any]], *, can_see_hidden: bool
) -> dict[str, Any]:
	"""One workstream as the page draws it, from its group Task and the tasks under it.

	``tasks`` are the non-group Tasks between the group's ``lft`` and ``rgt``. Their names go out
	only when the group is not hidden from staff, or the viewer may see hidden names (System
	Managers). ``names_hidden`` is sent either way, so a System Manager sees the flag and staff
	see why the lists are missing.
	"""
	state = workstream_state(group.get("status"))
	hidden = bool(group.get("hide_tasks"))
	show_names = (not hidden) or can_see_hidden

	finished = [t for t in tasks if task_state(t.get("status")) == "done"]
	finished.sort(key=lambda t: as_date(t.get("completed_on")) or datetime.date.min, reverse=True)
	upcoming = [t for t in tasks if task_state(t.get("status")) in _NEXT_ORDER]
	upcoming.sort(
		key=lambda t: (
			_NEXT_ORDER[task_state(t.get("status"))],
			as_date(t.get("exp_start_date")) or datetime.date.max,
			str(t.get("name") or ""),
		)
	)

	last_finished = as_date(finished[0].get("completed_on")) if finished else None
	out = {
		"name": group.get("name"),
		"title": one_line(group.get("subject"), TITLE_LIMIT),
		"area": group.get("area"),
		"state": state,
		"done_on": iso(group.get("completed_on") or group.get("modified")) if state == "done" else None,
		"started_on": iso(
			group.get("exp_start_date") or group.get("act_start_date") or group.get("creation")
		),
		"last_finished_on": last_finished.isoformat() if last_finished else None,
		"note": one_line(group.get("note"), NOTE_LIMIT),
		"progress": progress(t.get("status") for t in tasks),
		"names_hidden": hidden,
		"recent": [],
		"next": [],
	}
	if show_names:
		out["recent"] = [
			{"subject": one_line(t.get("subject"), TITLE_LIMIT), "on": iso(t.get("completed_on"))}
			for t in finished[:RECENT_LIMIT]
		]
		out["next"] = [
			{"subject": one_line(t.get("subject"), TITLE_LIMIT), "state": task_state(t.get("status"))}
			for t in upcoming[:NEXT_LIMIT]
		]
	return out


def finished_since(
	tasks: Iterable[dict[str, Any]], today: datetime.date, days: int = FINISHED_WINDOW_DAYS
) -> int:
	"""Distinct tasks completed in the last ``days`` days. A task under two filed groups (a
	nested group with its own area) counts once."""
	seen = set()
	for task in tasks:
		if task_state(task.get("status")) != "done":
			continue
		when = as_date(task.get("completed_on"))
		if when is None or not (0 <= (today - when).days <= days):
			continue
		seen.add(task.get("name"))
	return len(seen)


# ------------------------------------------------------------------------------------- requests

#: Enhancement Request statuses before any Task exists: the request has been received.
RECEIVED_STATUSES = frozenset({"Submitted", "Approved", "Breakdown Ready", "Breakdown Failed"})

#: What ``product_feedback.task_writer.mark_shipped`` sets when a release ships a request's Task
#: (``SHIPPED_STATUS``). A person closes it to Completed later; both mean it has shipped.
SHIPPED_TASK_STATUSES = frozenset({"Completed", "Pending Review"})


def request_stage(status: Any, tasks: Iterable[dict[str, Any]]) -> tuple[str, str | None]:
	"""``(stage, date)`` for one request. Stages: ``received``, ``planned``, ``in_progress``,
	``shipped``, ``not_planned``, ``duplicate``.

	Once its Tasks exist the stage follows them: every live Task shipped is ``shipped`` (dated by
	the latest Completed On, or the last change of a Task still in review), any one shipped or
	being worked is ``in_progress``, and otherwise ``planned``. Canceled Tasks are left out; a
	request whose Tasks were all canceled reads ``planned``, which is what someone has to decide.
	"""
	status = str(status or "").strip()
	if status == "Rejected":
		return "not_planned", None
	if status == "Duplicate":
		return "duplicate", None
	if status != "Tasks Created":
		return "received", None
	live = [t for t in tasks if str(t.get("status") or "").strip() not in CANCELED]
	if not live:
		return "planned", None
	shipped = [t for t in live if str(t.get("status") or "").strip() in SHIPPED_TASK_STATUSES]
	if len(shipped) == len(live):
		dates = [as_date(t.get("completed_on")) or as_date(t.get("modified")) for t in live]
		dates = [d for d in dates if d]
		return "shipped", (max(dates).isoformat() if dates else None)
	if shipped or any(str(t.get("status") or "").strip() == "Working" for t in live):
		return "in_progress", None
	return "planned", None


def request_visible(status: Any, own: bool) -> bool:
	"""A rejected or duplicate request is listed only to the person who sent it."""
	if str(status or "").strip() in ("Rejected", "Duplicate"):
		return own
	return True


def short_name(full_name: Any) -> str:
	"""``"First L."`` from a full name, or the one word there is."""
	words = str(full_name or "").split()
	if not words:
		return ""
	if len(words) == 1:
		return words[0]
	return f"{words[0]} {words[-1][0]}."


def build_request(
	req: dict[str, Any],
	tasks: Iterable[dict[str, Any]],
	*,
	viewer: str,
	system_manager: bool,
	sees_senders: bool,
	sender_name: str = "",
) -> dict[str, Any]:
	"""One row of Staff Requests.

	The request's id (which the page turns into a link to /feedback/request/<id>) goes only to the
	person who sent it and to System Managers, the two who can open it. The sender's name goes only
	to the people who review requests, and is never needed for your own row, which says "Yours".
	"""
	own = viewer in (req.get("requested_by"), req.get("owner"))
	stage, stage_on = request_stage(req.get("status"), tasks)
	row = {
		"title": one_line(req.get("title"), TITLE_LIMIT),
		"kind": req.get("request_type") or "Feature",
		"sent_on": iso(req.get("requested_at") or req.get("creation")),
		"stage": stage,
		"stage_on": stage_on,
		"yours": bool(own),
	}
	if own or system_manager:
		row["name"] = req.get("name")
	if sees_senders and not own:
		row["sent_by"] = short_name(sender_name)
	return row


def request_counts(rows: Iterable[dict[str, Any]]) -> dict[str, int]:
	counts: dict[str, int] = {}
	for row in rows:
		counts[row["stage"]] = counts.get(row["stage"], 0) + 1
	return counts


# ------------------------------------------------------------------------------------- releases

_RELEASE_HEADING = re.compile(r"^## \[(\d+\.\d+\.\d+)\] - (\d{4}-\d{2}-\d{2})[ \t]*$", re.M)
_ANY_H2 = re.compile(r"^## ", re.M)
_H3 = re.compile(r"^### (.+?)\s*$")
_BULLET = re.compile(r"^[-*] ")
_LEAD_IN = re.compile(r"^[-*] \*\*(.+?)\*\*")
_FENCE = re.compile(r"^\s*(```|~~~)")
_LINK = re.compile(r"\[([^\]]*)\]\([^)]*\)")
_CODE = re.compile(r"`([^`]*)`")
_WORD = re.compile(r"[A-Za-z][A-Za-z'’-]*")

#: Where headlines come from: the bold lead-ins of a release's Added bullets, or, when it added
#: nothing, of its Changed bullets. Fixed bullets are counted, not quoted: on the real file they
#: are written for developers ("Thinking levels other than LOW, MEDIUM and HIGH are refused..."),
#: and staff need to know that things were fixed more than how. A Security section is never quoted
#: or counted, and the explanatory sections (Notes, "Why it works the way it does", review rounds)
#: are left alone.
HEADLINE_KINDS = ("Added", "Changed")
FIX_KIND = "Fixed"


def changelog_releases(text: str) -> Iterator[tuple[str, str, str]]:
	"""``(version, date, section text)`` for each ``## [x.y.z] - YYYY-MM-DD`` section, in file
	order (newest first). A section ends at the next ``## `` heading of any kind, as
	``release_sync.changelog_versions`` reads it; ``[Unreleased]`` is never a release.

	A generator: the file is over 6 MB and the hub wants its top five sections, so a caller that
	stops early never scans the rest.
	"""
	text = text or ""
	previous = None
	for match in _RELEASE_HEADING.finditer(text):
		if previous is not None:
			yield _section(text, previous, match.start())
		previous = match
	if previous is not None:
		yield _section(text, previous, len(text))


def _section(text: str, match: re.Match, end: int) -> tuple[str, str, str]:
	body = text[match.end() : end]
	stop = _ANY_H2.search(body)
	if stop:
		body = body[: stop.start()]
	return match.group(1), match.group(2), body


def _plain(lead_in: str) -> str:
	"""A bold lead-in in plain words, or ``""`` when it is an identifier rather than words.

	A lead-in with a code span needs two words outside it: one that is mostly code
	(``**`api/email_editor.py`**``, ``**`manager_boot` returns `can_receive`**``) is skipped, and
	one that only names a thing in code keeps the name without the backticks (``**The
	`email-editor` Desk page**`` reads "The email-editor Desk page"). Without code, one word is a
	headline ("**Dress and Attire**", "**Campaigns**").
	"""
	words = _WORD.findall(_CODE.sub(" ", lead_in))
	if len(words) < (2 if "`" in lead_in else 1):
		return ""
	text = _CODE.sub(r"\1", _LINK.sub(r"\1", lead_in))
	text = text.replace("**", "").replace("*", "").replace("__", "")
	text = _SPACE.sub(" ", text).strip().rstrip(":.,;").strip()
	return one_line(text, HEADLINE_LIMIT)


def headlines(section: str, limit: int = HEADLINES_PER_RELEASE) -> dict[str, Any]:
	"""``{"headlines": [...], "fixes": n}`` for one release.

	Up to ``limit`` headlines from the Added lead-ins, or from Changed when nothing was added (see
	:data:`HEADLINE_KINDS`), the same one twice kept once; ``fixes`` is how many bullets its Fixed
	section has. Lines in a code fence are examples and never count.
	"""
	found: dict[str, list[str]] = {kind: [] for kind in HEADLINE_KINDS}
	fixes = 0
	kind = None
	in_fence = False
	for line in (section or "").splitlines():
		if _FENCE.match(line):
			in_fence = not in_fence
			continue
		if in_fence:
			continue
		heading = _H3.match(line)
		if heading:
			kind = heading.group(1).strip()
			continue
		if kind == FIX_KIND:
			if _BULLET.match(line):
				fixes += 1
			continue
		if kind not in found:
			continue
		lead = _LEAD_IN.match(line)
		if not lead:
			continue
		text = _plain(lead.group(1))
		if text:
			found[kind].append(text)
	picked = next((found[name] for name in HEADLINE_KINDS if found[name]), [])
	out: list[str] = []
	seen = set()
	for text in picked:
		if text.lower() in seen:
			continue
		seen.add(text.lower())
		out.append(text)
		if len(out) >= limit:
			break
	return {"headlines": out, "fixes": fixes}


def releases(text: str, installed: Any, limit: int = RELEASE_LIMIT) -> list[dict[str, Any]]:
	"""The newest ``limit`` releases at or below the installed version:
	``{version, date, headlines, fixes}`` each.

	The CHANGELOG on disk is not proof its code is live: a migrate that aborted leaves the new file
	with the old code (``release_sync``'s module docstring, and the v1.395.0 incident in
	``CLAUDE.md``). So a section above the version ``tabInstalled Application`` records is not
	shown. With no installed version known, nothing is held back.
	"""
	ceiling = version_key(installed)
	out = []
	for version, day, body in changelog_releases(text):
		key = version_key(version)
		if ceiling and key and key > ceiling:
			continue
		out.append({"version": version, "date": day, **headlines(body)})
		if len(out) >= limit:
			break
	return out


# --------------------------------------------------------------------------------------- status

#: The status rows staff see, and the Integrations Health checks behind each
#: (``api/integrations_health._INTEGRATIONS`` keys). Package tracking is the worse of its two.
#: Device management (Miradore, Action1) is left off: it says nothing to staff about their tools.
STATUS_SYSTEMS = (
	("quickbooks", "QuickBooks", ("quickbooks",)),
	("drive", "Google Drive", ("drive",)),
	("phone", "Phone calls and texts", ("triton",)),
	("ai_drafting", "AI drafting", ("gemini",)),
	("analytics", "Website analytics", ("ga4",)),
	("packages", "Package tracking", ("fedex", "ups")),
)

#: Integrations Health speaks green / amber / red; the page's kit speaks good / warn / danger.
TONE_ALIASES = {"green": "good", "amber": "warn", "yellow": "warn", "red": "danger"}
_TONE_RANK = {"danger": 3, "warn": 2, "good": 1, "neutral": 0}

STATUS_WORDS = {"good": "Working", "warn": "Needs a look", "danger": "Down"}


def tone(value: Any) -> str:
	value = str(value or "").strip().lower()
	value = TONE_ALIASES.get(value, value)
	return value if value in _TONE_RANK else "neutral"


def status_word(tone_value: str, configured: bool) -> str:
	if tone_value in STATUS_WORDS:
		return STATUS_WORDS[tone_value]
	return "No recent check" if configured else "Not set up"


def combine(tiles: Iterable[dict[str, Any]]) -> tuple[str, bool]:
	"""The worst tone among the tiles that are set up, and whether any is. A tile with no
	``configured`` key counts as set up."""
	configured = [t for t in tiles if t.get("configured", True)]
	if not configured:
		return "neutral", False
	worst = max((tone(t.get("status")) for t in configured), key=lambda v: _TONE_RANK[v])
	return worst, True


def status_rows(tiles: dict[str, dict[str, Any]]) -> list[dict[str, Any]]:
	"""One row per system staff see: ``{key, label, tone, word}``. A system whose checks are all
	missing (a check that raised) is left out rather than shown as fine."""
	rows = []
	for key, label, sources in STATUS_SYSTEMS:
		found = [tiles[source] for source in sources if source in tiles]
		if not found:
			continue
		value, configured = combine(found)
		rows.append({"key": key, "label": label, "tone": value, "word": status_word(value, configured)})
	return rows


def scheduler_row(scheduler: dict[str, Any] | None) -> dict[str, Any]:
	"""Background jobs: down with the scheduler off, needs a look after a failed app job in the
	last 24 hours, else working."""
	if not scheduler or scheduler.get("enabled") is None:
		value = "neutral"
	elif not scheduler.get("enabled"):
		value = "danger"
	elif int(scheduler.get("failed_24h") or 0) > 0:
		value = "warn"
	else:
		value = "good"
	return {"key": "jobs", "label": "Background jobs", "tone": value, "word": status_word(value, True)}


def tile_detail(tile: dict[str, Any]) -> str:
	"""An Integrations Health tile's headline and notes as one line, for System Managers."""
	parts = [one_line(part, 200) for part in [tile.get("headline"), *(tile.get("notes") or [])]]
	parts = [part for part in parts if part]
	joined = " ".join(part if part[-1] in ".!?…" else part + "." for part in parts)
	return one_line(joined, 300)

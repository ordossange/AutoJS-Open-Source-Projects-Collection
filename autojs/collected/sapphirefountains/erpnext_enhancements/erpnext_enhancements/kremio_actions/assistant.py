# Copyright (c) 2026, Sapphire Fountains and contributors
# For license information, please see license.txt

"""Triton in the Kremio app's chat (v1.939.0): Sapphire's assistant provider for Kremio, an adapter.

Kremio Connect's assistant contract (its ``docs/ASSISTANT.md``, protocol "1", Kremio Connect
0.16.0) asks a site app for one provider class, named in ``hooks.py``::

    kremio_assistant = ["erpnext_enhancements.kremio_actions.assistant.SapphireTriton"]

Kremio Connect owns the app-facing actions, who may call them, input checks, its own rate limits,
the background job that waits for an answer, and what is logged. This class answers through
``triton_chat.py``, the same server-side bridge the Desk widget uses, so a conversation on the
phone is the same Triton conversation the widget shows, with the same rules:

- **Who may use it** is the widget's rule, ``triton_chat.user_has_widget_access``: a System User,
  and only those on the allow list while it is on. ``status`` says so before anything runs, and
  every call to Triton mints the person's own token through ``mint_user_token``, which refuses
  anyone else.
- **One budget.** Each answer counts in the widget's own hourly bucket (``stream_query``'s, 300 an
  hour), so the phone and the desk share it. Counted in the job (``count_user_rate``), since the
  widget's decorator counts only inside a web request.
- **One turn at a time, and never for long.** Kremio Connect runs each turn as a job on the
  ``long`` queue, which the accounting intake, calendar sync, the time kiosk and the briefings
  share. So a person has one turn running at most (:func:`_one_turn`), a turn gets the widget's
  request timeout from when they asked (:data:`TURN_BUDGET_S`), and one that would start after
  that ends at once rather than run for an answer nobody is waiting for.
- **The widget's settings.** No page context while ``enable_page_context`` is off; no approval
  while ``enable_write_actions`` is off (declining still works).
- **Approvals.** When Triton proposes a write it asks first (its pending action). The app shows
  Approve and Decline; :meth:`SapphireTriton.decide` checks that the action is this
  conversation's and still pending, then confirms or cancels it exactly as the widget's buttons
  do, and after an approval :meth:`SapphireTriton.resume` sends the widget's hidden "please
  proceed" so Triton carries it out and reports back. Triton itself refuses, from any session
  ERPNext vouched for, an action outside ERPNext (mail, files, the books); the app then says to
  approve it in Triton. So does a high-risk action: the card on the phone has no high-risk
  marker, so those are approved in Triton itself. A write Triton makes to ERPNext still goes
  through ERPNext's own approval cards where those apply: nothing here changes that.
- **URL values** in everything Triton returns are scrubbed in ``triton_chat`` (``call_triton``,
  ``stream_events``), as for the widget.

What the app does not get yet: sources and citations, charts, attachments, the model and persona
pickers and web search. A turn from the phone uses the conversation's persona and Auto.

**Kremio Connect is optional on this site,** as for ``time_clock.py``: the import below is
guarded, nothing else in the app imports this module, and only Kremio Connect's provider loader
reads the ``kremio_assistant`` hook (0.16.0 and later; an older one ignores it).
"""

import json
import re
import time
import uuid
from contextlib import contextmanager
from datetime import datetime, timezone

import frappe
import requests
from frappe import _
from frappe.utils import cint

from erpnext_enhancements import triton_chat
from erpnext_enhancements.utils.user_rate_limit import count_user_rate

try:  # Kremio Connect is optional: see the module docstring.
	from kremio_connect.assistant import AssistantProvider, approval_closed, not_found, unreachable

	KREMIO_CONNECT = True
except ImportError:  # pragma: no cover - exercised by the suite without kremio_connect
	AssistantProvider = object
	approval_closed = not_found = unreachable = None
	KREMIO_CONNECT = False

NAME = "Triton"

#: The continuation the Desk widget sends after an approval (``triton_widget.js``, ``decideAction``),
#: word for word: Triton stores it as a hidden note and carries out the approved action.
CONTINUE = "The proposed action was approved. Please proceed."

#: The widget's own bucket and limit (``triton_chat.stream_query``), so phone and desk share one budget.
RATE_BUCKET = "erpnext_enhancements.triton_chat.stream_query"
RATE_LIMIT = 300
RATE_WINDOW_S = 3600

#: How much of a conversation the app gets when it is reopened, newest last. Also how far back
#: :meth:`SapphireTriton.decide` looks for the action it is asked to decide.
HISTORY_LIMIT = 100

#: How long one turn may take, from when the person asked, in seconds: the widget's own request
#: timeout (``Triton Assistant Settings.request_timeout``, 120 unless set). Kremio Connect runs
#: every turn on the ``long`` queue, beside the accounting intake, calendar sync, the time kiosk
#: and the briefings, and gives the job this plus a minute. A turn that would start after it ends
#: at once; one still reading when it passes stops there (:func:`_turn`).
TURN_BUDGET_S = 120

#: One turn at a time per person (``SET NX EX``). It outlives the job's own hard stop (the budget
#: plus Kremio Connect's minute) so a second turn can never overlap a first that is still running,
#: and expires on its own if a worker dies holding it.
TURN_LOCK_TTL_S = TURN_BUDGET_S + 90

#: The sentence Triton's 403 carries, in the app's words: it is what the app shows for every
#: approval that has to be made in Triton itself.
OPEN_IN_TRITON = "Open Triton itself to approve this. It can't be approved from the app."

#: What Triton's confirm and cancel answer with a 400 when the action is already decided, has
#: expired or is gone (``app/core/actions.py``: ``_load_action`` and the status checks). Any
#: other 400 from confirm is the write itself failing while it ran: the action is then "failed".
_CLOSED_DETAIL = re.compile(r"^Action \S+ (?:not found|has expired|is already \w+)$")

#: The start of the page-context preamble ``triton_chat._build_prompt`` puts before a message that
#: was asked about a page or a document. Triton stores the message with it; the app shows the
#: person's own words.
CONTEXT_PREAMBLE = "[ERPNEXT PAGE CONTEXT]"

# Kremio Connect's limits (its assistant/models.py), applied here so a long value is cut rather
# than the whole reply refused.
MAX_TEXT = 200_000
MAX_NOTE = 200
MAX_TITLE = 140
MAX_THREAD_TITLE = 280
MAX_SUMMARY = 2000
MAX_LIST = 20
MAX_THREADS = 200
MAX_MESSAGES = 500

#: Triton's pending-action states (``PendingAction.status``, and ``live_status`` on a reopened
#: chat, "expired" once Triton has purged the row) as Kremio's.
_STATUS = {
	"pending": "pending",
	"approved": "approved",
	"executed": "approved",
	"confirmed": "approved",
	"cancelled": "declined",
	"canceled": "declined",
	"declined": "declined",
	"expired": "expired",
	"failed": "failed",
}


def _clip(value, limit: int) -> str:
	return str(value or "")[:limit]


def _session_id(thread_id) -> int:
	"""A Triton session id is a positive integer written the one way ``new_thread`` and ``threads``
	write it. Anything else ("007", " 7", full-width digits, "7; DROP") is no conversation of
	anyone's: refused here, before Triton is asked, rather than answered under another spelling."""
	text = thread_id if isinstance(thread_id, str) else str(thread_id or "")
	sid = int(text) if text.isascii() and text.isdigit() else 0
	if sid <= 0 or str(sid) != text:
		raise not_found()
	return sid


def _as_caller(user) -> None:
	"""Every call is the signed-in person's own. Kremio Connect passes the session user; any other
	name is refused before anything is read or sent."""
	if not user or user != frappe.session.user:
		frappe.throw(_("You can only use Triton as yourself."), frappe.PermissionError)


def _now() -> float:
	return time.time()


def _queued_at() -> float | None:
	"""When the background job running this turn was queued (epoch seconds), or None outside one.

	Read from RQ's own job record: Kremio Connect queues the turn the moment the person asks, so this
	is when they started waiting. RQ writes ``enqueued_at`` naive in UTC before 2.0 and aware after.
	"""
	try:
		from rq import get_current_job

		job = get_current_job()
		moment = getattr(job, "enqueued_at", None) if job else None
	except Exception:
		return None
	if not isinstance(moment, datetime):
		return None
	if moment.tzinfo is None:
		moment = moment.replace(tzinfo=timezone.utc)
	return moment.timestamp()


def _deadline() -> float:
	"""When this turn's time is up: the budget from when the person asked, or from now."""
	return (_queued_at() or _now()) + TURN_BUDGET_S


def _not_ok(message: str) -> dict:
	"""A reply that says, in a sentence, why there is no answer."""
	return {"ok": False, "text": "", "model": None, "notices": [], "errors": [message], "approvals": []}


#: Delete the turn lock only while it still holds this turn's token.
_RELEASE_LUA = "if redis.call('get', KEYS[1]) == ARGV[1] then return redis.call('del', KEYS[1]) end return 0"


@contextmanager
def _one_turn(user: str):
	"""Yield True while this person has no other turn running, holding that until the turn ends.

	A Redis ``SET NX EX`` with a token of this turn's own, given back by compare-and-delete in a
	``finally`` so a turn whose lock already expired never frees the next one's. If Redis cannot be
	reached the turn goes ahead: Kremio Connect keeps its turns in the same Redis, so it would
	already have failed, and a refused answer is worse than an unguarded one.
	"""
	key, token = None, uuid.uuid4().hex
	try:
		key = frappe.cache.make_key(f"ee_kremio_assistant_turn:{user}")
		held = frappe.cache.set(key, token, ex=TURN_LOCK_TTL_S, nx=True)
	except Exception:
		key, held = None, True
	if not held:
		yield False
		return
	try:
		yield True
	finally:
		if key:
			try:
				frappe.cache.eval(_RELEASE_LUA, 1, key, token)
			except Exception:
				pass


def _ms(value) -> int | None:
	"""Epoch ms of one of Triton's ISO timestamps (naive means UTC), or None."""
	if not isinstance(value, str) or not value:
		return None
	try:
		moment = datetime.fromisoformat(value.replace("Z", "+00:00"))
	except ValueError:
		return None
	if moment.tzinfo is None:
		moment = moment.replace(tzinfo=timezone.utc)
	return int(moment.timestamp() * 1000)


def _approval(params, status: str = "pending") -> dict | None:
	"""One of Triton's pending actions as a Kremio approval: what it would do, never its arguments."""
	if not isinstance(params, dict):
		return None
	action_id = str(params.get("action_id") or "").strip()
	if not triton_chat._ACTION_ID_RE.match(action_id):
		return None
	title = _clip(params.get("summary") or params.get("tool_name") or _("Proposed action"), MAX_TITLE)
	return {
		"id": action_id,
		"title": title.strip() or _("Proposed action"),
		"summary": _clip(params.get("description"), MAX_SUMMARY),
		"status": _STATUS.get(str(status or "").lower(), "expired"),
	}


def _approvals(items, live: bool) -> list[dict]:
	found, seen = [], set()
	for params in items or []:
		status = (params.get("live_status") or "expired") if live and isinstance(params, dict) else "pending"
		approval = _approval(params, status)
		if approval and approval["id"] not in seen and len(found) < MAX_LIST:
			seen.add(approval["id"])
			found.append(approval)
	return found


def _without_preamble(content: str) -> str:
	if content.startswith(CONTEXT_PREAMBLE) and "\n\n" in content:
		return content.split("\n\n", 1)[1]
	return content


def _context_refs(context) -> str | None:
	"""Kremio's context (a document, or a DocType alone) as the widget's page-context refs."""
	if context is None:
		return None
	doctype = getattr(context, "doctype", None) or (
		context.get("doctype") if isinstance(context, dict) else None
	)
	docname = getattr(context, "docname", None) or (
		context.get("docname") if isinstance(context, dict) else None
	)
	if not doctype:
		return None
	if docname:
		return json.dumps([{"type": "document", "doctype": doctype, "name": docname}])
	return json.dumps([{"type": "list", "doctype": doctype}])


def _call(method: str, path: str, payload: dict | None = None):
	"""``triton_chat.call_triton``, with Triton's failures as Kremio's.

	404 is a conversation that isn't the person's or is gone. A permission refusal (no access, a
	refused token) goes through as it is. Anything else, Triton unreachable or misconfigured
	included, is ``unreachable``: the app says to try again, and nothing about Triton's address
	or error reaches the phone.
	"""
	try:
		return triton_chat.call_triton(method, path, payload)
	except triton_chat.TritonHTTPError as e:
		if e.status_code == 404:
			raise not_found() from None
		raise unreachable() from None
	except frappe.PermissionError:
		raise
	except frappe.ValidationError:
		raise unreachable() from None


class SapphireTriton(AssistantProvider):
	name = NAME
	features = frozenset({"threads", "context", "progress", "approvals"})
	max_message_length = 8000
	# The widget's request timeout (TURN_BUDGET_S). Kremio Connect gives the job this plus a minute.
	turn_timeout_s = TURN_BUDGET_S

	def status(self, user: str) -> dict:
		if not user or user != frappe.session.user:
			return {"usable": False, "reason": "no_access"}
		try:
			settings = triton_chat.get_settings()
		except Exception:
			return {"usable": False, "reason": "not_configured"}
		if not settings.get("enabled"):
			return {"usable": False, "reason": "disabled"}
		if not settings.get("base_url") or not settings.get("gateway_secret"):
			return {"usable": False, "reason": "not_configured"}
		if not triton_chat.user_has_widget_access(settings):
			return {"usable": False, "reason": "no_access"}
		return {"usable": True, "reason": None}

	def new_thread(self, user: str, title: str) -> dict:
		_as_caller(user)
		try:
			session = triton_chat.start_session(title=title or None)
		except frappe.PermissionError:
			raise
		except Exception:
			raise unreachable() from None
		if not isinstance(session, dict) or not session.get("id"):
			raise unreachable()
		return {
			"thread_id": str(session["id"]),
			"title": _clip(session.get("title") or title, MAX_THREAD_TITLE),
		}

	def threads(self, user: str) -> list[dict]:
		_as_caller(user)
		rows = _call("GET", "/api/v1/assistant/sessions")
		found = []
		for row in rows if isinstance(rows, list) else []:
			if isinstance(row, dict) and cint(row.get("id")) > 0:
				found.append(
					{"thread_id": str(cint(row["id"])), "title": _clip(row.get("title"), MAX_THREAD_TITLE)}
				)
			if len(found) >= MAX_THREADS:
				break
		return found

	def history(self, user: str, thread_id: str) -> dict:
		_as_caller(user)
		sid = _session_id(thread_id)
		rows = _call("GET", f"/api/v1/assistant/sessions/{sid}/messages?limit={HISTORY_LIMIT}")
		rows = rows if isinstance(rows, list) else []
		messages = []
		for row in rows:
			if not isinstance(row, dict):
				continue
			meta = row.get("ui_metadata") if isinstance(row.get("ui_metadata"), dict) else {}
			role = row.get("role")
			# A hidden continuation and Triton's own notes of a decision are for the model only;
			# the widget skips them too.
			if meta.get("system_note") or role not in ("user", "assistant"):
				continue
			content = str(row.get("content") or "")
			if role == "user":
				content = _without_preamble(content)
			messages.append(
				{
					"id": str(row.get("id") or len(messages)),
					"role": role,
					"content": content[:MAX_TEXT],
					"created_ms": _ms(row.get("created_at")),
					"approvals": _approvals(meta.get("pending_actions"), live=True),
				}
			)
		return {
			"thread_id": str(sid),
			"messages": messages[-MAX_MESSAGES:],
			"truncated": len(rows) >= HISTORY_LIMIT,
		}

	def answer(self, user: str, thread_id: str, content: str, context, progress) -> dict:
		_as_caller(user)
		sid = _session_id(thread_id)
		deadline = _deadline()
		if _now() >= deadline:
			return _not_ok(_("That waited too long to start. Ask again."))
		with _one_turn(user) as mine:
			if not mine:
				return _not_ok(_("Triton is still answering your last message. Wait for it, then ask again."))
			count_user_rate(RATE_BUCKET, RATE_LIMIT, RATE_WINDOW_S, user)
			# The widget sends no page context while it is off (``triton_widget.js``); nor does the phone.
			refs = _context_refs(context) if _settings().get("enable_page_context") else None
			return _turn(sid, content, refs, False, progress, deadline)

	def decide(self, user: str, thread_id: str, approval_id: str, approve: bool) -> dict:
		_as_caller(user)
		sid = _session_id(thread_id)
		action_id = str(approval_id or "").strip()
		if not triton_chat._ACTION_ID_RE.match(action_id):
			raise approval_closed()
		# Declining is always allowed: it changes nothing. Approving is held to what the widget's
		# settings say and to what the card on the phone cannot show.
		if approve and not _settings().get("enable_write_actions"):
			frappe.throw(
				_("Triton can't make changes on this site right now, so this can't be approved."),
				frappe.PermissionError,
			)
		pending = _pending_action(sid, action_id)
		if pending is None or str(pending.get("live_status") or "").lower() != "pending":
			raise approval_closed()
		# The phone's card has no high-risk marker (``_approval`` sends no ``risk``), so a high-risk
		# action is approved where the person sees it as one: in Triton itself.
		if approve and str(pending.get("risk") or "").lower() == "high":
			frappe.throw(_(OPEN_IN_TRITON), frappe.PermissionError)
		try:
			triton_chat.call_triton(
				"POST",
				triton_chat._action_path(action_id, "confirm" if approve else "cancel"),
				{"session_id": sid},
			)
		except triton_chat.TritonHTTPError as e:
			if e.status_code == 400 and approve and not _closed(e.detail):
				# Triton ran the write and it failed: the action is "failed" now, not already decided.
				return {"status": "failed", "resume": False}
			if e.status_code in (400, 404):
				raise approval_closed() from None
			if e.status_code == 403:
				frappe.throw(_(OPEN_IN_TRITON), frappe.PermissionError)
			raise unreachable(_("Triton could not carry that out. Try again in a moment.")) from None
		except frappe.PermissionError:
			raise
		except frappe.ValidationError:
			raise unreachable() from None
		if approve:
			return {"status": "approved", "resume": True}
		return {"status": "declined", "resume": False}

	def resume(self, user: str, thread_id: str, approval_id: str, progress) -> dict:
		_as_caller(user)
		sid = _session_id(thread_id)
		deadline = _deadline()
		if _now() >= deadline:
			return _not_ok(_("That waited too long to start. Ask again."))
		with _one_turn(user) as mine:
			if not mine:
				return _not_ok(_("Triton is still answering your last message. Wait for it, then ask again."))
			count_user_rate(RATE_BUCKET, RATE_LIMIT, RATE_WINDOW_S, user)
			return _turn(sid, CONTINUE, None, True, progress, deadline)


def _settings() -> dict:
	"""The widget's settings, or ``unreachable`` when they cannot be read."""
	try:
		return triton_chat.get_settings()
	except Exception:
		raise unreachable() from None


def _closed(detail) -> bool:
	"""Whether a 400 from confirm or cancel means "already decided, expired or gone"."""
	return not isinstance(detail, str) or bool(_CLOSED_DETAIL.match(detail.strip()))


def _pending_action(sid: int, action_id: str) -> dict | None:
	"""The action, as Triton lists it on a message of this conversation (``pending_actions``, with
	its ``live_status``), or None when this conversation never proposed it. An approval is decided
	only in the conversation that asked for it, as the widget's buttons are."""
	rows = _call("GET", f"/api/v1/assistant/sessions/{sid}/messages?limit={HISTORY_LIMIT}")
	for row in rows if isinstance(rows, list) else []:
		meta = row.get("ui_metadata") if isinstance(row, dict) else None
		for params in (meta.get("pending_actions") if isinstance(meta, dict) else None) or []:
			if isinstance(params, dict) and str(params.get("action_id") or "").strip() == action_id:
				return params
	return None


def _turn(sid: int, prompt: str, context: str | None, hidden: bool, progress, deadline: float) -> dict:
	"""Read one streamed Triton turn into a Kremio reply, reporting progress as it goes.

	The events the widget acts on (``triton_widget.js``, ``handleEvent``): ``text`` is the answer
	in pieces, ``tool_status`` and ``agent_spawn`` what Triton is doing, ``pending_action`` a write
	it asks to make, ``error`` a failure it reports, ``done`` the end (with the whole text when no
	piece came). The rest (thinking, sources, citations, charts) is not shown on the phone yet.

	Reading stops at ``deadline`` (:func:`_deadline`): what came so far is kept, the reply says the
	answer took too long, and the stream is closed, so the job gives its worker back. A read already
	waiting is bounded by the widget's own read timeout and, past that, by the job's hard stop.
	"""
	parts: list[str] = []
	approvals: list[dict] = []
	errors: list[str] = []
	model = None
	finished = late = False
	events = None
	try:
		events = triton_chat.stream_events(sid, prompt, context=context, hidden=hidden)
		for event in events:
			if not isinstance(event, dict):
				continue
			kind = event.get("type")
			if kind == "text":
				parts.append(str(event.get("content") or ""))
				progress(text="".join(parts)[:MAX_TEXT], note="")
			elif kind == "tool_status":
				progress(note=_clip(event.get("content"), MAX_NOTE))
			elif kind == "agent_spawn":
				label = event.get("label") or event.get("agent") or _("Agent")
				progress(note=_clip(f"{label} {_('working…')}", MAX_NOTE))
			elif kind == "pending_action":
				approval = _approval(event.get("params"))
				if (
					approval
					and len(approvals) < MAX_LIST
					and all(a["id"] != approval["id"] for a in approvals)
				):
					approvals.append(approval)
			elif kind == "error":
				if len(errors) < MAX_LIST:
					errors.append(_clip(event.get("content") or _("Triton reported an error."), 500))
			elif kind == "done":
				if not parts and isinstance(event.get("content"), str):
					parts.append(event["content"])
				usage = (
					(event.get("ui_metadata") or {}).get("usage")
					if isinstance(event.get("ui_metadata"), dict)
					else None
				)
				model = (usage or {}).get("model_name") or event.get("model")
				finished = True
				break
			if _now() >= deadline:
				late = True
				break
	except triton_chat.TritonHTTPError as e:
		if e.status_code == 404:
			raise not_found() from None
		raise unreachable() from None
	except requests.RequestException:
		raise unreachable() from None
	except frappe.PermissionError:
		raise
	except frappe.ValidationError:
		raise unreachable() from None
	finally:
		if events is not None:
			try:
				events.close()  # the stream's `with` exits: Triton's response is closed
			except Exception:
				pass
	if late:
		errors.append(_("The answer took too long and was cut off. Ask again to get the rest."))
	elif not finished and not errors:
		errors.append(_("The answer stopped before it was finished. Ask again to get the rest."))
	return {
		"ok": not errors,
		"text": "".join(parts)[:MAX_TEXT],
		"model": _clip(model, 140) or None,
		"notices": [],
		"errors": errors,
		"approvals": approvals,
	}

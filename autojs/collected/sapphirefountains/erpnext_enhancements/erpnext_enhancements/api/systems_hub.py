# Copyright (c) 2026, Sapphire Fountains and contributors
# For license information, please see license.txt

"""The Systems Hub's one endpoint (v1.938.0): ``get_hub``, GET, for every desk user.

The page is ``/desk/systems-hub`` (``integration_hub/page/systems_hub/``). It shows how the AI
tools, ERPNext and the other systems are coming along. Five sections, each read on its own so one
that fails costs its own panel and an Error Log, never the page:

* ``versions``: frappe, ERPNext and this app as ``tabInstalled Application`` records them, and when
  the last migrate rewrote that table (every migrate recreates its rows, so ``creation`` is the time
  of the last update).
* ``status``: a word per system from the Integrations Health checks (``api/integrations_health``,
  database reads only, no outbound call). System Managers also get the detail behind each word,
  the scheduler figures and the last 24 hours' Error Log titles.
* ``workstreams``: group Tasks on the systems tracker projects (``Product Feedback Settings``,
  ``erpnext_project`` and ``triton_project``) that someone has filed under an Area on the Task's
  Systems Hub section. Only those projects: tagging a customer project's group Task must not put
  its task names in front of every desk user. System Managers also get the tracker's active
  top-level group Tasks that are not filed yet, so the hub can be filled from the page.
* ``requests``: the Enhancement Requests sent through /feedback, with a stage worked out from the
  Tasks each one created.
* ``releases``: the headlines of the last five releases installed, from the ``CHANGELOG.md``
  beside the app.

Who sees what is decided in ``systems_hub_rules`` (module docstring). This module reads with
``frappe.get_all``/``frappe.db.sql``, so it shows staff what the hub is for whatever they may open
elsewhere; that is why the reads are narrowed to the tracker projects and the fields named here.

Indentation is tabs, per ``api/README.md``.
"""

from __future__ import annotations

import os
from collections.abc import Callable
from typing import Any

import frappe
from frappe import _
from frappe.utils import getdate, now_datetime, nowdate

from erpnext_enhancements import systems_hub_rules as rules

AREA_FIELD = "custom_systems_hub_area"
NOTE_FIELD = "custom_systems_hub_note"
HIDE_FIELD = "custom_systems_hub_hide_tasks"

ACTIVE_GROUP_STATUSES = ("Open", "Working", "Pending Review", "Overdue")

#: Requests read per load, newest first, and how many rows of everyone's the page lists. A viewer's
#: own requests inside that read are always listed.
REQUESTS_READ = 300
REQUESTS_LISTED = 30

#: Group Tasks listed under "Not on the hub yet", newest change first.
UNFILED_LIMIT = 60

#: (path, mtime, size, installed version) -> releases. The CHANGELOG is over 6 MB; it changes only
#: with a deploy, so one parse per file per worker is enough.
_RELEASE_CACHE: dict[str, Any] = {}


@frappe.whitelist(methods=["GET"])
def get_hub() -> dict[str, Any]:
	"""Everything the Systems Hub draws, shaped for the person asking."""
	user = frappe.session.user
	if user == "Guest" or frappe.db.get_value("User", user, "user_type") != "System User":
		frappe.throw(_("The Systems Hub is for staff."), frappe.PermissionError)

	roles = set(frappe.get_roles(user))
	system_manager = "System Manager" in roles
	today = getdate(nowdate())

	return {
		"generated_at": str(now_datetime()),
		"viewer": {"system_manager": system_manager},
		"versions": _safe("versions", _versions, {}),
		"status": _safe("status", lambda: _status(system_manager), {"rows": [], "failed": True}),
		"workstreams": _safe(
			"workstreams", lambda: _workstreams(system_manager, today), {"items": [], "failed": True}
		),
		"requests": _safe("requests", lambda: _requests(user, system_manager), {"rows": [], "failed": True}),
		"releases": _safe("releases", _releases, []),
	}


def _safe(section: str, fn: Callable[[], Any], fallback: Any) -> Any:
	"""One section, or its fallback and an Error Log. The traceback goes in as the message, never
	``get_traceback(with_context=True)``, which ``log_error`` uses by default and which carries the
	frame's locals. Deferred, because this is a GET and a GET's transaction is not committed."""
	try:
		return fn()
	except Exception:
		frappe.log_error(title=f"Systems Hub: {section}", message=frappe.get_traceback(), defer_insert=True)
		return fallback


# ------------------------------------------------------------------------------------- versions


def _versions() -> dict[str, Any]:
	rows = frappe.db.sql(
		"""
		select app_name, app_version, creation
		from `tabInstalled Application`
		where parent = %s
		""",
		("Installed Applications",),
		as_dict=True,
	)
	by_app = {row.app_name: row.app_version for row in rows}
	stamps = [row.creation for row in rows if row.creation]
	return {
		"frappe": by_app.get("frappe") or "",
		"erpnext": by_app.get("erpnext") or "",
		"app": by_app.get("erpnext_enhancements") or "",
		"updated_on": rules.iso(max(stamps)) if stamps else None,
	}


# --------------------------------------------------------------------------------------- status


def _status(system_manager: bool) -> dict[str, Any]:
	from erpnext_enhancements.api import integrations_health as health

	tiles: dict[str, dict[str, Any]] = {}
	for key, label, route, check in health._INTEGRATIONS:
		try:
			tiles[key] = check(key, label, route)
		except Exception:
			# Left out of `tiles`, so its row is dropped rather than shown as fine.
			frappe.log_error(
				title=f"Systems Hub: status check {key}", message=frappe.get_traceback(), defer_insert=True
			)

	scheduler = None
	try:
		scheduler = health._check_scheduler()
	except Exception:
		frappe.log_error(title="Systems Hub: scheduler", message=frappe.get_traceback(), defer_insert=True)

	rows = [*rules.status_rows(tiles), rules.scheduler_row(scheduler)]
	out: dict[str, Any] = {"rows": rows}
	if not system_manager:
		return out

	labels = {key: label for key, label, _route, _check in health._INTEGRATIONS}
	out["detail"] = [
		{
			"label": labels.get(key, key),
			"tone": rules.tone(tile.get("status")),
			"text": rules.tile_detail(tile),
		}
		for key, tile in tiles.items()
		if rules.tone(tile.get("status")) in ("warn", "danger")
	]
	if scheduler:
		out["scheduler"] = {
			"enabled": bool(scheduler.get("enabled")),
			"failed_24h": int(scheduler.get("failed_24h") or 0),
			"app_job_count": int(scheduler.get("app_job_count") or 0),
		}
	try:
		errors = health._check_errors()
		out["errors"] = {"total_24h": errors.get("total_24h") or 0, "top": (errors.get("top") or [])[:4]}
	except Exception:
		frappe.log_error(title="Systems Hub: errors", message=frappe.get_traceback(), defer_insert=True)
	return out


# ---------------------------------------------------------------------------------- workstreams


def _tracker_projects() -> list[str]:
	projects = []
	for field in ("erpnext_project", "triton_project"):
		value = frappe.db.get_single_value("Product Feedback Settings", field)
		if value and value not in projects:
			projects.append(value)
	return projects


def _workstreams(system_manager: bool, today) -> dict[str, Any]:
	# Before the migrate that adds the Task fields (a fresh database, ERPNext's own test bootstrap)
	# there is nothing to read; say so rather than fail.
	if not frappe.db.has_column("Task", AREA_FIELD):
		return {"items": [], "fields_missing": True}
	projects = _tracker_projects()
	if not projects:
		return {"items": [], "no_tracker": True}

	groups = frappe.db.sql(
		f"""
		select name, subject, status, project, completed_on, modified, creation,
			exp_start_date, act_start_date, lft, rgt,
			`{AREA_FIELD}` as area, `{NOTE_FIELD}` as note, `{HIDE_FIELD}` as hide_tasks
		from `tabTask`
		where is_group = 1 and project in %(projects)s and `{AREA_FIELD}` in %(areas)s
		order by lft
		""",
		{"projects": tuple(projects), "areas": rules.AREAS},
		as_dict=True,
	)
	groups = [group for group in groups if rules.on_the_hub(group, today)]
	tasks_by_group = _tasks_under([group.name for group in groups])

	items = [
		rules.build_workstream(group, tasks_by_group.get(group.name, []), can_see_hidden=system_manager)
		for group in groups
	]
	every_task = [task for group in groups for task in tasks_by_group.get(group.name, [])]
	out: dict[str, Any] = {
		"items": items,
		"finished_30_days": rules.finished_since(every_task, today),
	}
	if system_manager:
		out["unfiled"] = _unfiled(projects)
	return out


def _tasks_under(group_names: list[str]) -> dict[str, list[dict[str, Any]]]:
	"""The non-group Tasks inside each group, by the nested set: one query for all of them."""
	if not group_names:
		return {}
	rows = frappe.db.sql(
		"""
		select g.name as grp, t.name, t.subject, t.status, t.completed_on, t.exp_start_date
		from `tabTask` g
		join `tabTask` t on t.lft > g.lft and t.rgt < g.rgt
		where g.name in %(names)s and t.is_group = 0
		""",
		{"names": tuple(group_names)},
		as_dict=True,
	)
	out: dict[str, list[dict[str, Any]]] = {}
	for row in rows:
		out.setdefault(row.grp, []).append(row)
	return out


def _unfiled(projects: list[str]) -> dict[str, Any]:
	"""The tracker's active top-level group Tasks with no Area: what a System Manager can file."""
	rows = frappe.db.sql(
		f"""
		select name, subject, status, project
		from `tabTask`
		where is_group = 1 and project in %(projects)s
			and coalesce(`{AREA_FIELD}`, '') = ''
			and coalesce(parent_task, '') = ''
			and status in %(statuses)s
		order by modified desc
		""",
		{"projects": tuple(projects), "statuses": ACTIVE_GROUP_STATUSES},
		as_dict=True,
	)
	listed = rows[:UNFILED_LIMIT]
	tasks_by_group = _tasks_under([row.name for row in listed])
	return {
		"total": len(rows),
		"items": [
			{
				"name": row.name,
				"title": rules.one_line(row.subject, rules.TITLE_LIMIT),
				"state": rules.workstream_state(row.status),
				"project": row.project,
				"progress": rules.progress(task.status for task in tasks_by_group.get(row.name, [])),
			}
			for row in listed
		],
	}


# ------------------------------------------------------------------------------------- requests


def _reviewers() -> set[str]:
	rows = frappe.db.sql(
		"""
		select user from `tabProduct Feedback Reviewer`
		where parent = %s and parenttype = %s and coalesce(user, '') != ''
		""",
		("Product Feedback Settings", "Product Feedback Settings"),
	)
	return {row[0] for row in rows}


def _requests(user: str, system_manager: bool) -> dict[str, Any]:
	sees_senders = system_manager or user in _reviewers()
	reqs = frappe.get_all(
		"Enhancement Request",
		fields=[
			"name",
			"title",
			"request_type",
			"requested_by",
			"requested_at",
			"status",
			"owner",
			"creation",
		],
		order_by="creation desc",
		limit_page_length=REQUESTS_READ,
	)
	names = [req.name for req in reqs]
	tasks_by_request: dict[str, list[dict[str, Any]]] = {}
	if names:
		links = frappe.db.sql(
			"""
			select parent, created_task
			from `tabEnhancement Request Proposed Task`
			where parenttype = %(parenttype)s and parent in %(names)s and coalesce(created_task, '') != ''
			""",
			{"parenttype": "Enhancement Request", "names": tuple(names)},
			as_dict=True,
		)
		task_names = tuple({link.created_task for link in links})
		tasks = {}
		if task_names:
			tasks = {
				row.name: row
				for row in frappe.db.sql(
					"""
					select name, status, completed_on, modified
					from `tabTask` where name in %(names)s
					""",
					{"names": task_names},
					as_dict=True,
				)
			}
		for link in links:
			if link.created_task in tasks:
				tasks_by_request.setdefault(link.parent, []).append(tasks[link.created_task])

	senders: dict[str, str] = {}
	if sees_senders:
		users = list({req.requested_by or req.owner for req in reqs if (req.requested_by or req.owner)})
		if users:
			senders = {
				row.name: row.full_name or ""
				for row in frappe.get_all(
					"User", filters={"name": ["in", users]}, fields=["name", "full_name"], limit_page_length=0
				)
			}

	rows = []
	for req in reqs:
		own = user in (req.requested_by, req.owner)
		if not rules.request_visible(req.status, own):
			continue
		rows.append(
			rules.build_request(
				req,
				tasks_by_request.get(req.name, []),
				viewer=user,
				system_manager=system_manager,
				sees_senders=sees_senders,
				sender_name=senders.get(req.requested_by or req.owner, ""),
			)
		)

	listed = [row for index, row in enumerate(rows) if index < REQUESTS_LISTED or row["yours"]]
	return {
		"rows": listed,
		"total": len(rows),
		"counts": rules.request_counts(rows),
		"your_counts": rules.request_counts(row for row in rows if row["yours"]),
		"sees_senders": sees_senders,
	}


# ------------------------------------------------------------------------------------- releases


def _releases() -> list[dict[str, Any]]:
	from erpnext_enhancements.product_feedback.release_sync import installed_version

	path = os.path.join(os.path.dirname(frappe.get_app_path("erpnext_enhancements")), "CHANGELOG.md")
	try:
		stat = os.stat(path)
	except OSError:
		return []
	installed = installed_version()
	key = (path, stat.st_mtime, stat.st_size, installed)
	if _RELEASE_CACHE.get("key") != key:
		with open(path, encoding="utf-8") as handle:
			text = handle.read()
		_RELEASE_CACHE["key"] = key
		_RELEASE_CACHE["value"] = rules.releases(text, installed)
	return _RELEASE_CACHE["value"]

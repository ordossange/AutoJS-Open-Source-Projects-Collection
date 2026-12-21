"""Bench-free tests for the Systems Hub (v1.938.0): ``systems_hub_rules``, ``api/systems_hub`` and the
``systems-hub`` Desk page.

Stubs a minimal ``frappe`` in ``setUpModule``, the same pattern as ``test_supplier_turnaround``, and
a stand-in for ``api/integrations_health``, so the endpoint runs under plain unittest.

What is pinned:

* **The words and numbers**: a group Task's and a task's status as the hub says them; progress as
  Completed over the tasks not canceled, rounded down; a finished workstream shown for 90 days; a
  request's stage from the Tasks it created, Pending Review counting as shipped (what
  ``task_writer.mark_shipped`` sets); a status word per system, Package tracking the worse of its two.
* **Who sees what**: staff never get a hidden workstream's task names, the Integrations Health
  detail, the unfiled group Tasks, another person's request id or who sent it; System Managers get
  all of them; request reviewers get senders' names and nothing else extra.
* **The exposure guard**: group Tasks are read from the tracker projects in Product Feedback
  Settings only, and nothing at all before the Task fields exist.
* **Release headlines**: the bold lead-ins of Added (else Changed), code-only lead-ins skipped,
  Fixed counted, never a release above the installed version, run over the real CHANGELOG too.
* **Failure**: a section that raises costs its own panel and a deferred Error Log whose message is
  the traceback, never ``get_traceback(with_context=True)`` (which carries frame locals).
* **The wiring**: GET only and staff only; the page, its fields, the Operations Hub shortcut, the
  page search entry and this suite's CI step.

Run: python -m unittest erpnext_enhancements.tests.test_systems_hub -v
"""

import ast
import datetime
import json
import re
import sys
import types
import unittest
from pathlib import Path

REPO_ROOT = Path(__file__).resolve().parents[2]
if str(REPO_ROOT) not in sys.path:
	sys.path.insert(0, str(REPO_ROOT))

APP = REPO_ROOT / "erpnext_enhancements"
API = APP / "api" / "systems_hub.py"
PAGE = APP / "integration_hub" / "page" / "systems_hub"
FIXTURE = APP / "fixtures" / "custom_field.json"
WORKSPACE = APP / "enhancements_core" / "workspace" / "operations_hub" / "operations_hub.json"
PAGE_SEARCH = APP / "public" / "js" / "global_enhancements" / "page_search.js"
CHANGELOG = REPO_ROOT / "CHANGELOG.md"
CI = REPO_ROOT / ".github" / "workflows" / "ci-suites.yml"

D = datetime.date
TODAY = D(2026, 12, 20)
STATE = {}
rules = None
api = None
_saved_modules = {}
HEALTH = "erpnext_enhancements.api.integrations_health"


class _Dict(dict):
	__getattr__ = dict.get


def _reset(**kw):
	STATE.clear()
	STATE.update(
		user="staff@example.com",
		user_type="System User",
		roles=["Employee"],
		has_column=True,
		settings={"erpnext_project": "PRJ-T1", "triton_project": "PRJ-T2"},
		groups=[],
		children={},
		unfiled=[],
		reviewers=[],
		requests=[],
		links=[],
		tasks=[],
		users=[],
		installed=[
			("frappe", "16.63.2", "2026-12-18 10:00:00"),
			("erpnext", "16.62.0", "2026-12-18 10:00:00"),
			("erpnext_enhancements", "1.937.0", "2026-12-18 10:00:01"),
		],
		tiles={},
		scheduler={"status": "green", "enabled": True, "failed_24h": 0, "app_job_count": 40},
		errors={"status": "amber", "total_24h": 3, "top": [{"title": "Drive sync", "count": 3}]},
		raise_in=None,
		sql_calls=[],
		logged=[],
	)
	STATE.update(kw)


def _sql(query, params=None, as_dict=False):
	STATE["sql_calls"].append((query, params))
	q = " ".join(query.split())
	if STATE["raise_in"] and STATE["raise_in"] in q:
		raise RuntimeError("boom")
	if "tabInstalled Application" in q:
		if as_dict:
			return [_Dict(app_name=a, app_version=v, creation=c) for a, v, c in STATE["installed"]]
		return [(v,) for a, v, c in STATE["installed"] if a == params[0]]
	if "from `tabTask` g" in q:
		names = params["names"]
		return [_Dict(grp=g, **row) for g in names for row in STATE["children"].get(g, [])]
	if "`custom_systems_hub_area` in" in q:
		return [_Dict(row) for row in STATE["groups"] if row["project"] in params["projects"]]
	if "coalesce(`custom_systems_hub_area`" in q:
		return [_Dict(row) for row in STATE["unfiled"] if row["project"] in params["projects"]]
	if "tabProduct Feedback Reviewer" in q:
		return [(user,) for user in STATE["reviewers"]]
	if "tabEnhancement Request Proposed Task" in q:
		return [_Dict(row) for row in STATE["links"] if row["parent"] in params["names"]]
	if "select name, status, completed_on, modified from `tabTask`" in q:
		return [_Dict(row) for row in STATE["tasks"] if row["name"] in params["names"]]
	raise AssertionError(f"unexpected query: {q}")


def _get_all(doctype, filters=None, fields=None, order_by=None, limit_page_length=None, **kw):
	if doctype == "Enhancement Request":
		return [_Dict(row) for row in STATE["requests"]]
	if doctype == "User":
		wanted = set(filters["name"][1])
		return [_Dict(row) for row in STATE["users"] if row["name"] in wanted]
	raise AssertionError(doctype)


def _install_frappe_stub():
	frappe = types.ModuleType("frappe")

	class PermissionError(Exception):
		pass

	def throw(message, exc=Exception):
		raise exc(message)

	def whitelist(methods=None, **kw):
		def wrap(fn):
			fn._methods = methods
			return fn

		return wrap

	def has_column(doctype, column):
		assert not doctype.startswith("tab"), "has_column takes a DocType"
		return STATE["has_column"]

	def log_error(
		title=None, message=None, reference_doctype=None, reference_name=None, *, defer_insert=False
	):
		STATE["logged"].append({"title": title, "message": message, "defer_insert": defer_insert})

	class _Session:
		@property
		def user(self):
			return STATE["user"]

	frappe.session = _Session()
	frappe.db = types.SimpleNamespace(
		sql=_sql,
		has_column=has_column,
		get_value=lambda doctype, name, field: STATE["user_type"] if doctype == "User" else None,
		get_single_value=lambda doctype, field: STATE["settings"].get(field),
	)
	frappe.get_roles = lambda user=None: list(STATE["roles"])
	frappe.get_all = _get_all
	frappe.PermissionError = PermissionError
	frappe.throw = throw
	frappe.whitelist = whitelist
	frappe.log_error = log_error
	frappe.get_traceback = lambda with_context=False: "TRACEBACK-WITH-LOCALS" if with_context else "traceback"
	frappe.get_app_path = lambda app, *parts: str(APP)
	frappe._ = lambda text: text
	frappe._dict = _Dict
	utils = types.ModuleType("frappe.utils")
	utils.getdate = lambda value=None: D.fromisoformat(str(value)[:10]) if value else TODAY
	utils.nowdate = lambda: TODAY.isoformat()
	utils.now_datetime = lambda: datetime.datetime(2026, 12, 20, 9, 12)
	frappe.utils = utils
	sys.modules["frappe"] = frappe
	sys.modules["frappe.utils"] = utils

	health = types.ModuleType(HEALTH)

	def check(key, label, route):
		tile = STATE["tiles"].get(key)
		if tile == "raise":
			raise RuntimeError("settings unreadable")
		if tile is None:
			return {
				"key": key,
				"label": label,
				"status": "green",
				"configured": True,
				"headline": "Fine",
				"notes": [],
			}
		return dict({"key": key, "label": label}, **tile)

	health._INTEGRATIONS = [
		(key, key.title(), f"/desk/{key}", check)
		for key in ("quickbooks", "drive", "triton", "gemini", "ga4", "miradore", "action1", "fedex", "ups")
	]
	health._check_scheduler = lambda: STATE["scheduler"]
	health._check_errors = lambda: STATE["errors"]
	sys.modules[HEALTH] = health


def setUpModule():
	global rules, api
	for name in ("frappe", "frappe.utils", HEALTH):
		_saved_modules[name] = sys.modules.get(name)
	_install_frappe_stub()
	for name in (
		"erpnext_enhancements.systems_hub_rules",
		"erpnext_enhancements.api.systems_hub",
		"erpnext_enhancements.product_feedback.release_sync",
	):
		sys.modules.pop(name, None)
	from erpnext_enhancements import systems_hub_rules as rules_mod
	from erpnext_enhancements.api import systems_hub as api_mod

	rules, api = rules_mod, api_mod


def tearDownModule():
	for name, module in _saved_modules.items():
		if module is None:
			sys.modules.pop(name, None)
		else:
			sys.modules[name] = module


def _group(name="TASK-G1", area="ERPNext", status="Working", hide=0, note="", project="PRJ-T1", **kw):
	row = {
		"name": name,
		"subject": f"Workstream {name}",
		"status": status,
		"project": project,
		"completed_on": None,
		"modified": "2026-12-19 10:00:00",
		"creation": "2026-11-01 10:00:00",
		"exp_start_date": "2026-11-30",
		"act_start_date": None,
		"lft": 1,
		"rgt": 10,
		"area": area,
		"note": note,
		"hide_tasks": hide,
	}
	row.update(kw)
	return row


def _task(name, status, completed_on=None, subject=None, exp_start_date=None):
	return {
		"name": name,
		"subject": subject or f"Task {name}",
		"status": status,
		"completed_on": completed_on,
		"exp_start_date": exp_start_date,
	}


# ------------------------------------------------------------------------------------- the rules


class States(unittest.TestCase):
	def test_group_states(self):
		self.assertEqual(rules.workstream_state("Open"), "in_progress")
		self.assertEqual(rules.workstream_state("Working"), "in_progress")
		self.assertEqual(rules.workstream_state("Overdue"), "in_progress")
		self.assertEqual(rules.workstream_state("Pending Review"), "in_review")
		self.assertEqual(rules.workstream_state("Completed"), "done")
		for status in ("Canceled", "Cancelled", "Template", "", None):
			self.assertIsNone(rules.workstream_state(status))

	def test_task_states(self):
		self.assertEqual(rules.task_state("Working"), "in_progress")
		self.assertEqual(rules.task_state("Pending Review"), "in_review")
		self.assertEqual(rules.task_state("Open"), "not_started")
		self.assertEqual(rules.task_state("Overdue"), "not_started")
		self.assertEqual(rules.task_state("Completed"), "done")
		self.assertIsNone(rules.task_state("Canceled"))


class Progress(unittest.TestCase):
	def test_canceled_left_out_of_both(self):
		p = rules.progress(["Completed", "Completed", "Working", "Open", "Canceled", "Cancelled"])
		self.assertEqual(p, {"done": 2, "total": 4, "canceled": 2, "percent": 50})

	def test_rounded_down_so_100_means_all(self):
		statuses = ["Completed"] * 199 + ["Open"]
		self.assertEqual(rules.progress(statuses)["percent"], 99)
		self.assertEqual(rules.progress(["Completed"])["percent"], 100)

	def test_nothing_under_it(self):
		self.assertEqual(rules.progress([]), {"done": 0, "total": 0, "canceled": 0, "percent": 0})


class OnTheHub(unittest.TestCase):
	def test_active_with_an_area(self):
		self.assertTrue(rules.on_the_hub(_group(), TODAY))

	def test_needs_a_known_area(self):
		self.assertFalse(rules.on_the_hub(_group(area=""), TODAY))
		self.assertFalse(rules.on_the_hub(_group(area="Finance"), TODAY))

	def test_canceled_never(self):
		self.assertFalse(rules.on_the_hub(_group(status="Canceled"), TODAY))

	def test_done_for_90_days(self):
		self.assertTrue(rules.on_the_hub(_group(status="Completed", completed_on="2026-09-21"), TODAY))
		self.assertFalse(rules.on_the_hub(_group(status="Completed", completed_on="2026-09-20"), TODAY))

	def test_done_without_a_date_falls_back_to_last_change(self):
		self.assertTrue(rules.on_the_hub(_group(status="Completed", modified="2026-12-01 08:00:00"), TODAY))
		self.assertFalse(rules.on_the_hub(_group(status="Completed", modified="2026-01-01 08:00:00"), TODAY))


class Workstream(unittest.TestCase):
	TASKS = [
		_task("T1", "Completed", "2026-12-08"),
		_task("T2", "Completed", "2026-12-17"),
		_task("T3", "Completed", "2026-12-12"),
		_task("T4", "Completed", "2026-11-01"),
		_task("T5", "Open", exp_start_date="2026-12-01"),
		_task("T6", "Pending Review"),
		_task("T7", "Working"),
		_task("T8", "Canceled"),
	]

	def test_shape_and_order(self):
		w = rules.build_workstream(
			_group(note="  First   space <b>goes</b> live. "), self.TASKS, can_see_hidden=False
		)
		self.assertEqual(w["state"], "in_progress")
		self.assertEqual(w["progress"], {"done": 4, "total": 7, "canceled": 1, "percent": 57})
		self.assertEqual([t["on"] for t in w["recent"]], ["2026-12-17", "2026-12-12", "2026-12-08"])
		self.assertEqual([t["state"] for t in w["next"]], ["in_progress", "in_review", "not_started"])
		self.assertEqual(w["last_finished_on"], "2026-12-17")
		self.assertEqual(w["started_on"], "2026-11-30")
		self.assertEqual(w["note"], "First space goes live.")
		self.assertIsNone(w["done_on"])

	def test_hidden_names_never_reach_staff(self):
		w = rules.build_workstream(_group(hide=1), self.TASKS, can_see_hidden=False)
		self.assertTrue(w["names_hidden"])
		self.assertEqual(w["recent"], [])
		self.assertEqual(w["next"], [])
		self.assertNotIn("Task T2", json.dumps(w))
		self.assertEqual(w["progress"]["done"], 4)

	def test_hidden_names_reach_system_managers(self):
		w = rules.build_workstream(_group(hide=1), self.TASKS, can_see_hidden=True)
		self.assertTrue(w["names_hidden"])
		self.assertEqual(len(w["recent"]), 3)

	def test_done_date(self):
		w = rules.build_workstream(
			_group(status="Completed", completed_on="2026-12-09"), [], can_see_hidden=False
		)
		self.assertEqual((w["state"], w["done_on"]), ("done", "2026-12-09"))

	def test_finished_since_counts_each_task_once(self):
		tasks = [
			_task("A", "Completed", "2026-12-19"),
			_task("A", "Completed", "2026-12-19"),
			_task("B", "Completed", "2026-11-20"),
			_task("C", "Completed", "2026-11-19"),
			_task("D", "Working"),
		]
		self.assertEqual(rules.finished_since(tasks, TODAY), 2)


class RequestStage(unittest.TestCase):
	def test_before_tasks(self):
		for status in ("Submitted", "Approved", "Breakdown Ready", "Breakdown Failed"):
			self.assertEqual(rules.request_stage(status, []), ("received", None))
		self.assertEqual(rules.request_stage("Rejected", []), ("not_planned", None))
		self.assertEqual(rules.request_stage("Duplicate", []), ("duplicate", None))

	def test_from_its_tasks(self):
		stage = rules.request_stage
		self.assertEqual(stage("Tasks Created", [{"status": "Open"}]), ("planned", None))
		self.assertEqual(
			stage("Tasks Created", [{"status": "Open"}, {"status": "Working"}]), ("in_progress", None)
		)
		self.assertEqual(
			stage("Tasks Created", [{"status": "Open"}, {"status": "Completed"}]), ("in_progress", None)
		)
		self.assertEqual(
			stage(
				"Tasks Created",
				[{"status": "Completed", "completed_on": "2026-12-09"}, {"status": "Canceled"}],
			),
			("shipped", "2026-12-09"),
		)

	def test_pending_review_is_what_a_release_sets(self):
		tasks = [
			{"status": "Pending Review", "modified": "2026-12-18 09:00:00"},
			{"status": "Completed", "completed_on": "2026-12-11"},
		]
		self.assertEqual(rules.request_stage("Tasks Created", tasks), ("shipped", "2026-12-18"))

	def test_every_task_canceled_reads_planned(self):
		self.assertEqual(rules.request_stage("Tasks Created", [{"status": "Cancelled"}]), ("planned", None))

	def test_rejected_and_duplicates_only_to_their_sender(self):
		self.assertFalse(rules.request_visible("Rejected", False))
		self.assertTrue(rules.request_visible("Rejected", True))
		self.assertFalse(rules.request_visible("Duplicate", False))
		self.assertTrue(rules.request_visible("Submitted", False))

	def test_short_name(self):
		self.assertEqual(rules.short_name("Pat  Quinn Example"), "Pat E.")
		self.assertEqual(rules.short_name("Pat"), "Pat")
		self.assertEqual(rules.short_name(""), "")


class RequestRow(unittest.TestCase):
	REQ = {
		"name": "ER-2026-00001",
		"title": "Bulk-move <i>items</i>",
		"request_type": "Feature",
		"requested_by": "other@example.com",
		"owner": "other@example.com",
		"requested_at": "2026-12-16 08:00:00",
		"status": "Submitted",
	}

	def test_staff_see_title_and_stage_only(self):
		row = rules.build_request(
			self.REQ,
			[],
			viewer="me@example.com",
			system_manager=False,
			sees_senders=False,
			sender_name="Pat Example",
		)
		self.assertEqual(row["title"], "Bulk-move items")
		self.assertNotIn("name", row)
		self.assertNotIn("sent_by", row)
		self.assertFalse(row["yours"])

	def test_your_own_carries_its_link(self):
		row = rules.build_request(
			self.REQ,
			[],
			viewer="other@example.com",
			system_manager=False,
			sees_senders=True,
			sender_name="Pat Example",
		)
		self.assertTrue(row["yours"])
		self.assertEqual(row["name"], "ER-2026-00001")
		self.assertNotIn("sent_by", row)

	def test_managers_see_the_sender(self):
		row = rules.build_request(
			self.REQ,
			[],
			viewer="sm@example.com",
			system_manager=True,
			sees_senders=True,
			sender_name="Pat Example",
		)
		self.assertEqual((row["name"], row["sent_by"]), ("ER-2026-00001", "Pat E."))


class Headlines(unittest.TestCase):
	SECTION = "\n".join(
		[
			"Intro paragraph that is never a headline.",
			"",
			"### Added",
			"- **Add item here** on the Bin Manager.",
			"- **`manager_boot` returns `can_receive`** (code, skipped).",
			"- **`api/email_editor.py`**: also code.",
			"- **The `email-editor` Desk page** (keeps its name).",
			"- **Add item here** again, kept once.",
			"- **A [linked](https://example.com) feature:** with a colon.",
			"",
			"```",
			"- **Inside a fence** never counts.",
			"```",
			"",
			"### Changed",
			"- **Something changed** that is not needed.",
			"",
			"### Fixed",
			"- **A fix.**",
			"- Another fix.",
			"  - a sub-bullet, not counted",
			"",
			"### Security",
			"- **A weakness** never quoted.",
		]
	)

	def test_added_lead_ins(self):
		out = rules.headlines(self.SECTION, limit=5)
		self.assertEqual(
			out["headlines"], ["Add item here", "The email-editor Desk page", "A linked feature"]
		)
		self.assertEqual(out["fixes"], 2)

	def test_limit(self):
		self.assertEqual(len(rules.headlines(self.SECTION)["headlines"]), 3)
		self.assertEqual(rules.headlines(self.SECTION, limit=1)["headlines"], ["Add item here"])

	def test_changed_when_nothing_was_added(self):
		section = (
			"### Changed\n- **The Finance Team can open the Bank Reconciliation Tool**\n### Fixed\n- **x**\n"
		)
		self.assertEqual(
			rules.headlines(section),
			{"headlines": ["The Finance Team can open the Bank Reconciliation Tool"], "fixes": 1},
		)

	def test_security_and_fences_never(self):
		out = json.dumps(rules.headlines(self.SECTION, limit=10))
		self.assertNotIn("weakness", out)
		self.assertNotIn("fence", out)
		self.assertNotIn("Something changed", out)


class Releases(unittest.TestCase):
	TEXT = "\n".join(
		[
			"# Changelog",
			"## [Unreleased]",
			"### Added",
			"- **Not released**",
			"## [1.10.0] - 2026-12-20",
			"### Added",
			"- **Ten**",
			"## [1.9.1] - 2026-12-19",
			"### Fixed",
			"- **A fix**",
			"## [1.9.0] - 2026-12-18",
			"### Added",
			"- **Nine**",
		]
	)

	def test_ceiling_compares_as_numbers(self):
		out = rules.releases(self.TEXT, "1.9.1")
		self.assertEqual([r["version"] for r in out], ["1.9.1", "1.9.0"])
		out = rules.releases(self.TEXT, "1.10.0")
		self.assertEqual(
			out[0], {"version": "1.10.0", "date": "2026-12-20", "headlines": ["Ten"], "fixes": 0}
		)

	def test_unreleased_is_never_a_release(self):
		self.assertNotIn("Not released", json.dumps(rules.releases(self.TEXT, "")))

	def test_unknown_installed_holds_nothing_back(self):
		self.assertEqual(len(rules.releases(self.TEXT, "")), 3)

	def test_limit(self):
		self.assertEqual(len(rules.releases(self.TEXT, "", limit=2)), 2)

	def test_the_real_changelog(self):
		text = CHANGELOG.read_text(encoding="utf-8")
		version = re.search(
			r'__version__ = "([^"]+)"', (APP / "__init__.py").read_text(encoding="utf-8")
		).group(1)
		out = rules.releases(text, version)
		self.assertEqual(len(out), rules.RELEASE_LIMIT)
		self.assertEqual(out[0]["version"], version)
		for release in out:
			self.assertRegex(release["date"], r"^\d{4}-\d{2}-\d{2}$")
			for line in release["headlines"]:
				self.assertNotIn("`", line)
				self.assertNotIn("**", line)
				self.assertLessEqual(len(line), rules.HEADLINE_LIMIT)
		# v1.938.0 names the hub in plain words, so it is the first thing staff read about it. Read
		# that release by number (the installed-version ceiling puts it first), not as the newest
		# one: every later release would fail an assertion on out[0] (v1.939.0).
		hub = rules.releases(text, "1.938.0", limit=1)[0]
		self.assertEqual(hub["version"], "1.938.0")
		self.assertIn("The Systems Hub", hub["headlines"][0])


class Status(unittest.TestCase):
	def test_words(self):
		self.assertEqual(rules.status_word("good", True), "Working")
		self.assertEqual(rules.status_word("warn", True), "Needs a look")
		self.assertEqual(rules.status_word("danger", True), "Down")
		self.assertEqual(rules.status_word("neutral", False), "Not set up")
		self.assertEqual(rules.status_word("neutral", True), "No recent check")

	def test_rows(self):
		tiles = {
			"quickbooks": {"status": "green", "configured": True},
			"drive": {"status": "amber", "configured": True},
			"triton": {"status": "neutral", "configured": False},
			"fedex": {"status": "green", "configured": True},
			"ups": {"status": "red", "configured": True},
			"miradore": {"status": "red", "configured": True},
		}
		rows = {r["key"]: r for r in rules.status_rows(tiles)}
		self.assertEqual(rows["quickbooks"]["word"], "Working")
		self.assertEqual(rows["drive"]["tone"], "warn")
		self.assertEqual(rows["phone"]["word"], "Not set up")
		self.assertEqual(rows["packages"]["tone"], "danger")
		self.assertNotIn("ai_drafting", rows, "a check that is missing is left out, not shown as fine")
		self.assertNotIn("miradore", json.dumps(rows), "device management is not shown to staff")

	def test_an_unconfigured_carrier_does_not_hide_a_working_one(self):
		tone, configured = rules.combine(
			[{"status": "neutral", "configured": False}, {"status": "green", "configured": True}]
		)
		self.assertEqual((tone, configured), ("good", True))

	def test_scheduler(self):
		self.assertEqual(rules.scheduler_row({"enabled": False})["word"], "Down")
		self.assertEqual(rules.scheduler_row({"enabled": True, "failed_24h": 2})["word"], "Needs a look")
		self.assertEqual(rules.scheduler_row({"enabled": True, "failed_24h": 0})["word"], "Working")
		self.assertEqual(rules.scheduler_row(None)["tone"], "neutral")

	def test_tile_detail(self):
		self.assertEqual(
			rules.tile_detail({"headline": "3 failed calls", "notes": ["Key present."]}),
			"3 failed calls. Key present.",
		)


class SmallHelpers(unittest.TestCase):
	def test_as_date(self):
		self.assertEqual(rules.as_date("2026-12-18 09:12:00"), D(2026, 12, 18))
		self.assertEqual(rules.as_date(datetime.datetime(2026, 12, 18, 9)), D(2026, 12, 18))
		self.assertIsNone(rules.as_date("not a date"))
		self.assertIsNone(rules.as_date(None))

	def test_one_line(self):
		self.assertEqual(rules.one_line("<p>a\n\n b</p>", 140), "a b")
		self.assertEqual(rules.one_line("x" * 200, 10), "x" * 9 + "…")


# ---------------------------------------------------------------------------------- the endpoint


def _hub_data(**kw):
	_reset(**kw)
	STATE["groups"] = [
		_group("TASK-G1", area="AI"),
		_group("TASK-G2", area="ERPNext", hide=1, lft=20, rgt=30),
		_group("TASK-G3", area="Other systems", status="Canceled", lft=40, rgt=50),
		_group("TASK-GX", area="AI", project="PRJ-CUSTOMER", lft=60, rgt=70),
	]
	STATE["children"] = {
		"TASK-G1": [_task("A1", "Completed", "2026-12-18", subject="Public task"), _task("A2", "Open")],
		"TASK-G2": [
			_task("B1", "Completed", "2026-12-19", subject="Secret task"),
			_task("B2", "Working", subject="Secret next"),
		],
	}
	STATE["unfiled"] = [{"name": "TASK-U1", "subject": "Not filed", "status": "Working", "project": "PRJ-T1"}]
	STATE["requests"] = [
		{
			"name": "ER-1",
			"title": "Mine",
			"request_type": "Bug",
			"requested_by": STATE["user"],
			"owner": STATE["user"],
			"requested_at": "2026-12-04",
			"status": "Tasks Created",
			"creation": "2026-12-04",
		},
		{
			"name": "ER-2",
			"title": "Theirs",
			"request_type": "Feature",
			"requested_by": "other@example.com",
			"owner": "other@example.com",
			"requested_at": "2026-12-10",
			"status": "Submitted",
			"creation": "2026-12-10",
		},
		{
			"name": "ER-3",
			"title": "Rejected one",
			"request_type": "Feature",
			"requested_by": "other@example.com",
			"owner": "other@example.com",
			"requested_at": "2026-12-11",
			"status": "Rejected",
			"creation": "2026-12-11",
		},
	]
	STATE["links"] = [{"parent": "ER-1", "created_task": "TASK-R1"}]
	STATE["tasks"] = [
		{"name": "TASK-R1", "status": "Completed", "completed_on": "2026-12-09", "modified": "2026-12-09"}
	]
	STATE["users"] = [
		{"name": "other@example.com", "full_name": "Robin Example"},
		{"name": STATE["user"], "full_name": "Pat Example"},
	]
	STATE["tiles"] = {
		"drive": {"status": "red", "configured": True, "headline": "Sync failing", "notes": ["5 failures"]}
	}


class Endpoint(unittest.TestCase):
	def test_get_only(self):
		self.assertEqual(api.get_hub._methods, ["GET"])

	def test_staff_only(self):
		frappe = sys.modules["frappe"]
		_reset(user="Guest")
		with self.assertRaises(frappe.PermissionError):
			api.get_hub()
		_reset(user_type="Website User")
		with self.assertRaises(frappe.PermissionError):
			api.get_hub()
		self.assertEqual(STATE["sql_calls"], [])

	def test_staff_reply(self):
		_hub_data()
		out = api.get_hub()
		self.assertFalse(out["viewer"]["system_manager"])
		self.assertEqual(
			out["versions"],
			{"frappe": "16.63.2", "erpnext": "16.62.0", "app": "1.937.0", "updated_on": "2026-12-18"},
		)
		self.assertEqual(set(out["status"]), {"rows"})
		rows = {r["key"]: r for r in out["status"]["rows"]}
		self.assertEqual(rows["drive"]["word"], "Down")
		self.assertEqual(rows["jobs"]["word"], "Working")
		ws = out["workstreams"]
		self.assertNotIn("unfiled", ws)
		self.assertEqual([w["name"] for w in ws["items"]], ["TASK-G1", "TASK-G2"])
		self.assertEqual(ws["finished_30_days"], 2)
		text = json.dumps(out)
		self.assertIn("Public task", text)
		self.assertNotIn("Secret", text)
		self.assertNotIn("Sync failing", text)
		self.assertNotIn("Drive sync", text)
		req = {r["title"]: r for r in out["requests"]["rows"]}
		self.assertEqual(set(req), {"Mine", "Theirs"})
		self.assertEqual(
			(req["Mine"]["name"], req["Mine"]["stage"], req["Mine"]["stage_on"]),
			("ER-1", "shipped", "2026-12-09"),
		)
		self.assertNotIn("name", req["Theirs"])
		self.assertNotIn("sent_by", req["Theirs"])
		self.assertNotIn("Robin", text)
		self.assertEqual(out["requests"]["your_counts"], {"shipped": 1})

	def test_system_manager_reply(self):
		_hub_data(user="sm@example.com", roles=["System Manager"])
		out = api.get_hub()
		self.assertTrue(out["viewer"]["system_manager"])
		self.assertEqual(
			out["status"]["detail"],
			[{"label": "Drive", "tone": "danger", "text": "Sync failing. 5 failures."}],
		)
		self.assertEqual(out["status"]["errors"]["total_24h"], 3)
		self.assertEqual(out["status"]["scheduler"], {"enabled": True, "failed_24h": 0, "app_job_count": 40})
		self.assertEqual(out["workstreams"]["unfiled"]["items"][0]["name"], "TASK-U1")
		self.assertIn("Secret task", json.dumps(out))
		req = {r["title"]: r for r in out["requests"]["rows"]}
		self.assertNotIn("Rejected one", req)
		self.assertEqual((req["Theirs"]["name"], req["Theirs"]["sent_by"]), ("ER-2", "Robin E."))

	def test_a_reviewer_sees_senders_and_nothing_else(self):
		_hub_data(reviewers=["staff@example.com"])
		out = api.get_hub()
		req = {r["title"]: r for r in out["requests"]["rows"]}
		self.assertEqual(req["Theirs"]["sent_by"], "Robin E.")
		self.assertNotIn("name", req["Theirs"])
		self.assertNotIn("Secret", json.dumps(out))

	def test_only_the_tracker_projects_are_read(self):
		_hub_data()
		out = api.get_hub()
		self.assertNotIn("TASK-GX", json.dumps(out))
		params = [p for q, p in STATE["sql_calls"] if "`custom_systems_hub_area` in" in q]
		self.assertEqual(params[0]["projects"], ("PRJ-T1", "PRJ-T2"))

	def test_no_tracker_reads_no_task(self):
		_hub_data(settings={})
		self.assertTrue(api.get_hub()["workstreams"]["no_tracker"])
		self.assertFalse(
			[
				q
				for q, p in STATE["sql_calls"]
				if "tabTask" in q and "Proposed" not in q and "select name, status" not in q
			]
		)

	def test_before_the_fields_exist(self):
		_hub_data(has_column=False)
		self.assertTrue(api.get_hub()["workstreams"]["fields_missing"])
		self.assertFalse([q for q, p in STATE["sql_calls"] if "custom_systems_hub_area" in q])

	def test_a_failing_section_costs_only_its_panel(self):
		_hub_data(raise_in="custom_systems_hub_area` in")
		out = api.get_hub()
		self.assertTrue(out["workstreams"]["failed"])
		self.assertTrue(out["status"]["rows"])
		self.assertTrue(out["requests"]["rows"])
		log = STATE["logged"][-1]
		self.assertEqual(log["title"], "Systems Hub: workstreams")
		self.assertTrue(log["defer_insert"])
		self.assertEqual(log["message"], "traceback")

	def test_a_failing_check_drops_its_row(self):
		_hub_data()
		STATE["tiles"]["quickbooks"] = "raise"
		rows = {r["key"] for r in api.get_hub()["status"]["rows"]}
		self.assertNotIn("quickbooks", rows)
		self.assertIn("drive", rows)
		self.assertTrue(STATE["logged"][0]["defer_insert"])

	def test_releases_stop_at_the_installed_version(self):
		version = re.search(
			r'__version__ = "([^"]+)"', (APP / "__init__.py").read_text(encoding="utf-8")
		).group(1)
		api._RELEASE_CACHE.clear()
		_reset(installed=[("erpnext_enhancements", "1.937.0", "2026-12-18")])
		self.assertEqual(api.get_hub()["releases"][0]["version"], "1.937.0")
		_reset(installed=[("erpnext_enhancements", version, "2026-12-20")])
		self.assertEqual(api.get_hub()["releases"][0]["version"], version)

	def test_logs_never_carry_frame_locals(self):
		source = API.read_text(encoding="utf-8")
		self.assertNotIn("with_context", source.replace("get_traceback(with_context=True)``", ""))
		self.assertEqual(source.count("frappe.log_error("), source.count("defer_insert=True"))

	def test_indented_with_tabs(self):
		for path in (API, APP / "systems_hub_rules.py"):
			lines = [
				line for line in path.read_text(encoding="utf-8").splitlines() if line[:1] in (" ", "\t")
			]
			self.assertFalse([line for line in lines if line.startswith("    ")], path.name)


# ------------------------------------------------------------------------------------ the wiring


class Page(unittest.TestCase):
	def test_page_is_for_every_desk_user(self):
		meta = json.loads((PAGE / "systems_hub.json").read_text(encoding="utf-8"))
		self.assertEqual(
			(meta["name"], meta["page_name"], meta["module"]),
			("systems-hub", "systems-hub", "Integration Hub"),
		)
		self.assertEqual(meta["roles"], [])
		self.assertTrue((PAGE / "__init__.py").exists())

	def test_no_doctype_page_or_workspace_shares_its_name(self):
		for path in APP.glob("*/doctype/*/*.json"):
			if path.stem == path.parent.name:
				self.assertNotEqual(json.loads(path.read_text(encoding="utf-8")).get("name"), "Systems Hub")
		for path in APP.glob("*/workspace/*/*.json"):
			self.assertNotIn(
				json.loads(path.read_text(encoding="utf-8")).get("name"), ("Systems Hub", "systems-hub")
			)

	def test_script_reads_by_get_and_writes_no_history(self):
		js = (PAGE / "systems_hub.js").read_text(encoding="utf-8")
		self.assertIn('"erpnext_enhancements.api.systems_hub.get_hub"', js)
		self.assertIn('{ quiet: true, method: "GET" }', js)
		for banned in (
			"history.pushState",
			"history.replaceState",
			"popstate",
			"frappe.db.set_value",
			"frappe.xcall",
		):
			self.assertNotIn(banned, js)

	def test_every_server_string_is_escaped(self):
		"""Each ${x.<field>} that is text the server sent goes through sf.esc or sf.chip."""
		js = (PAGE / "systems_hub.js").read_text(encoding="utf-8")
		for field in ("title", "subject", "note", "label", "text", "sent_by"):
			for match in re.finditer(r"\$\{([^}]*\." + field + r")\}", js):
				self.fail(f"unescaped ${{{match.group(1)}}}")


class Fields(unittest.TestCase):
	def setUp(self):
		data = json.loads(FIXTURE.read_text(encoding="utf-8"))
		self.fields = {
			r["fieldname"]: r for r in data if r["dt"] == "Task" and "systems_hub" in r["fieldname"]
		}

	def test_the_four_fields(self):
		f = self.fields
		self.assertEqual(
			[(n, f[n]["fieldtype"], f[n]["insert_after"]) for n in sorted(f, key=lambda n: list(f).index(n))],
			[
				("custom_systems_hub_section", "Section Break", "completed_on"),
				("custom_systems_hub_area", "Select", "custom_systems_hub_section"),
				("custom_systems_hub_note", "Data", "custom_systems_hub_area"),
				("custom_systems_hub_hide_tasks", "Check", "custom_systems_hub_note"),
			],
		)
		self.assertEqual(f["custom_systems_hub_section"]["depends_on"], "eval:doc.is_group")
		self.assertEqual(f["custom_systems_hub_area"]["options"].split("\n"), ["", *rules.AREAS])
		self.assertEqual(f["custom_systems_hub_note"]["length"], rules.NOTE_LIMIT)
		for record in f.values():
			self.assertEqual(record["name"], "Task-" + record["fieldname"])
			self.assertEqual(record["is_system_generated"], 0)
			self.assertEqual(record["permlevel"], 0)

	def test_the_endpoint_reads_these_fields(self):
		self.assertEqual(
			{api.AREA_FIELD, api.NOTE_FIELD, api.HIDE_FIELD} | {"custom_systems_hub_section"},
			set(self.fields),
		)


class Wiring(unittest.TestCase):
	def test_operations_hub_shortcut(self):
		ws = json.loads(WORKSPACE.read_text(encoding="utf-8"))
		shortcut = [s for s in ws["shortcuts"] if s["label"] == "Systems Hub"]
		self.assertEqual(shortcut, [{"label": "Systems Hub", "type": "URL", "url": "/desk/systems-hub"}])
		blocks = [b for b in json.loads(ws["content"]) if b["data"].get("shortcut_name") == "Systems Hub"]
		self.assertEqual(len(blocks), 1)

	def test_page_search_lists_it(self):
		self.assertIn('{ page: "systems-hub", aliases: [', PAGE_SEARCH.read_text(encoding="utf-8"))

	def test_ci_runs_this_suite(self):
		self.assertIn(
			"python -m unittest erpnext_enhancements.tests.test_systems_hub", CI.read_text(encoding="utf-8")
		)

	def test_endpoint_decorator(self):
		tree = ast.parse(API.read_text(encoding="utf-8"))
		fn = next(n for n in tree.body if isinstance(n, ast.FunctionDef) and n.name == "get_hub")
		self.assertEqual(ast.unparse(fn.decorator_list[0]), "frappe.whitelist(methods=['GET'])")


if __name__ == "__main__":
	unittest.main()

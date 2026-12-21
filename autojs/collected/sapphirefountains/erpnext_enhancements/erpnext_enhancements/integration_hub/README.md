# `integration_hub/` — integration health and web analytics

The desk surfaces for "are our integrations working?" and "how is the website doing?". Moved
here out of `enhancements_core` in v1.39.0 (`move_analytics_to_integrations`).

Nearly all of the logic lives in `api/integrations_health.py` and `api/analytics.py`; this
module is the desk pages, the settings doctype, and the workspace.

## Contents

| Path | Purpose |
|---|---|
| `page/integrations_health/` | Health snapshot of every external integration |
| `page/systems_hub/` | The Systems Hub (v1.938.0): how the AI tools, ERPNext and the other systems are coming along, for every desk user |
| `page/ga4_dashboard/` | Retired in v1.756.0: redirects to Marketing Performance (`marketing/page/marketing_performance/`) |
| `doctype/ga4_settings/` | Single — GA4 / Search Console configuration |

## Integrations Health

System-Manager-only. It reports QuickBooks token state, CDC status and failed syncs; Google
Drive configuration and sync-log failures; Triton/Twilio, Gemini, GA4/GSC; FedEx and UPS package
tracking (v1.819.0: configured or not, switched on or off, Sandbox or Production, the carrier's
last answer, and the last problem, masked, all read from the Tracked Package rows); scheduler
liveness; and a 24-hour Error Log digest.

The page is drawn by the shared health board, `public/js/health_board.bundle.js` (v1.651.0),
which the Device Fleet Dashboard uses too: every integration is an sf_kit tile whose status is a
chip with its word, and a metric with a tone is a chip of its value. The page itself adds only the
scheduler and error-digest tiles and the Drive test.

Two design properties worth preserving:

- **Secrets are read only as "configured?" booleans.** The page never surfaces a credential,
  so it is safe to screenshot into a support thread.
- **It is DB-only on load.** The single live check (`run_drive_test`, which proxies
  `crm_enhancements.drive_sync.test_connection`) is **opt-in**, behind a button. A health
  page that live-checks every integration on render becomes the thing that takes them down
  when someone leaves it open.

## Systems Hub

`/desk/systems-hub` (v1.938.0), for **every desk user**: how the AI tools, ERPNext and the other
systems are coming along. Linked from the Operations Hub workspace and found in Desk search
("systems", "releases", "what's new"). Read-only. The endpoint is `api/systems_hub.get_hub` (GET);
every rule that decides a word, a number or who sees what is in the top-level
`systems_hub_rules.py`, which has no frappe import.

What it shows:

- **Versions**: frappe, ERPNext and this app, and when the last update (migrate) ran. Every migrate
  recreates the rows of `tabInstalled Application`, so their `creation` is that time.
- **System Status**: a word per system (Working, Needs a look, Down, Not set up) from the
  Integrations Health checks above, plus Background jobs from the scheduler check. Device
  management is left off. System Managers also get the detail behind each word that is not
  Working, the scheduler figures and the last 24 hours' Error Log titles.
- **Workstreams**, in three columns (AI, ERPNext, Other systems): group Tasks on the systems
  tracker projects that someone has filed under an **Area** in the Task's Systems Hub section
  (`custom_systems_hub_area`, shown on group Tasks only). Progress is Completed over the tasks
  under the group by the nested set, canceled ones left out of both. An optional **Status note**
  (`custom_systems_hub_note`, 140 characters) shows under the bar. **Hide task names from staff**
  (`custom_systems_hub_hide_tasks`) keeps the progress and drops the task names for everyone but
  System Managers. Active groups show, and completed ones for 90 days. System Managers also see
  the tracker's active top-level group Tasks that are not filed yet, each a link to file it.
- **Staff Requests**: every Enhancement Request's title and stage (Received, Planned, In progress,
  Shipped), worked out from the Tasks each one created; a Task in Pending Review counts as shipped,
  because that is what `product_feedback.task_writer.mark_shipped` sets when a release ships it.
  Your own are marked and link to `/feedback/request/<id>`. Rejected and duplicate requests are
  listed only to the person who sent them. System Managers and the request reviewers in Product
  Feedback Settings also see who sent each one.
- **Recent releases**: the last five releases installed, each with up to three headlines taken
  from the bold lead-ins of its **Added** bullets in `CHANGELOG.md` (or **Changed**, when it added
  nothing), and a count of its **Fixed** bullets. A lead-in that is mostly code is skipped, so the
  way to shape what staff read is a plain-words bold lead-in on the first Added bullet. Releases
  above the installed version are never shown.
- No cost or money figure appears anywhere.

**The tracker is the exposure guard.** The endpoint reads with `get_all` and `db.sql`, so staff see
workstreams whatever they may open elsewhere. Only group Tasks of the projects named in Product
Feedback Settings (`erpnext_project`, `triton_project`) are read, so filing a customer project's
group Task under an Area puts nothing on the hub.

## GA4 dashboard

Reads the Google Analytics 4 Data API and Search Console. Setup instructions are in the
[Enhancements Core README](../enhancements_core/README.md#google-analytics-4--search-console-dashboard).

## Tests

```bash
python -m unittest erpnext_enhancements.tests.test_integrations_health -v
python -m unittest erpnext_enhancements.tests.test_systems_hub -v
```

Bench-free and in CI — it covers the tone helpers, i.e. the mapping from raw state to the
Good/Degraded/Down wording the page shows.

/**
 * Desk page: Systems Hub (route /desk/systems-hub), v1.938.0.
 *
 * How our AI tools, ERPNext and the other systems are coming along, for every desk user: the
 * versions and the last update, a status word per system, the workstreams filed on the systems
 * tracker (in three columns: AI, ERPNext, Other systems), the staff requests sent through
 * Send a request, and the headlines of the last releases. Read-only: nothing here writes.
 *
 * Everything comes from api.systems_hub.get_hub (GET), already shaped for the person asking: a
 * System Manager's reply carries the Integrations Health detail, the task names of a workstream
 * hidden from staff, who sent each request and the group Tasks not on the hub yet; a staff
 * member's reply does not contain them at all, so hiding them is not this file's job. Which words
 * and numbers mean what is decided in systems_hub_rules.py.
 *
 * Drawn with sf_kit (window.sf_kit_ready, in the global bundle): its tiles, chips and state panels,
 * so every colour is a --sf-* token in light and dark alike. Every server string goes through
 * sf.esc. The page's own CSS is systems_hub.css beside this file; every class starts syh-.
 * The All / In progress / Done and All / Yours switches are page state, not routes, and nothing
 * here writes history, so Back leaves the page as it came.
 */
frappe.pages["systems-hub"].on_page_load = function (wrapper) {
	const page = frappe.ui.make_app_page({ parent: wrapper, title: __("Systems Hub"), single_column: true });
	wrapper.syh = syh_make_hub(page);
	wrapper.syh.load();
};

frappe.pages["systems-hub"].on_page_show = function (wrapper) {
	// Coming back to an open tab after a while: read again rather than show an old snapshot.
	if (wrapper.syh && wrapper.syh.age() > 5 * 60 * 1000) wrapper.syh.load();
};

function syh_make_hub(page) {
	const METHOD = "erpnext_enhancements.api.systems_hub.get_hub";
	const AREAS = [
		{ key: "AI", label: __("AI") },
		{ key: "ERPNext", label: __("ERPNext") },
		{ key: "Other systems", label: __("Other systems") },
	];
	const WS_WORDS = { in_progress: __("In progress"), in_review: __("In review"), done: __("Done") };
	const WS_TONES = { in_progress: "build", in_review: "warn", done: "good" };
	const TASK_WORDS = { in_progress: __("In progress"), in_review: __("In review"), not_started: __("Not started") };
	const STAGE_WORDS = {
		received: __("Received"),
		planned: __("Planned"),
		in_progress: __("In progress"),
		shipped: __("Shipped"),
		not_planned: __("Not planned"),
		duplicate: __("Duplicate"),
	};
	const STAGE_TONES = { received: "neutral", planned: "design", in_progress: "build", shipped: "good", not_planned: "neutral", duplicate: "neutral" };

	const $root = $('<div class="syh-page"></div>').appendTo(page.body);
	const state = { data: null, loaded_at: 0, asked: 0, ws_filter: "all", req_filter: "all" };

	const list = (value) => (Array.isArray(value) ? value : []);
	const obj = (value) => (value && typeof value === "object" && !Array.isArray(value) ? value : {});
	const num = (value) => (Number.isFinite(Number(value)) ? Number(value) : 0);

	function day(value, with_weekday) {
		if (!value || typeof value !== "string") return "";
		const d = new Date(value.slice(0, 10) + "T00:00:00");
		if (Number.isNaN(d.getTime())) return "";
		const opts = with_weekday ? { weekday: "short", month: "short", day: "numeric" } : { month: "short", day: "numeric" };
		return d.toLocaleDateString(undefined, opts);
	}

	function open_request_form() {
		// The same door as the Desk's own Send a request button (hooks.py): the capture widget where
		// it loaded, else /feedback in a new tab.
		if (window.ee_capture && typeof window.ee_capture.open === "function") {
			window.ee_capture.open().catch(() => window.open("/feedback", "_blank", "noopener"));
		} else {
			window.open("/feedback", "_blank", "noopener");
		}
	}

	page.set_primary_action(__("Send a request"), open_request_form, "add");
	page.set_secondary_action(__("Refresh"), () => load(), "refresh");

	function age() {
		return state.loaded_at ? Date.now() - state.loaded_at : Infinity;
	}

	function load() {
		const seq = ++state.asked;
		if (typeof window.sf_kit_ready !== "function") {
			$root.text(__("This page could not load. Reload the page to try again."));
			return;
		}
		window.sf_kit_ready().then((sf) => {
			if (seq !== state.asked) return;
			if (!state.data) sf.state.render($root, "loading", { title: __("Reading the systems…") });
			sf.call(METHOD, {}, { quiet: true, method: "GET" }).then(
				(message) => {
					if (seq !== state.asked) return;
					state.data = obj(message);
					state.loaded_at = Date.now();
					draw(sf);
				},
				(err) => {
					if (seq !== state.asked) return;
					err = err || {};
					if (state.data) {
						sf.toast(
							err.session_expired
								? __("You have been signed out. Reload the page to sign in again.")
								: __("Could not refresh. Showing what was last loaded."),
							{ tone: "warning" }
						);
					} else if (err.session_expired) {
						sf.state.render($root, "error", {
							title: __("You have been signed out."),
							body: __("Reload the page to sign in again."),
							action_label: __("Reload"),
							on_action: () => window.location.reload(),
						});
					} else if (err.status === 403) {
						sf.state.render($root, "no-access", { title: __("The Systems Hub is for staff."), body: err.message });
					} else {
						sf.state.render($root, "error", {
							title: __("Could not load the Systems Hub."),
							body: err.message,
							on_action: () => load(),
						});
					}
				}
			);
		});
	}

	// ---------------------------------------------------------------------------------- drawing

	function draw(sf) {
		const d = state.data;
		const sm = !!obj(d.viewer).system_manager;
		if (sm && !state.health_button) {
			state.health_button = page.add_inner_button(__("Integrations Health"), () => frappe.set_route("integrations-health"));
		}
		$root.html(
			[
				header_html(sf, d),
				summary_html(sf, d, sm),
				status_html(sf, obj(d.status), sm),
				workstreams_html(sf, obj(d.workstreams), sm),
				requests_html(sf, obj(d.requests), sm),
				releases_html(sf, list(d.releases)),
				footer_html(sf),
			].join("")
		);
		bind(sf);
	}

	function bind(sf) {
		$root.find("[data-syh-ws-filter]").on("click", function () {
			state.ws_filter = this.getAttribute("data-syh-ws-filter");
			draw(sf);
		});
		$root.find("[data-syh-req-filter]").on("click", function () {
			state.req_filter = this.getAttribute("data-syh-req-filter");
			draw(sf);
		});
		$root.find("[data-syh-send]").on("click", (e) => {
			e.preventDefault();
			open_request_form();
		});
	}

	function header_html(sf, d) {
		const v = obj(d.versions);
		const bits = [];
		if (v.erpnext) bits.push(`<span>${sf.esc(__("ERPNext"))} <b>${sf.esc(v.erpnext)}</b></span>`);
		if (v.frappe) bits.push(`<span>${sf.esc(__("Frappe"))} <b>${sf.esc(v.frappe)}</b></span>`);
		if (v.app) bits.push(`<span>${sf.esc(__("Sapphire app"))} <b>${sf.esc(v.app)}</b></span>`);
		if (v.updated_on) bits.push(`<span>${sf.esc(__("Last updated"))} <b>${sf.esc(day(v.updated_on, true))}</b></span>`);
		return `<header class="syh-head">
			<p class="syh-lede">${sf.esc(__("How our AI tools, ERPNext and other systems are coming along. Read-only: the numbers are worked out when you open the page."))}</p>
			${bits.length ? `<p class="syh-versions">${bits.join("")}</p>` : ""}
		</header>`;
	}

	function summary_html(sf, d, sm) {
		const ws = obj(d.workstreams);
		const items = list(ws.items);
		const active = items.filter((w) => w.state !== "done");
		const by_area = AREAS.map((a) => [active.filter((w) => w.area === a.key).length, a.label].join(" ")).join(" · ");
		const req = obj(d.requests);
		const tiles = [
			{ key: "ws", title: __("Workstreams under way"), value: String(active.length), detail: by_area },
			{
				key: "finished",
				title: __("Tasks finished, last 30 days"),
				value: String(num(ws.finished_30_days)),
				detail: __("Across every workstream on this page"),
			},
		];
		if (sm) {
			const c = obj(req.counts);
			const open = num(c.received) + num(c.planned) + num(c.in_progress);
			tiles.push({
				key: "requests",
				title: __("Open staff requests"),
				value: String(open),
				detail: __("{0} received · {1} planned · {2} in progress", [num(c.received), num(c.planned), num(c.in_progress)]),
			});
		} else {
			const c = obj(req.your_counts);
			const yours = Object.keys(c).reduce((sum, k) => sum + num(c[k]), 0);
			tiles.push({
				key: "requests",
				title: __("Your requests"),
				value: String(yours),
				detail: yours
					? __("{0} in progress · {1} shipped", [num(c.in_progress), num(c.shipped)])
					: __("Nothing sent yet. Send a request to ask for something."),
			});
		}
		return `<section class="syh-summary">${sf.tiles.html(tiles)}</section>`;
	}

	function status_html(sf, s, sm) {
		const rows = list(s.rows);
		let body;
		if (s.failed) body = `<p class="syh-muted">${sf.esc(__("The status could not be read. Refresh to try again."))}</p>`;
		else if (!rows.length) body = `<p class="syh-muted">${sf.esc(__("No status to show."))}</p>`;
		else
			body = `<ul class="syh-status">${rows
				.map((r) => `<li class="syh-status-item"><span class="syh-status-label">${sf.esc(r.label)}</span>${sf.chip(r.word, r.tone)}</li>`)
				.join("")}</ul>`;
		let detail = "";
		if (sm) {
			const lines = list(s.detail).map(
				(x) => `<li>${sf.chip(x.tone === "danger" ? __("Down") : __("Needs a look"), x.tone)} <b>${sf.esc(x.label)}</b>: ${sf.esc(x.text)}</li>`
			);
			const e = obj(s.errors);
			if (e.total_24h !== undefined) {
				const top = list(e.top).map((t) => `${sf.esc(t.title)} ×${num(t.count)}`).join(" · ");
				lines.push(`<li><b>${sf.esc(__("Errors in the last 24 hours: {0}", [num(e.total_24h)]))}</b>${top ? " " + top : ""}</li>`);
			}
			const j = obj(s.scheduler);
			if (j.enabled !== undefined) {
				lines.push(
					`<li><b>${sf.esc(__("Background jobs"))}</b>: ${sf.esc(
						__("Scheduler {0} · {1} failed in 24 hours · {2} app jobs registered", [
							j.enabled ? __("on") : __("off"),
							num(j.failed_24h),
							num(j.app_job_count),
						])
					)}</li>`
				);
			}
			detail = `<div class="syh-sm">
				<h3 class="syh-sm-title">${sf.esc(__("System Managers only"))}</h3>
				<ul class="syh-sm-list">${lines.join("")}</ul>
				<p class="syh-muted"><a href="/desk/integrations-health">${sf.esc(__("Open Integrations Health"))}</a></p>
			</div>`;
		}
		return `<section class="sf-card syh-section">
			<div class="syh-section-head"><h2 class="syh-h2">${sf.esc(__("System Status"))}</h2><span class="syh-muted">${sf.esc(
			__("Working means the last check passed")
		)}</span></div>
			${body}${detail}
		</section>`;
	}

	function workstreams_html(sf, w, sm) {
		const items = list(w.items);
		const filters = [
			["all", __("All")],
			["active", __("In progress")],
			["done", __("Done, last 90 days")],
		];
		const shown = items.filter((x) =>
			state.ws_filter === "active" ? x.state !== "done" : state.ws_filter === "done" ? x.state === "done" : true
		);
		let body;
		if (w.failed) body = `<p class="syh-muted">${sf.esc(__("The workstreams could not be read. Refresh to try again."))}</p>`;
		else if (w.fields_missing)
			body = `<p class="syh-muted">${sf.esc(__("This site has not finished updating. The workstreams appear after the next update."))}</p>`;
		else if (w.no_tracker)
			body = `<p class="syh-muted">${sf.esc(__("No systems tracker project is set in Product Feedback Settings."))}</p>`;
		else
			body = `<div class="syh-columns">${AREAS.map((a) => column_html(sf, a, shown.filter((x) => x.area === a.key), sm)).join("")}</div>`;
		return `<section class="sf-card syh-section">
			<div class="syh-section-head"><h2 class="syh-h2">${sf.esc(__("Workstreams"))}</h2>${switch_html(
			sf,
			"ws",
			filters,
			state.ws_filter
		)}</div>
			${body}
			${sm ? unfiled_html(sf, obj(w.unfiled)) : ""}
		</section>`;
	}

	function switch_html(sf, kind, options, current) {
		return `<div class="syh-switch" role="group">${options
			.map(
				([key, label]) =>
					`<button type="button" class="syh-switch-btn${key === current ? " is-on" : ""}" aria-pressed="${
						key === current ? "true" : "false"
					}" data-syh-${kind}-filter="${sf.esc(key)}">${sf.esc(label)}</button>`
			)
			.join("")}</div>`;
	}

	function column_html(sf, area, items, sm) {
		const count = items.length === 1 ? __("1 workstream") : __("{0} workstreams", [items.length]);
		const rows = items.length
			? items.map((x) => workstream_html(sf, x, sm)).join("")
			: `<p class="syh-muted syh-empty">${sf.esc(__("Nothing here yet."))}</p>`;
		return `<div class="syh-col"><div class="syh-col-head"><h3 class="syh-h3">${sf.esc(area.label)}</h3><span class="syh-muted">${sf.esc(
			count
		)}</span></div>${rows}</div>`;
	}

	function bar_html(sf, p) {
		const pct = Math.max(0, Math.min(100, num(p.percent)));
		return `<div class="syh-bar" role="progressbar" aria-valuemin="0" aria-valuemax="100" aria-valuenow="${pct}" aria-label="${sf.esc(
			__("{0}% done", [pct])
		)}"><span style="width: ${pct}%"></span></div>`;
	}

	function workstream_html(sf, x, sm) {
		const p = obj(x.progress);
		const word = x.state === "done" && x.done_on ? __("Done {0}", [day(x.done_on)]) : WS_WORDS[x.state] || "";
		const done_of = __("{0} of {1} done", [num(p.done), num(p.total)]);
		const flag = x.names_hidden
			? sm
				? `<span class="syh-flag">${sf.esc(__("Task names hidden from staff"))}</span>`
				: `<span class="syh-muted">${sf.esc(__("Task names shown to System Managers only"))}</span>`
			: "";
		return `<details class="syh-ws">
			<summary class="syh-ws-summary">
				<span class="syh-ws-top"><span class="syh-ws-name">${sf.esc(x.title)}</span>${sf.chip(word, WS_TONES[x.state])}</span>
				${bar_html(sf, p)}
				<span class="syh-ws-meta">${sf.esc(done_of)} ${flag}</span>
				${x.note ? `<span class="syh-note">${sf.esc(x.note)}</span>` : ""}
			</summary>
			${workstream_detail_html(sf, x, sm)}
		</details>`;
	}

	function workstream_detail_html(sf, x, sm) {
		const p = obj(x.progress);
		const parts = [];
		const when = [];
		if (x.started_on) when.push(__("Started {0}", [day(x.started_on)]));
		if (x.last_finished_on) when.push(__("last task finished {0}", [day(x.last_finished_on)]));
		const counted = __("{0}% · {1} of {2} tasks done", [num(p.percent), num(p.done), num(p.total)]);
		const canceled = num(p.canceled) ? " · " + __("{0} canceled, not counted", [num(p.canceled)]) : "";
		parts.push(`<p class="syh-muted">${sf.esc(when.join(" · "))}</p>`);
		parts.push(`<p class="syh-muted">${sf.esc(counted + canceled)}</p>`);
		if (x.names_hidden && !sm) {
			parts.push(
				`<p class="syh-muted">${sf.esc(
					__("The task names in this workstream are shown to System Managers only. You can still see how far along it is.")
				)}</p>`
			);
		} else {
			const recent = list(x.recent);
			const next = list(x.next);
			if (recent.length) {
				parts.push(
					`<h4 class="syh-h4">${sf.esc(__("Finished lately"))}</h4><ul class="syh-tasks">${recent
						.map((t) => `<li><span>${sf.esc(t.subject)}</span><span class="syh-muted">${sf.esc(day(t.on))}</span></li>`)
						.join("")}</ul>`
				);
			}
			if (next.length) {
				parts.push(
					`<h4 class="syh-h4">${sf.esc(__("Next up"))}</h4><ul class="syh-tasks">${next
						.map((t) => `<li><span>${sf.esc(t.subject)}</span><span class="syh-muted">${sf.esc(TASK_WORDS[t.state] || "")}</span></li>`)
						.join("")}</ul>`
				);
			}
			if (!recent.length && !next.length) parts.push(`<p class="syh-muted">${sf.esc(__("No tasks under it yet."))}</p>`);
		}
		if (x.name && frappe.model && frappe.model.can_read && frappe.model.can_read("Task")) {
			parts.push(
				`<p><a href="/desk/task/${encodeURIComponent(x.name)}">${sf.esc(__("Open the group Task"))}</a></p>`
			);
		}
		return `<div class="syh-ws-detail">${parts.join("")}</div>`;
	}

	function unfiled_html(sf, u) {
		const items = list(u.items);
		if (!items.length) return "";
		const more = num(u.total) > items.length ? `<p class="syh-muted">${sf.esc(__("{0} more not listed.", [num(u.total) - items.length]))}</p>` : "";
		return `<details class="syh-unfiled">
			<summary class="syh-h3">${sf.esc(__("Not on the hub yet ({0})", [num(u.total)]))} <span class="syh-muted">${sf.esc(
			__("System Managers only")
		)}</span></summary>
			<p class="syh-muted">${sf.esc(
				__("Active group Tasks on the systems tracker with no Area. Open one and pick an Area in its Systems Hub section to put it on the hub.")
			)}</p>
			<ul class="syh-tasks">${items
				.map(
					(x) =>
						`<li><a href="/desk/task/${encodeURIComponent(x.name)}">${sf.esc(x.title)}</a><span class="syh-muted">${sf.esc(
							__("{0}% · {1}", [num(obj(x.progress).percent), WS_WORDS[x.state] || ""])
						)}</span></li>`
				)
				.join("")}</ul>
			${more}
		</details>`;
	}

	function requests_html(sf, r, sm) {
		const rows = list(r.rows);
		const shown = state.req_filter === "yours" ? rows.filter((x) => x.yours) : rows;
		const senders = !!r.sees_senders;
		let body;
		if (r.failed) body = `<p class="syh-muted">${sf.esc(__("The requests could not be read. Refresh to try again."))}</p>`;
		else if (!shown.length)
			body = `<p class="syh-muted">${sf.esc(
				state.req_filter === "yours" ? __("You have not sent a request yet.") : __("No requests yet.")
			)}</p>`;
		else {
			const head = [__("Request"), __("Kind")]
				.concat(senders ? [__("Sent by")] : [])
				.concat([__("Sent"), __("Stage")])
				.map((h) => `<th scope="col">${sf.esc(h)}</th>`)
				.join("");
			const body_rows = shown
				.map((x) => {
					const title = x.name
						? `<a href="/feedback/request/${encodeURIComponent(x.name)}" target="_blank" rel="noopener">${sf.esc(x.title)}</a>`
						: sf.esc(x.title);
					const yours = x.yours ? " " + sf.chip(__("Yours"), "neutral") : "";
					const stage = x.stage === "shipped" && x.stage_on ? __("Shipped {0}", [day(x.stage_on)]) : STAGE_WORDS[x.stage] || "";
					const sender = senders ? `<td>${sf.esc(x.yours ? __("You") : x.sent_by || "")}</td>` : "";
					return `<tr><td>${title}${yours}</td><td>${sf.esc(x.kind === "Bug" ? __("Bug") : __("Feature"))}</td>${sender}<td>${sf.esc(
						day(x.sent_on)
					)}</td><td>${sf.chip(stage, STAGE_TONES[x.stage])}</td></tr>`;
				})
				.join("");
			body = `<div class="syh-table-wrap"><table class="syh-table"><thead><tr>${head}</tr></thead><tbody>${body_rows}</tbody></table></div>`;
		}
		const total = num(r.total);
		const footer =
			total > rows.length
				? `<p class="syh-muted">${sf.esc(__("Showing the newest of {0} requests.", [total]))} ${
						sm ? `<a href="/desk/enhancement-request">${sf.esc(__("See them all"))}</a>` : ""
				  }</p>`
				: "";
		return `<section class="sf-card syh-section">
			<div class="syh-section-head"><h2 class="syh-h2">${sf.esc(__("Staff Requests"))}</h2>${switch_html(
			sf,
			"req",
			[
				["all", __("All")],
				["yours", __("Yours")],
			],
			state.req_filter
		)}</div>
			<p class="syh-muted">${sf.esc(__("What people have asked for through Send a request, and where each one stands."))} <a href="/feedback" data-syh-send>${sf.esc(
			__("Send a request")
		)}</a></p>
			${body}${footer}
		</section>`;
	}

	function releases_html(sf, releases) {
		if (!releases.length) return "";
		const items = releases
			.map((x) => {
				const lines = list(x.headlines).map((h) => `<li>${sf.esc(h)}</li>`);
				const fixes = num(x.fixes);
				if (!lines.length) lines.push(`<li class="syh-muted">${sf.esc(__("Fixes and upkeep behind the scenes"))}</li>`);
				else if (fixes) lines.push(`<li class="syh-muted">${sf.esc(fixes === 1 ? __("and 1 fix") : __("and {0} fixes", [fixes]))}</li>`);
				return `<li class="syh-release"><div class="syh-release-head"><b>${sf.esc(x.version)}</b><span class="syh-muted">${sf.esc(
					day(x.date)
				)}</span></div><ul class="syh-release-lines">${lines.join("")}</ul></li>`;
			})
			.join("");
		return `<section class="sf-card syh-section">
			<div class="syh-section-head"><h2 class="syh-h2">${sf.esc(__("Recent releases"))}</h2><span class="syh-muted">${sf.esc(
			__("What the last updates to ERPNext brought")
		)}</span></div>
			<ul class="syh-releases">${items}</ul>
		</section>`;
	}

	function footer_html(sf) {
		return `<section class="syh-footer">
			${sf.card.html({
				title: __("Who sees what"),
				body_html: `<p>${sf.esc(
					__("Every staff member sees this page. System Managers also see error detail, the task names of private workstreams, and who sent each request. No costs appear here.")
				)}</p>`,
			})}
			${sf.card.html({
				title: __("Where it comes from"),
				body_html: `<p>${sf.esc(
					__("Workstreams: group Tasks on the systems tracker, filed under an Area. Status: the Integrations Health checks. Requests: Send a request. Releases: the release notes of each update.")
				)}</p>`,
			})}
		</section>`;
	}

	return { load, age };
}

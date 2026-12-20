"use client";

import Link from "next/link";
import { useCallback, useEffect, useMemo, useRef, useState, type PointerEvent } from "react";

/* ------------------------------------------------------------------ types */
interface Progress {
  filled?: number;
  total?: number;
  n?: number;
  box?: number[];
}
interface Speed {
  mode?: string;
  tier?: string;
  label?: string;
  wave_size?: number | null;
}
interface Status {
  status?: string;
  state?: string;
  reason?: string;
  screen?: string;
  action?: string;
  progress?: Progress;
  speed?: Speed;
  ready?: boolean;
  paused?: boolean;
  first_launch?: boolean;
}
type Dict = Record<string, unknown>;
interface MachineSummary {
  id: string;
  hostname: string | null;
  version: string | null;
  backend: string | null;
  lastSeen: string | null;
  online: boolean;
  status: Status;
  stats: Dict;
  device: Dict;
  screenshotAt: string | null;
  screenshotMeta: Record<string, number> | null;
  screenshotInterval: number;
}
interface MachineFull extends MachineSummary {
  config: { effective?: Dict; hot_reloadable?: string[] } | null;
}
interface LogRow {
  id: number;
  ts: string;
  level: string;
  logger: string;
  msg: string;
}
interface CommandRow {
  id: number;
  type: string;
  status: string;
  error: string | null;
  createdAt: string;
}

const SPEEDS: [string, string][] = [
  ["adaptive", "Adaptatif"],
  ["very_slow", "Très lent"],
  ["slow", "Lent"],
  ["medium", "Moyen"],
  ["fast", "Rapide"],
  ["very_fast", "Très rapide"],
];
const LEVELS = ["DEBUG", "INFO", "WARNING", "ERROR"] as const;
const LEVEL_RANK: Record<string, number> = { DEBUG: 10, INFO: 20, WARNING: 30, ERROR: 40, CRITICAL: 50 };

const HEADLINES: Record<string, [string, string]> = {
  waiting_ready: ["Le bot", "attend."],
  running: ["Le bot", "joue."],
  paused: ["Le bot", "respire."],
  recovering: ["Le bot", "se reprend."],
  error: ["Le bot", "trébuche."],
};

function num(v: unknown): number | null {
  return typeof v === "number" && Number.isFinite(v) ? v : null;
}

function duration(v: unknown): string {
  const s = num(v);
  if (s === null) return "—";
  const h = Math.floor(s / 3600);
  const m = Math.floor((s % 3600) / 60);
  const sec = Math.floor(s % 60);
  if (h) return `${h}h${String(m).padStart(2, "0")}`;
  return `${m}m${String(sec).padStart(2, "0")}`;
}

function ago(iso: string | null): string {
  if (!iso) return "jamais";
  const s = Math.max(0, Math.round((Date.now() - new Date(iso).getTime()) / 1000));
  if (s < 60) return `il y a ${s} s`;
  if (s < 3600) return `il y a ${Math.round(s / 60)} min`;
  return `il y a ${Math.round(s / 3600)} h`;
}

/** Ne renvoie que les sections modifiées (le reste de la surcouche reste intact). */
function configPatch(original: Dict, edited: Dict): Dict {
  const patch: Dict = {};
  for (const key of Object.keys(edited)) {
    if (JSON.stringify(original[key]) !== JSON.stringify(edited[key])) patch[key] = edited[key];
  }
  return patch;
}

/* ------------------------------------------------------------------ composant */
export default function ControlRoom() {
  const [machines, setMachines] = useState<MachineSummary[] | null>(null);
  const [selected, setSelected] = useState<string | null>(null);
  const [detail, setDetail] = useState<MachineFull | null>(null);
  const [commands, setCommands] = useState<CommandRow[]>([]);
  const [logs, setLogs] = useState<LogRow[]>([]);
  const [level, setLevel] = useState<(typeof LEVELS)[number]>("INFO");
  const [toast, setToast] = useState<string | null>(null);
  const [cfgText, setCfgText] = useState("");
  const [cfgDirty, setCfgDirty] = useState(false);
  const [typed, setTyped] = useState("");
  const lastLogId = useRef(0);
  const dragStart = useRef<{ x: number; y: number } | null>(null);

  const flash = useCallback((msg: string) => {
    setToast(msg);
    window.setTimeout(() => setToast(null), 2600);
  }, []);

  const guardedFetch = useCallback(async (url: string, init?: RequestInit) => {
    const res = await fetch(url, { cache: "no-store", ...init });
    if (res.status === 401) {
      window.location.href = "/login";
      throw new Error("unauthorized");
    }
    return res;
  }, []);

  /* ---- liste des machines */
  useEffect(() => {
    let alive = true;
    async function load() {
      try {
        const res = await guardedFetch("/api/machines");
        const data = (await res.json()) as { machines: MachineSummary[] };
        if (!alive) return;
        setMachines(data.machines);
        setSelected((cur) => cur ?? data.machines[0]?.id ?? null);
      } catch {
        /* réessai au prochain tour */
      }
    }
    load();
    const t = window.setInterval(load, 3000);
    return () => {
      alive = false;
      window.clearInterval(t);
    };
  }, [guardedFetch]);

  /* ---- détail de la machine sélectionnée + journal incrémental */
  useEffect(() => {
    if (!selected) return;
    let alive = true;
    lastLogId.current = 0;
    setLogs([]);
    setCfgDirty(false);
    async function load() {
      try {
        const res = await guardedFetch(`/api/machines/${encodeURIComponent(selected!)}?after=${lastLogId.current}`);
        if (!res.ok) return;
        const data = (await res.json()) as { machine: MachineFull; logs: LogRow[]; commands: CommandRow[] };
        if (!alive) return;
        setDetail(data.machine);
        setCommands(data.commands);
        if (data.logs.length) {
          lastLogId.current = data.logs[data.logs.length - 1].id;
          setLogs((prev) => [...prev, ...data.logs].slice(-600));
        }
      } catch {
        /* réessai */
      }
    }
    load();
    const t = window.setInterval(load, 1000);
    return () => {
      alive = false;
      window.clearInterval(t);
    };
  }, [selected, guardedFetch]);

  useEffect(() => {
    if (detail?.config?.effective && !cfgDirty) setCfgText(JSON.stringify(detail.config.effective, null, 2));
  }, [detail?.config, cfgDirty]);

  const send = useCallback(
    async (type: string, payload: Dict = {}, label?: string) => {
      if (!selected) return;
      try {
        const res = await guardedFetch(`/api/machines/${encodeURIComponent(selected)}/command`, {
          method: "POST",
          headers: { "Content-Type": "application/json" },
          body: JSON.stringify({ type, payload }),
        });
        flash(res.ok ? (label ?? `Commande « ${type} » envoyée`) : "Commande refusée");
      } catch {
        flash("Serveur injoignable");
      }
    },
    [selected, guardedFetch, flash],
  );

  async function logout() {
    await fetch("/api/auth/logout", { method: "POST" });
    window.location.href = "/login";
  }

  /* ---- écran distant : tap (clic) ou swipe (glisser) */
  function relPoint(e: PointerEvent<HTMLImageElement>) {
    const r = e.currentTarget.getBoundingClientRect();
    return { x: (e.clientX - r.left) / r.width, y: (e.clientY - r.top) / r.height };
  }
  function onPointerDown(e: PointerEvent<HTMLImageElement>) {
    dragStart.current = relPoint(e);
  }
  function onPointerUp(e: PointerEvent<HTMLImageElement>) {
    const start = dragStart.current;
    dragStart.current = null;
    if (!start) return;
    const end = relPoint(e);
    const dist = Math.hypot(end.x - start.x, end.y - start.y);
    if (dist < 0.03) send("tap", { x: start.x, y: start.y }, "Tap envoyé");
    else send("swipe", { x1: start.x, y1: start.y, x2: end.x, y2: end.y, ms: 320 }, "Glissement envoyé");
  }

  const status: Status = detail?.status ?? {};
  const online = Boolean(detail?.online);
  const headline: [string, string] = !detail
    ? ["Salle de", "contrôle."]
    : !online
      ? ["Machine", "hors ligne."]
      : (HEADLINES[status.status ?? ""] ?? ["Le bot", "démarre."]);
  const discColor = !online
    ? "var(--ivory)"
    : status.status === "running"
      ? "var(--lime)"
      : status.status === "waiting_ready"
        ? "var(--violet)"
        : "var(--ivory)";
  const stats = detail?.stats ?? {};
  const device = detail?.device ?? {};
  const progress = status.progress ?? {};
  const visibleLogs = useMemo(
    () => logs.filter((l) => (LEVEL_RANK[l.level] ?? 20) >= LEVEL_RANK[level]).slice(-250).reverse(),
    [logs, level],
  );
  const remoteAllowed = online && (!status.ready || status.paused);

  /* ------------------------------------------------------------------ rendu */
  return (
    <main className="mx-auto max-w-[1280px] px-5 pb-32 pt-7 md:px-10">
      {/* barre supérieure */}
      <header className="flex flex-wrap items-center justify-between gap-4">
        <span className="label">Sudoku Automate — salle de contrôle</span>
        <nav className="flex flex-wrap items-center gap-5">
          <Link href="/docs/audit" className="label hover:text-[var(--ink)]">Audit</Link>
          <Link href="/docs/architecture" className="label hover:text-[var(--ink)]">Architecture</Link>
          <Link href="/docs/protocol" className="label hover:text-[var(--ink)]">Protocole</Link>
          <button onClick={logout} className="label hover:text-[var(--ink)]">Déconnexion</button>
        </nav>
      </header>

      {/* titre éditorial */}
      <section className="mt-14 flex items-end justify-between gap-8">
        <h1 className="mega">
          {headline[0]}
          <br />
          <em>{headline[1]}</em>
        </h1>
        <div className="disc mb-3 h-24 w-24 md:h-36 md:w-36" style={{ background: discColor }} aria-label={status.status ?? "inconnu"} />
      </section>
      <p className="label mt-8 max-w-3xl">
        {detail ? `${status.state ?? "—"} · ${status.screen ?? "—"} · ${status.action ?? "—"}` : "En attente d’une première connexion de bot"}
      </p>

      {/* aucune machine : mise en route */}
      {machines !== null && machines.length === 0 && <Onboarding />}

      {detail && (
        <>
          {/* commandes principales */}
          <section className="mt-10 flex flex-wrap items-center gap-4">
            <button className="btn btn-primary" onClick={() => send("ready", {}, "PRÊT envoyé — le bot prend la main")} disabled={!online}>
              PRÊT <span className="arrow">→</span>
            </button>
            {status.paused ? (
              <button className="btn btn-lime" onClick={() => send("resume", {}, "Reprise")} disabled={!online}>
                Reprendre
              </button>
            ) : (
              <button className="btn" onClick={() => send("pause", {}, "Pause")} disabled={!online}>
                Pause
              </button>
            )}
            <select
              className="select"
              value={status.speed?.mode ?? "adaptive"}
              onChange={(e) => send("set_speed", { tier: e.target.value }, `Vitesse : ${e.target.value}`)}
              disabled={!online}
              aria-label="Niveau de vitesse"
            >
              {SPEEDS.map(([v, l]) => (
                <option key={v} value={v}>{l}</option>
              ))}
            </select>
            {toast && <span className="label text-[var(--ink)]">{toast}</span>}
          </section>

          <section className="mt-20 grid gap-16 lg:grid-cols-[minmax(0,420px)_minmax(0,1fr)] lg:gap-24">
            {/* écran du téléphone */}
            <div>
              <div className="flex items-baseline justify-between">
                <span className="label">Écran en direct</span>
                <span className="label">{ago(detail.screenshotAt)}</span>
              </div>
              <div className="phone mt-5 max-w-[380px]">
                {detail.screenshotAt ? (
                  // eslint-disable-next-line @next/next/no-img-element
                  <img
                    src={`/api/machines/${encodeURIComponent(detail.id)}/screenshot?t=${encodeURIComponent(detail.screenshotAt)}`}
                    alt="Écran du téléphone émulé"
                    draggable={false}
                    onPointerDown={onPointerDown}
                    onPointerUp={onPointerUp}
                    style={{ cursor: remoteAllowed ? "crosshair" : "not-allowed", touchAction: "none" }}
                  />
                ) : (
                  <div className="screen-empty flex aspect-[9/19.5] items-center justify-center">
                    <span className="label text-[var(--ivory)]">Aucune capture</span>
                  </div>
                )}
              </div>
              <p className="label mt-6 max-w-[380px]">
                {remoteAllowed ? "Cliquez = tap · glissez = swipe" : "Contrôle manuel actif avant PRÊT ou en pause"}
              </p>
              <div className="mt-5 flex flex-wrap items-center gap-3">
                <button className="btn btn-key" onClick={() => send("key", { key: "BACK" }, "Retour")} aria-label="Retour" disabled={!remoteAllowed}>◁</button>
                <button className="btn btn-key" onClick={() => send("key", { key: "HOME" }, "Accueil")} aria-label="Accueil" disabled={!remoteAllowed}>○</button>
                <button className="btn btn-key" onClick={() => send("key", { key: "APP_SWITCH" }, "Applications")} aria-label="Applications" disabled={!remoteAllowed}>□</button>
                <select
                  className="select"
                  value={String(detail.screenshotInterval)}
                  onChange={(e) => send("set_screenshot_interval", { seconds: Number(e.target.value) }, "Fréquence du flux mise à jour")}
                  aria-label="Fréquence des captures"
                >
                  <option value="0">Flux coupé</option>
                  <option value="1">1 s</option>
                  <option value="2">2 s</option>
                  <option value="5">5 s</option>
                  <option value="10">10 s</option>
                </select>
              </div>
              <form
                className="mt-4 flex gap-3"
                onSubmit={(e) => {
                  e.preventDefault();
                  if (typed) send("text", { text: typed }, "Texte envoyé");
                  setTyped("");
                }}
              >
                <input className="field min-w-0 flex-1" value={typed} onChange={(e) => setTyped(e.target.value)} placeholder="Saisie clavier" disabled={!remoteAllowed} />
                <button className="btn btn-sm" disabled={!remoteAllowed}>Envoyer</button>
              </form>
            </div>

            {/* état, progression, statistiques */}
            <div className="min-w-0">
              <span className="label">Machines</span>
              <ul className="mt-3">
                {(machines ?? []).map((m) => (
                  <li key={m.id}>
                    <button
                      onClick={() => setSelected(m.id)}
                      className="flex w-full items-baseline justify-between gap-4 border-b border-[var(--line)] py-3 text-left"
                    >
                      <span className={`text-lg font-extrabold ${m.id === selected ? "text-[var(--violet)]" : ""}`}>
                        {m.id} <span className="label ml-2">v{m.version ?? "?"} · {m.backend ?? "?"}</span>
                      </span>
                      <span className="label">{m.online ? "● en ligne" : `○ ${ago(m.lastSeen)}`}</span>
                    </button>
                  </li>
                ))}
              </ul>

              <div className="mt-14 grid grid-cols-[auto_1fr] items-end gap-8">
                <ProgressGrid progress={progress} />
                <div>
                  <span className="label">Grille en cours</span>
                  <div className="big-number mt-2">
                    {progress.filled ?? 0}
                    <span className="text-[var(--mute)]">/{progress.total ?? 0}</span>
                  </div>
                  <span className="label mt-2 block">
                    {progress.n ? `${progress.n}×${progress.n} · blocs ${progress.box?.join("×")}` : "aucune partie"}
                  </span>
                </div>
              </div>

              <hr className="rule my-12" />
              <div className="flex flex-wrap gap-x-14 gap-y-8">
                <Figure label="Parties réussies" value={String(num(stats.games_completed) ?? 0)} />
                <Figure label="Temps moyen" value={duration(stats.avg_game_s)} />
                <Figure label="Chiffres posés" value={String(num(stats.digits_placed) ?? 0)} accent />
              </div>
              <dl className="mt-10 grid grid-cols-[auto_1fr] gap-x-8 gap-y-2 text-sm">
                <Row k="Uptime" v={duration(stats.uptime_s)} />
                <Row k="Exécution totale" v={duration(stats.total_runtime_s)} />
                <Row k="Parties lancées / perdues" v={`${num(stats.games_started) ?? 0} / ${num(stats.games_failed) ?? 0}`} />
                <Row k="Taux de correction" v={`${((num(stats.correction_rate) ?? 0) * 100).toFixed(2)} %`} />
                <Row k="Vagues en échec" v={`${((num(stats.wave_failure_rate) ?? 0) * 100).toFixed(1)} %`} />
                <Row k="Relectures / erreurs" v={`${num(stats.rereads) ?? 0} / ${num(stats.errors) ?? 0}`} />
                <Row k="Palier" v={status.speed ? `${status.speed.label ?? status.speed.tier} (${status.speed.mode})` : "—"} />
                <Row k="Taille de vague" v={String(status.speed?.wave_size ?? "—")} />
              </dl>

              <hr className="rule my-12" />
              <span className="label">Téléphone émulé</span>
              <dl className="mt-4 grid grid-cols-[auto_1fr] gap-x-8 gap-y-2 text-sm">
                <Row k="Modèle" v={String(device.model ?? "—")} />
                <Row k="Android" v={device.android ? `${device.android} (SDK ${device.sdk ?? "?"})` : "—"} />
                <Row k="Résolution" v={Array.isArray(device.resolution) ? (device.resolution as number[]).join(" × ") : "—"} />
                <Row k="Densité" v={device.dpi ? `${device.dpi} dpi` : "—"} />
                <Row k="RAM" v={device.ram_mb ? `${device.ram_mb} MB` : "—"} />
                <Row k="Batterie simulée" v={device.battery != null ? `${device.battery} %` : "—"} />
                <Row k="ADB" v={String(device.adb_state ?? "—")} />
                <Row k="Émulateur" v={String(device.emulator_state ?? "—")} />
                <Row k="Backend / série" v={`${device.backend ?? detail.backend ?? "—"} · ${device.serial ?? "—"}`} />
                <Row k="Latence tap p50" v={device.input_latency_p50_ms ? `${device.input_latency_p50_ms} ms` : "—"} />
              </dl>
            </div>
          </section>

          {/* journal */}
          <section className="mt-24">
            <div className="flex flex-wrap items-end justify-between gap-4">
              <h2 className="text-5xl font-black tracking-[-0.045em]">Journal.</h2>
              <div className="flex gap-2">
                {LEVELS.map((l) => (
                  <button key={l} className="chip" data-on={l === level} onClick={() => setLevel(l)}>{l}</button>
                ))}
              </div>
            </div>
            <div className="mono mt-6 max-h-[420px] overflow-auto border-t border-[var(--line)]">
              {visibleLogs.length === 0 && <p className="label py-6">Aucune entrée</p>}
              {visibleLogs.map((l) => (
                <div key={l.id} className={`logline lv-${l.level}`}>
                  <span className="text-[var(--mute)]">{new Date(l.ts).toLocaleTimeString("fr-FR")}</span>{" "}
                  <strong>{l.level}</strong> <span className="text-[var(--mute)]">{l.logger}</span> {l.msg}
                </div>
              ))}
            </div>
            {commands.length > 0 && (
              <p className="label mt-6">
                Dernières commandes : {commands.slice(0, 5).map((c) => `${c.type} (${c.status}${c.error ? ` : ${c.error}` : ""})`).join(" · ")}
              </p>
            )}
          </section>

          {/* configuration */}
          <section className="mt-24 grid gap-10 lg:grid-cols-[300px_1fr]">
            <div>
              <h2 className="text-5xl font-black leading-[0.9] tracking-[-0.045em]">
                Tout
                <br />
                se <span className="accent">règle.</span>
              </h2>
              <p className="mt-6 text-sm leading-relaxed text-[var(--mute)]">
                Configuration effective du bot (config.yaml + surcouche). Seules les sections modifiées sont envoyées.
                À chaud : {detail.config?.hot_reloadable?.join(", ") ?? "—"}. Les sections machine, emulator et adb
                exigent un redémarrage.
              </p>
            </div>
            <div>
              <textarea
                className="field mono h-[460px] w-full text-xs leading-relaxed"
                value={cfgText}
                spellCheck={false}
                onChange={(e) => {
                  setCfgText(e.target.value);
                  setCfgDirty(true);
                }}
                placeholder="La configuration apparaît dès que le bot est connecté."
              />
              <div className="mt-5 flex flex-wrap items-center gap-4">
                <button
                  className="btn btn-primary"
                  disabled={!online || !cfgDirty}
                  onClick={() => {
                    try {
                      const edited = JSON.parse(cfgText) as Dict;
                      const patch = configPatch(detail.config?.effective ?? {}, edited);
                      if (!Object.keys(patch).length) {
                        flash("Aucune modification");
                        return;
                      }
                      send("set_config", { patch }, `Configuration envoyée (${Object.keys(patch).join(", ")})`);
                      setCfgDirty(false);
                    } catch (err) {
                      flash(`JSON invalide : ${(err as Error).message}`);
                    }
                  }}
                >
                  Appliquer <span className="arrow">→</span>
                </button>
                <button className="btn" onClick={() => setCfgDirty(false)} disabled={!cfgDirty}>Annuler</button>
              </div>
            </div>
          </section>
        </>
      )}
    </main>
  );
}

/* ------------------------------------------------------------------ sous-composants */
function Figure({ label, value, accent }: { label: string; value: string; accent?: boolean }) {
  return (
    <div>
      <span className="label">{label}</span>
      <div className={`big-number mt-2 ${accent ? "text-[var(--violet)]" : ""}`}>{value}</div>
    </div>
  );
}

function Row({ k, v }: { k: string; v: string }) {
  return (
    <>
      <dt className="text-[var(--mute)]">{k}</dt>
      <dd className="font-semibold">{v}</dd>
    </>
  );
}

/** Grille graphique N×N : remplissage proportionnel, lignes de blocs épaisses. */
function ProgressGrid({ progress }: { progress: Progress }) {
  const n = progress.n && progress.n > 0 ? progress.n : 9;
  const [br, bc] = progress.box && progress.box.length === 2 && progress.box[0] ? progress.box : [3, 3];
  const filled = Math.min(progress.filled ?? 0, n * n);
  const cell = Math.max(8, Math.floor(126 / n));
  return (
    <div
      className="grid border-[3px] border-[var(--ink)] bg-[var(--ivory)]"
      style={{ gridTemplateColumns: `repeat(${n}, ${cell}px)`, boxShadow: "6px 6px 0 var(--ink)" }}
      aria-label={`${filled} cases sur ${n * n}`}
    >
      {Array.from({ length: n * n }, (_, i) => {
        const r = Math.floor(i / n);
        const c = i % n;
        return (
          <span
            key={i}
            style={{
              width: cell,
              height: cell,
              background: i < filled ? (i === filled - 1 ? "var(--lime)" : "var(--ink)") : "transparent",
              borderRight: c < n - 1 ? `${(c + 1) % bc === 0 ? 2 : 1}px solid ${(c + 1) % bc === 0 ? "var(--ink)" : "var(--line)"}` : undefined,
              borderBottom: r < n - 1 ? `${(r + 1) % br === 0 ? 2 : 1}px solid ${(r + 1) % br === 0 ? "var(--ink)" : "var(--line)"}` : undefined,
            }}
          />
        );
      })}
    </div>
  );
}

function Onboarding() {
  const steps: [string, string, string][] = [
    ["01", "Lancer", "./run.sh"],
    ["02", "Configurer le jeu", "Compte Google · Play Store · ouvrir le Sudoku"],
    ["03", "Donner la main", "./run.sh ready   — ou le bouton PRÊT ici"],
  ];
  return (
    <section className="mt-16 grid gap-14 lg:grid-cols-[1fr_1.1fr]">
      <div>
        <p className="max-w-md text-2xl font-semibold leading-tight">
          Aucune machine ne s’est encore présentée. Le bot se connecte de lui-même, en sortie, dès qu’il démarre.
        </p>
        <div className="code-block mono mt-10 max-w-md">
          <div className="text-[var(--lime)]"># .env (racine du projet)</div>
          <div>BOT_TOKEN=…même valeur que le dashboard…</div>
          <div className="mt-2 text-[var(--lime)]"># puis</div>
          <div>./run.sh</div>
        </div>
      </div>
      <ol>
        {steps.map(([n, title, cmd]) => (
          <li key={n} className="grid grid-cols-[72px_1fr] items-baseline gap-4 border-b border-[var(--line)] py-6">
            <span className="text-4xl font-black tracking-[-0.05em] text-[var(--violet)]">{n}</span>
            <div>
              <div className="text-2xl font-extrabold tracking-[-0.02em]">{title}</div>
              <div className="mono mt-1 text-sm text-[var(--mute)]">{cmd}</div>
            </div>
          </li>
        ))}
      </ol>
    </section>
  );
}

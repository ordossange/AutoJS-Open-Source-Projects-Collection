// Durable Object "Hub" : registre des machines, relais bot ↔ interfaces, API d'hibernation WebSocket.
const MAX_LOGS = 400;

export class Hub {
  constructor(ctx, env) {
    this.ctx = ctx;
    this.env = env;
    this.machines = new Map(); // id → { id, hostname, version, backend, online, last_seen, status, stats, device, config }
    this.logs = new Map(); // id → [entries]
    this.shots = new Map(); // id → dernier screenshot (mémoire uniquement)
    this.ctx.blockConcurrencyWhile(async () => {
      const saved = (await this.ctx.storage.get("machines")) || {};
      for (const [id, m] of Object.entries(saved)) this.machines.set(id, { ...m, online: false });
      for (const ws of this.ctx.getWebSockets()) {
        const tag = this.ctx.getTags(ws).find((t) => t.startsWith("bot:"));
        if (tag) {
          const m = this.machines.get(tag.slice(4));
          if (m) m.online = true;
        }
      }
    });
  }

  async fetch(request) {
    const url = new URL(request.url);
    if (url.pathname === "/machines") {
      return Response.json({ machines: [...this.machines.values()] });
    }
    if (request.headers.get("Upgrade") !== "websocket") return new Response("websocket attendu", { status: 426 });
    const pair = new WebSocketPair();
    const [client, server] = Object.values(pair);
    if (url.pathname === "/bot") {
      const id = url.searchParams.get("machine");
      for (const old of this.ctx.getWebSockets(`bot:${id}`)) old.close(4000, "remplacé par une nouvelle connexion");
      this.ctx.acceptWebSocket(server, [`bot:${id}`]);
      const m = this.machine(id);
      m.online = true;
      m.last_seen = Date.now() / 1000;
      this.broadcastMachine(m);
    } else if (url.pathname === "/ui") {
      this.ctx.acceptWebSocket(server, ["ui"]);
      server.send(JSON.stringify({ type: "snapshot", machines: [...this.machines.values()] }));
      for (const [id, shot] of this.shots) server.send(JSON.stringify({ type: "screenshot", machine_id: id, ...shot }));
      for (const [id, entries] of this.logs) for (const e of entries.slice(-80)) server.send(JSON.stringify({ type: "log", machine_id: id, entry: e }));
    } else {
      return new Response("not found", { status: 404 });
    }
    return new Response(null, { status: 101, webSocket: client });
  }

  machine(id) {
    if (!this.machines.has(id)) this.machines.set(id, { id, online: false, last_seen: 0, status: {}, stats: {}, device: {}, config: null });
    return this.machines.get(id);
  }

  broadcast(obj, except) {
    const msg = JSON.stringify(obj);
    for (const ws of this.ctx.getWebSockets("ui")) {
      if (ws === except) continue;
      try { ws.send(msg); } catch { /* socket fermée */ }
    }
  }

  broadcastMachine(m) {
    this.broadcast({ type: "machine", machine: m });
  }

  async persist() {
    const obj = {};
    for (const [id, m] of this.machines) obj[id] = m;
    await this.ctx.storage.put("machines", obj);
  }

  async webSocketMessage(ws, raw) {
    let msg;
    try { msg = JSON.parse(typeof raw === "string" ? raw : new TextDecoder().decode(raw)); } catch { return; }
    const tags = this.ctx.getTags(ws);
    const botTag = tags.find((t) => t.startsWith("bot:"));
    if (botTag) return this.fromBot(botTag.slice(4), msg);
    if (tags.includes("ui")) return this.fromUi(ws, msg);
  }

  async fromBot(id, env) {
    const m = this.machine(id);
    m.online = true;
    m.last_seen = Date.now() / 1000;
    const d = env.data || {};
    switch (env.type) {
      case "hello":
        Object.assign(m, { hostname: d.hostname, version: d.version, backend: d.backend });
        break;
      case "status": m.status = d; break;
      case "stats": m.stats = d; break;
      case "device": m.device = d; break;
      case "config": m.config = d; break;
      case "screenshot": {
        const shot = { b64: d.b64, w: d.w, h: d.h, src_w: d.src_w, src_h: d.src_h, ts: env.ts };
        this.shots.set(id, shot);
        this.broadcast({ type: "screenshot", machine_id: id, ...shot });
        return;
      }
      case "log": {
        const list = this.logs.get(id) || [];
        list.push(d);
        if (list.length > MAX_LOGS) list.splice(0, list.length - MAX_LOGS);
        this.logs.set(id, list);
        this.broadcast({ type: "log", machine_id: id, entry: d });
        return;
      }
      case "ack":
        this.broadcast({ type: "ack", machine_id: id, ack: d });
        return;
      default:
        return;
    }
    this.broadcastMachine(m);
    if (env.type !== "status") await this.persist();
  }

  async fromUi(ws, msg) {
    if (msg.type !== "command" || !msg.machine_id || !msg.command) return;
    const allowed = ["ready", "pause", "resume", "set_speed", "set_config", "set_screenshot_interval", "request_screenshot", "tap", "swipe", "key", "text", "save_snapshot"];
    if (!allowed.includes(msg.command.type)) return;
    const command = { id: crypto.randomUUID(), type: msg.command.type, payload: msg.command.payload || {} };
    const bots = this.ctx.getWebSockets(`bot:${msg.machine_id}`);
    if (!bots.length) {
      ws.send(JSON.stringify({ type: "ack", machine_id: msg.machine_id, ack: { command_id: command.id, ok: false, error: "machine hors ligne" } }));
      return;
    }
    for (const b of bots) b.send(JSON.stringify({ type: "command", command }));
  }

  async webSocketClose(ws) {
    const botTag = this.ctx.getTags(ws).find((t) => t.startsWith("bot:"));
    if (botTag) {
      const id = botTag.slice(4);
      if (this.ctx.getWebSockets(botTag).filter((s) => s !== ws).length === 0) {
        const m = this.machine(id);
        m.online = false;
        this.broadcastMachine(m);
        await this.persist();
      }
    }
  }

  async webSocketError(ws) {
    await this.webSocketClose(ws);
  }
}

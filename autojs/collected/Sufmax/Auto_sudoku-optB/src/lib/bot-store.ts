import { and, asc, desc, eq, gt, inArray, lt, sql } from "drizzle-orm";
import { db } from "@/db";
import { botCommands, botLogs, machines } from "@/db/schema";

export const COMMAND_TYPES = [
  "ready", "pause", "resume", "set_speed", "set_config", "set_screenshot_interval",
  "request_screenshot", "tap", "swipe", "key", "text", "save_snapshot",
] as const;
export type CommandType = (typeof COMMAND_TYPES)[number];

export interface Envelope {
  v?: number;
  type: string;
  machine_id?: string;
  ts?: number;
  seq?: number;
  data?: Record<string, unknown>;
}

const ONLINE_WINDOW_MS = 15_000;
const MAX_LOGS_PER_MACHINE = 3000;

export function sanitizeMachineId(raw: unknown): string | null {
  if (typeof raw !== "string") return null;
  const id = raw.replace(/[^\w.-]/g, "").slice(0, 64);
  return id.length ? id : null;
}

/** Ingestion d'un lot de messages du bot ; renvoie les commandes à livrer. */
export async function ingest(machineId: string, messages: Envelope[]) {
  const now = new Date();
  const patch: Partial<typeof machines.$inferInsert> = { lastSeen: now };
  const logRows: (typeof botLogs.$inferInsert)[] = [];
  const acks: { id: number; ok: boolean; error: string | null }[] = [];

  for (const m of messages.slice(0, 500)) {
    const d = (m.data ?? {}) as Record<string, unknown>;
    switch (m.type) {
      case "hello":
        patch.hostname = String(d.hostname ?? "");
        patch.version = String(d.version ?? "");
        patch.backend = String(d.backend ?? "");
        break;
      case "status":
        patch.status = d;
        break;
      case "stats":
        patch.stats = d;
        break;
      case "device":
        patch.device = d;
        break;
      case "config":
        patch.config = d;
        break;
      case "screenshot":
        if (typeof d.b64 === "string" && d.b64.length < 4_000_000) {
          patch.screenshot = d.b64;
          patch.screenshotMeta = {
            w: Number(d.w) || 0, h: Number(d.h) || 0, src_w: Number(d.src_w) || 0, src_h: Number(d.src_h) || 0,
          };
          patch.screenshotAt = now;
        }
        break;
      case "log":
        logRows.push({
          machineId,
          ts: new Date(typeof d.ts === "number" ? d.ts * 1000 : Date.now()),
          level: String(d.level ?? "INFO").slice(0, 10),
          logger: String(d.logger ?? "").slice(0, 80),
          msg: String(d.msg ?? "").slice(0, 4000),
          extra: (d.extra as Record<string, unknown>) ?? null,
        });
        break;
      case "ack": {
        const id = Number(d.command_id);
        if (Number.isInteger(id)) acks.push({ id, ok: Boolean(d.ok), error: d.error ? String(d.error) : null });
        break;
      }
      default:
        break;
    }
  }

  await db.insert(machines).values({ id: machineId, ...patch }).onConflictDoUpdate({ target: machines.id, set: patch });

  if (logRows.length) {
    await db.insert(botLogs).values(logRows);
    const [row] = await db.select({ max: sql<number>`max(${botLogs.id})` }).from(botLogs).where(eq(botLogs.machineId, machineId));
    const max = Number(row?.max ?? 0);
    if (max > MAX_LOGS_PER_MACHINE) {
      await db.delete(botLogs).where(and(eq(botLogs.machineId, machineId), lt(botLogs.id, max - MAX_LOGS_PER_MACHINE)));
    }
  }
  for (const ack of acks) {
    await db
      .update(botCommands)
      .set({ status: ack.ok ? "acked" : "failed", error: ack.error, ackedAt: now })
      .where(and(eq(botCommands.id, ack.id), eq(botCommands.machineId, machineId)));
  }

  const pending = await db
    .select()
    .from(botCommands)
    .where(and(eq(botCommands.machineId, machineId), eq(botCommands.status, "pending")))
    .orderBy(asc(botCommands.id))
    .limit(20);
  if (pending.length) {
    await db.update(botCommands).set({ status: "delivered", deliveredAt: now }).where(inArray(botCommands.id, pending.map((c) => c.id)));
  }
  const [machine] = await db.select({ interval: machines.screenshotInterval }).from(machines).where(eq(machines.id, machineId));
  return {
    commands: pending.map((c) => ({ id: String(c.id), type: c.type, payload: c.payload })),
    screenshot_interval: machine?.interval ?? 2,
  };
}

const publicColumns = {
  id: machines.id,
  hostname: machines.hostname,
  version: machines.version,
  backend: machines.backend,
  lastSeen: machines.lastSeen,
  status: machines.status,
  stats: machines.stats,
  device: machines.device,
  screenshotAt: machines.screenshotAt,
  screenshotMeta: machines.screenshotMeta,
  screenshotInterval: machines.screenshotInterval,
};

function withOnline<T extends { lastSeen: Date | null; status: Record<string, unknown> }>(m: T) {
  const fresh = m.lastSeen ? Date.now() - m.lastSeen.getTime() < ONLINE_WINDOW_MS : false;
  return { ...m, online: fresh && m.status?.status !== "offline" };
}

export async function listMachines() {
  const rows = await db.select(publicColumns).from(machines).orderBy(desc(machines.lastSeen));
  return rows.map(withOnline);
}

export async function machineDetail(id: string, afterLogId: number) {
  const [row] = await db.select({ ...publicColumns, config: machines.config }).from(machines).where(eq(machines.id, id));
  if (!row) return null;
  const logs = await db
    .select()
    .from(botLogs)
    .where(and(eq(botLogs.machineId, id), gt(botLogs.id, afterLogId)))
    .orderBy(desc(botLogs.id))
    .limit(200);
  const commands = await db
    .select()
    .from(botCommands)
    .where(eq(botCommands.machineId, id))
    .orderBy(desc(botCommands.id))
    .limit(8);
  return { machine: withOnline(row), logs: logs.reverse(), commands };
}

export async function enqueueCommand(machineId: string, type: CommandType, payload: Record<string, unknown>) {
  if (type === "set_screenshot_interval") {
    const seconds = Math.max(0, Math.min(60, Number(payload.seconds) || 0));
    await db.update(machines).set({ screenshotInterval: seconds }).where(eq(machines.id, machineId));
  }
  const [row] = await db.insert(botCommands).values({ machineId, type, payload }).returning({ id: botCommands.id });
  return row.id;
}

export async function screenshotOf(id: string) {
  const [row] = await db.select({ b64: machines.screenshot }).from(machines).where(eq(machines.id, id));
  return row?.b64 ?? null;
}

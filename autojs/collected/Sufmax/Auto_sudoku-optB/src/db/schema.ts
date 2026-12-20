import {
  bigserial,
  index,
  jsonb,
  pgTable,
  real,
  serial,
  text,
  timestamp,
} from "drizzle-orm/pg-core";

/** Machines (bots) connues du dashboard — architecture multi-machines. */
export const machines = pgTable("machines", {
  id: text("id").primaryKey(),
  hostname: text("hostname"),
  version: text("version"),
  backend: text("backend"),
  lastSeen: timestamp("last_seen", { withTimezone: true }),
  status: jsonb("status").$type<Record<string, unknown>>().notNull().default({}),
  stats: jsonb("stats").$type<Record<string, unknown>>().notNull().default({}),
  device: jsonb("device").$type<Record<string, unknown>>().notNull().default({}),
  config: jsonb("config").$type<Record<string, unknown> | null>(),
  screenshot: text("screenshot"),
  screenshotMeta: jsonb("screenshot_meta").$type<Record<string, number> | null>(),
  screenshotAt: timestamp("screenshot_at", { withTimezone: true }),
  screenshotInterval: real("screenshot_interval").notNull().default(2),
  createdAt: timestamp("created_at", { withTimezone: true }).notNull().defaultNow(),
});

/** Journal transmis par les bots. */
export const botLogs = pgTable(
  "bot_logs",
  {
    id: bigserial("id", { mode: "number" }).primaryKey(),
    machineId: text("machine_id").notNull(),
    ts: timestamp("ts", { withTimezone: true }).notNull(),
    level: text("level").notNull(),
    logger: text("logger").notNull().default(""),
    msg: text("msg").notNull(),
    extra: jsonb("extra").$type<Record<string, unknown>>(),
  },
  (t) => [index("bot_logs_machine_idx").on(t.machineId, t.id)],
);

/** File de commandes dashboard → bot (livrées par /api/bot/sync). */
export const botCommands = pgTable(
  "bot_commands",
  {
    id: serial("id").primaryKey(),
    machineId: text("machine_id").notNull(),
    type: text("type").notNull(),
    payload: jsonb("payload").$type<Record<string, unknown>>().notNull().default({}),
    status: text("status").notNull().default("pending"),
    error: text("error"),
    createdAt: timestamp("created_at", { withTimezone: true }).notNull().defaultNow(),
    deliveredAt: timestamp("delivered_at", { withTimezone: true }),
    ackedAt: timestamp("acked_at", { withTimezone: true }),
  },
  (t) => [index("bot_commands_machine_idx").on(t.machineId, t.status)],
);

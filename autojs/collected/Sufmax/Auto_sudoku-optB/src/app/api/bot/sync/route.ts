import { NextResponse } from "next/server";
import { botTokenValid } from "@/lib/auth";
import { type Envelope, ingest, sanitizeMachineId } from "@/lib/bot-store";

export const dynamic = "force-dynamic";

/** Point de synchronisation du bot (transport HTTP) : lot de messages → commandes en attente. */
export async function POST(request: Request) {
  if (!botTokenValid(request)) {
    return NextResponse.json({ ok: false, error: "unauthorized" }, { status: 401 });
  }
  let body: { machine_id?: unknown; messages?: unknown };
  try {
    body = (await request.json()) as typeof body;
  } catch {
    return NextResponse.json({ ok: false, error: "JSON invalide" }, { status: 400 });
  }
  const machineId = sanitizeMachineId(body.machine_id);
  if (!machineId) return NextResponse.json({ ok: false, error: "machine_id manquant" }, { status: 400 });
  const messages = Array.isArray(body.messages)
    ? (body.messages.filter((m) => m && typeof m === "object" && typeof (m as Envelope).type === "string") as Envelope[])
    : [];
  const result = await ingest(machineId, messages);
  return NextResponse.json({ ok: true, ...result });
}

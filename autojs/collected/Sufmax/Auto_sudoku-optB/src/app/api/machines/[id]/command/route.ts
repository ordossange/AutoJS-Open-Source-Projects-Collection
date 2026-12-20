import { NextResponse } from "next/server";
import { isAuthenticated } from "@/lib/auth";
import { COMMAND_TYPES, type CommandType, enqueueCommand, sanitizeMachineId } from "@/lib/bot-store";

export async function POST(request: Request, { params }: { params: Promise<{ id: string }> }) {
  if (!(await isAuthenticated())) return NextResponse.json({ error: "unauthorized" }, { status: 401 });
  const id = sanitizeMachineId((await params).id);
  if (!id) return NextResponse.json({ error: "id invalide" }, { status: 400 });
  let body: { type?: unknown; payload?: unknown };
  try {
    body = (await request.json()) as typeof body;
  } catch {
    return NextResponse.json({ error: "JSON invalide" }, { status: 400 });
  }
  if (typeof body.type !== "string" || !(COMMAND_TYPES as readonly string[]).includes(body.type)) {
    return NextResponse.json({ error: "commande inconnue" }, { status: 400 });
  }
  const payload = body.payload && typeof body.payload === "object" ? (body.payload as Record<string, unknown>) : {};
  const commandId = await enqueueCommand(id, body.type as CommandType, payload);
  return NextResponse.json({ ok: true, id: commandId });
}

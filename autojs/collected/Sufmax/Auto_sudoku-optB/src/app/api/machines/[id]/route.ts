import { NextResponse } from "next/server";
import { isAuthenticated } from "@/lib/auth";
import { machineDetail, sanitizeMachineId } from "@/lib/bot-store";

export const dynamic = "force-dynamic";

export async function GET(request: Request, { params }: { params: Promise<{ id: string }> }) {
  if (!(await isAuthenticated())) return NextResponse.json({ error: "unauthorized" }, { status: 401 });
  const id = sanitizeMachineId((await params).id);
  if (!id) return NextResponse.json({ error: "id invalide" }, { status: 400 });
  const after = Number(new URL(request.url).searchParams.get("after") || 0) || 0;
  const detail = await machineDetail(id, after);
  if (!detail) return NextResponse.json({ error: "machine inconnue" }, { status: 404 });
  return NextResponse.json(detail);
}

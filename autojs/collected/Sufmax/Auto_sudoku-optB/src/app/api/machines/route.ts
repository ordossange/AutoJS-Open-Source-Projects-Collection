import { NextResponse } from "next/server";
import { isAuthenticated } from "@/lib/auth";
import { listMachines } from "@/lib/bot-store";

export const dynamic = "force-dynamic";

export async function GET() {
  if (!(await isAuthenticated())) return NextResponse.json({ error: "unauthorized" }, { status: 401 });
  return NextResponse.json({ machines: await listMachines() });
}

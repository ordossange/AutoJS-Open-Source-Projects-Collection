import { NextResponse } from "next/server";
import { getInstructions, saveInstructions } from "@/lib/data";
import type { Instruction } from "@/lib/types";

export async function GET() {
  return NextResponse.json({ instructions: await getInstructions() });
}

export async function PUT(request: Request) {
  const body = (await request.json()) as { instructions?: unknown };
  if (!Array.isArray(body.instructions)) {
    return NextResponse.json({ error: "Invalid body" }, { status: 400 });
  }
  const clean: Instruction[] = (
    body.instructions as Partial<Instruction>[]
  )
    .filter((i) => typeof i?.text === "string" && i.text.trim())
    .map((i) => ({
      id: typeof i.id === "string" && i.id ? i.id : crypto.randomUUID(),
      text: (i.text as string).trim(),
      enabled: i.enabled !== false,
    }));
  await saveInstructions(clean);
  return NextResponse.json({ instructions: clean });
}
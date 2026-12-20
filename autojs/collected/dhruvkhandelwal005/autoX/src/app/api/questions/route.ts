import { NextResponse } from "next/server";
import { addQuestions, deleteQuestion, getQuestions } from "@/lib/data";
import { extractQuestions } from "@/lib/groq";

function norm(s: string) {
  return s.toLowerCase().replace(/\s+/g, " ").trim();
}

export async function GET() {
  return NextResponse.json({ questions: await getQuestions() });
}

export async function POST(request: Request) {
  try {
    const body = (await request.json()) as { raw?: unknown };
    const raw = typeof body.raw === "string" ? body.raw : "";
    if (!raw.trim()) {
      return NextResponse.json({ error: "Empty input" }, { status: 400 });
    }

    const extracted = await extractQuestions(raw);
    const existing = new Set((await getQuestions()).map((q) => norm(q.question)));
    const fresh = extracted.filter((q) => !existing.has(norm(q)));
    const added = fresh.length ? await addQuestions(fresh) : [];

    return NextResponse.json({
      added,
      found: extracted.length,
      skipped: extracted.length - fresh.length,
    });
  } catch (e) {
    return NextResponse.json(
      { error: e instanceof Error ? e.message : "Extraction failed" },
      { status: 500 }
    );
  }
}

export async function DELETE(request: Request) {
  const id = new URL(request.url).searchParams.get("id");
  if (!id) return NextResponse.json({ error: "Missing id" }, { status: 400 });
  await deleteQuestion(id);
  return NextResponse.json({ ok: true });
}
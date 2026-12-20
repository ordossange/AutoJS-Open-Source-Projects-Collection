import { NextResponse } from "next/server";
import { readJson, writeJson, removeFile } from "@/lib/storage";

export async function GET() {
  try {
    await writeJson("test/hello.json", { ok: true, time: Date.now() });
    const data = await readJson("test/hello.json", null);
    await removeFile("test/hello.json");
    return NextResponse.json({ success: true, data });
  } catch (e) {
    return NextResponse.json(
      { success: false, error: String(e) },
      { status: 500 }
    );
  }
}
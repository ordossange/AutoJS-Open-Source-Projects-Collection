import { NextResponse } from "next/server";
import { deletePost, getPostsPage } from "@/lib/data";

const ID_PATTERN = /^[0-9a-f-]{36}$/;

export async function GET(request: Request) {
  const { searchParams } = new URL(request.url);
  const offset = Math.max(Number(searchParams.get("offset")) || 0, 0);
  const limit = Math.min(
    Math.max(Number(searchParams.get("limit")) || 5, 1),
    10
  );
  const page = await getPostsPage(offset, limit);
  return NextResponse.json(page);
}

export async function DELETE(request: Request) {
  try {
    const id = new URL(request.url).searchParams.get("id");
    if (!id || !ID_PATTERN.test(id)) {
      return NextResponse.json({ error: "Invalid id" }, { status: 400 });
    }
    await deletePost(id);
    return NextResponse.json({ ok: true });
  } catch (e) {
    return NextResponse.json(
      { error: e instanceof Error ? e.message : "Delete failed" },
      { status: 500 }
    );
  }
}
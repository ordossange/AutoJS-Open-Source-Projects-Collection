import { NextResponse } from "next/server";
import { readBinary } from "@/lib/storage";

const PATTERN = /^posts\/[0-9a-f-]{36}\/slide-[1-4]\.png$/;

export async function GET(request: Request) {
  const { searchParams } = new URL(request.url);
  const pathname = searchParams.get("pathname");
  if (!pathname || !PATTERN.test(pathname)) {
    return NextResponse.json({ error: "Invalid pathname" }, { status: 400 });
  }

  const result = await readBinary(pathname);
  if (!result) return new NextResponse("Not found", { status: 404 });

  const headers: Record<string, string> = {
    "Content-Type": "image/png",
    "Cache-Control": "private, max-age=3600",
    "X-Content-Type-Options": "nosniff",
  };
  if (searchParams.get("download")) {
    headers["Content-Disposition"] =
      `attachment; filename="${pathname.split("/").pop()}"`;
  }
  return new NextResponse(result.stream, { headers });
}
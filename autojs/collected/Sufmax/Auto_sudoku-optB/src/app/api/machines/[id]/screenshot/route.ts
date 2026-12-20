import { isAuthenticated } from "@/lib/auth";
import { sanitizeMachineId, screenshotOf } from "@/lib/bot-store";

export const dynamic = "force-dynamic";

export async function GET(_request: Request, { params }: { params: Promise<{ id: string }> }) {
  if (!(await isAuthenticated())) return new Response("unauthorized", { status: 401 });
  const id = sanitizeMachineId((await params).id);
  if (!id) return new Response("id invalide", { status: 400 });
  const b64 = await screenshotOf(id);
  if (!b64) return new Response("aucune capture", { status: 404 });
  return new Response(new Uint8Array(Buffer.from(b64, "base64")), {
    headers: { "Content-Type": "image/jpeg", "Cache-Control": "no-store" },
  });
}

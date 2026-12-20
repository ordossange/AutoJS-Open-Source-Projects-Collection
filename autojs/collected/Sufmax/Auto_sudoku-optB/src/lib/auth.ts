import crypto from "node:crypto";
import { cookies } from "next/headers";

export const SESSION_COOKIE = "sa_session";
const SESSION_TTL_S = 7 * 24 * 3600;

/** Mot de passe unique, lu dans l'environnement (.env : DASHBOARD_PASSWORD). */
function dashboardPassword(): string {
  return process.env.DASHBOARD_PASSWORD || "sudoku-automate";
}

function sessionSecret(): string {
  return process.env.SESSION_SECRET || `derived:${dashboardPassword()}`;
}

function sign(data: string): string {
  return crypto.createHmac("sha256", sessionSecret()).update(data).digest("base64url");
}

function safeEqual(a: string, b: string): boolean {
  const ha = crypto.createHash("sha256").update(a).digest();
  const hb = crypto.createHash("sha256").update(b).digest();
  return crypto.timingSafeEqual(ha, hb);
}

export function checkPassword(input: string): boolean {
  return safeEqual(input, dashboardPassword());
}

export function createSession(): { token: string; maxAge: number } {
  const payload = Buffer.from(JSON.stringify({ exp: Math.floor(Date.now() / 1000) + SESSION_TTL_S })).toString("base64url");
  return { token: `${payload}.${sign(payload)}`, maxAge: SESSION_TTL_S };
}

export function verifySession(token: string | undefined): boolean {
  if (!token) return false;
  const [payload, sig] = token.split(".");
  if (!payload || !sig || !safeEqual(sig, sign(payload))) return false;
  try {
    const data = JSON.parse(Buffer.from(payload, "base64url").toString("utf8")) as { exp?: number };
    return typeof data.exp === "number" && data.exp > Date.now() / 1000;
  } catch {
    return false;
  }
}

export async function isAuthenticated(): Promise<boolean> {
  const store = await cookies();
  return verifySession(store.get(SESSION_COOKIE)?.value);
}

/** Jeton partagé du bot (.env : BOT_TOKEN). */
export function botTokenValid(request: Request): boolean {
  const expected = process.env.BOT_TOKEN || "dev-bot-token";
  const header = request.headers.get("authorization") || "";
  const token = header.startsWith("Bearer ") ? header.slice(7) : "";
  return token.length > 0 && safeEqual(token, expected);
}

export function isHttps(request: Request): boolean {
  const proto = request.headers.get("x-forwarded-proto");
  if (proto) return proto.split(",")[0].trim() === "https";
  return new URL(request.url).protocol === "https:";
}

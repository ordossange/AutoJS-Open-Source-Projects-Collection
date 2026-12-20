// Cloudflare Worker — routage, authentification (mot de passe unique → cookie signé HMAC),
// relais vers le Durable Object "Hub" (état temps réel + WebSockets).
import { Hub } from "./hub.js";
import { loginPage, dashboardPage } from "./ui.js";

export { Hub };

const COOKIE = "sa_session";
const enc = new TextEncoder();

function b64url(bytes) {
  let s = "";
  for (const b of new Uint8Array(bytes)) s += String.fromCharCode(b);
  return btoa(s).replace(/\+/g, "-").replace(/\//g, "_").replace(/=+$/, "");
}

async function hmac(secret, data) {
  const key = await crypto.subtle.importKey("raw", enc.encode(secret), { name: "HMAC", hash: "SHA-256" }, false, ["sign"]);
  return b64url(await crypto.subtle.sign("HMAC", key, enc.encode(data)));
}

/** Comparaison à temps constant (via HMAC des deux valeurs). */
async function safeEqual(a, b, secret) {
  const [x, y] = await Promise.all([hmac(secret, String(a)), hmac(secret, String(b))]);
  if (x.length !== y.length) return false;
  let diff = 0;
  for (let i = 0; i < x.length; i++) diff |= x.charCodeAt(i) ^ y.charCodeAt(i);
  return diff === 0;
}

function secretOf(env) {
  if (!env.DASHBOARD_PASSWORD) throw new Error("Secret DASHBOARD_PASSWORD manquant");
  return env.SESSION_SECRET || `derived:${env.DASHBOARD_PASSWORD}`;
}

async function makeSession(env) {
  const exp = Math.floor(Date.now() / 1000) + Number(env.SESSION_TTL_S || 604800);
  const payload = b64url(enc.encode(JSON.stringify({ exp })));
  return `${payload}.${await hmac(secretOf(env), payload)}`;
}

async function validSession(request, env) {
  const cookie = request.headers.get("Cookie") || "";
  const m = cookie.match(new RegExp(`(?:^|;\\s*)${COOKIE}=([^;]+)`));
  if (!m) return false;
  const [payload, sig] = m[1].split(".");
  if (!payload || !sig) return false;
  if (!(await safeEqual(sig, await hmac(secretOf(env), payload), secretOf(env)))) return false;
  try {
    const json = JSON.parse(atob(payload.replace(/-/g, "+").replace(/_/g, "/")));
    return typeof json.exp === "number" && json.exp > Date.now() / 1000;
  } catch {
    return false;
  }
}

function html(body, status = 200, extra = {}) {
  return new Response(body, {
    status,
    headers: {
      "Content-Type": "text/html; charset=utf-8",
      "Cache-Control": "no-store",
      "X-Frame-Options": "DENY",
      "Referrer-Policy": "no-referrer",
      ...extra,
    },
  });
}

function hub(env) {
  return env.HUB.get(env.HUB.idFromName("global"));
}

export default {
  async fetch(request, env) {
    const url = new URL(request.url);
    // HTTPS uniquement (sauf développement local)
    if (url.protocol === "http:" && !["localhost", "127.0.0.1"].includes(url.hostname)) {
      url.protocol = "https:";
      return Response.redirect(url.toString(), 301);
    }
    const secure = url.protocol === "https:" ? "; Secure" : "";

    if (url.pathname === "/login" && request.method === "GET") return html(loginPage(""));
    if (url.pathname === "/login" && request.method === "POST") {
      const form = await request.formData();
      const ok = await safeEqual(form.get("password") || "", env.DASHBOARD_PASSWORD || "", secretOf(env));
      if (!ok) {
        await new Promise((r) => setTimeout(r, 800)); // freine la force brute
        return html(loginPage("Mot de passe incorrect."), 401);
      }
      const token = await makeSession(env);
      return new Response(null, {
        status: 303,
        headers: {
          Location: "/",
          "Set-Cookie": `${COOKIE}=${token}; HttpOnly; SameSite=Strict; Path=/; Max-Age=${env.SESSION_TTL_S || 604800}${secure}`,
        },
      });
    }
    if (url.pathname === "/logout") {
      return new Response(null, { status: 303, headers: { Location: "/login", "Set-Cookie": `${COOKIE}=; Path=/; Max-Age=0${secure}` } });
    }
    if (url.pathname === "/health") return new Response("ok");

    // Connexion du bot (sortante depuis le VPS) : jeton partagé
    if (url.pathname === "/ws/bot") {
      const auth = request.headers.get("Authorization") || "";
      const token = auth.startsWith("Bearer ") ? auth.slice(7) : "";
      if (!env.BOT_TOKEN || !(await safeEqual(token, env.BOT_TOKEN, secretOf(env)))) return new Response("unauthorized", { status: 401 });
      const machine = (url.searchParams.get("machine") || "").replace(/[^\w.-]/g, "").slice(0, 64);
      if (!machine) return new Response("machine manquante", { status: 400 });
      const fwd = new URL(request.url);
      fwd.pathname = "/bot";
      fwd.search = `?machine=${encodeURIComponent(machine)}`;
      return hub(env).fetch(new Request(fwd.toString(), request));
    }

    // Tout le reste exige une session
    if (!(await validSession(request, env))) {
      if (url.pathname.startsWith("/ws/") || url.pathname.startsWith("/api/")) return new Response("unauthorized", { status: 401 });
      return Response.redirect(new URL("/login", url).toString(), 302);
    }
    if (url.pathname === "/" || url.pathname === "/index.html") return html(dashboardPage());
    if (url.pathname === "/ws/ui") {
      const fwd = new URL(request.url);
      fwd.pathname = "/ui";
      return hub(env).fetch(new Request(fwd.toString(), request));
    }
    if (url.pathname === "/api/machines") {
      const fwd = new URL(request.url);
      fwd.pathname = "/machines";
      return hub(env).fetch(new Request(fwd.toString(), request));
    }
    return new Response("not found", { status: 404 });
  },
};

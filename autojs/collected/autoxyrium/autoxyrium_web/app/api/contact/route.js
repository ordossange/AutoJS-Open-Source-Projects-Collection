import { NextResponse } from "next/server";
import { SITE } from "@/lib/site";

export const runtime = "nodejs";

const CATEGORIES = new Map(SITE.enquiryCategories.map((c) => [c.value, c.label]));
const EMAIL_RE = /^[^\s@]+@[^\s@]+\.[^\s@]{2,}$/;

// Best-effort limiter (per server instance). Real protection is the honeypot, timing check and validation.
const hits = new Map();
function limited(ip) {
  const now = Date.now();
  const recent = (hits.get(ip) ?? []).filter((t) => now - t < 60 * 60 * 1000);
  if (recent.length >= 5) return true;
  recent.push(now);
  hits.set(ip, recent);
  if (hits.size > 5000) hits.clear();
  return false;
}

const clean = (v, max) => String(v ?? "").replace(/[\u0000-\u0008\u000B\u000C\u000E-\u001F]/g, "").trim().slice(0, max);
const oneLine = (v) => v.replace(/[\r\n]+/g, " ");

export async function POST(request) {
  let body;
  try {
    body = await request.json();
  } catch {
    return NextResponse.json({ error: "Invalid request." }, { status: 400 });
  }

  // Spam traps: bots fill the hidden field and submit instantly.
  if (body.website) return NextResponse.json({ ok: true });
  if (typeof body.elapsed === "number" && body.elapsed < 2500) {
    return NextResponse.json({ error: "That was very quick. Please check your message and try again." }, { status: 429 });
  }

  const ip = request.headers.get("x-forwarded-for")?.split(",")[0].trim() || "unknown";
  if (limited(ip)) {
    return NextResponse.json({ error: "Too many messages from this connection. Please try again later, or email directly." }, { status: 429 });
  }

  const name = clean(body.name, 100);
  const email = clean(body.email, 200);
  const organisation = clean(body.organisation, 150);
  const category = clean(body.category, 40);
  const message = clean(body.message, 5000);

  const errors = {};
  if (!name) errors.name = "Enter your name.";
  if (!EMAIL_RE.test(email)) errors.email = "Enter a valid email address.";
  if (!CATEGORIES.has(category)) errors.category = "Choose what your enquiry is about.";
  if (message.length < 10) errors.message = "Write at least a sentence so I know how to help.";
  if (Object.keys(errors).length) return NextResponse.json({ error: "Please fix the highlighted fields.", errors }, { status: 400 });

  const key = process.env.RESEND_API_KEY;
  if (!key) {
    console.error("Contact form: RESEND_API_KEY is not set.");
    return NextResponse.json({ error: "The form is not available right now. Please email directly.", fallback: true }, { status: 503 });
  }

  const label = CATEGORIES.get(category);
  const res = await fetch("https://api.resend.com/emails", {
    method: "POST",
    headers: { Authorization: `Bearer ${key}`, "Content-Type": "application/json" },
    body: JSON.stringify({
      from: process.env.CONTACT_FROM || `AutoXyrium Website <noreply@autoxyrium.com>`,
      to: [process.env.CONTACT_TO || SITE.emails.desk],
      reply_to: email,
      subject: oneLine(`[${label}] ${name}`),
      text: `Name: ${oneLine(name)}\nEmail: ${email}\nOrganisation: ${oneLine(organisation) || "-"}\nCategory: ${label}\n\n${message}\n`,
    }),
  }).catch(() => null);

  if (!res || !res.ok) {
    console.error("Contact form: send failed", res?.status);
    return NextResponse.json({ error: "Your message could not be sent. Please email directly.", fallback: true }, { status: 502 });
  }
  return NextResponse.json({ ok: true });
}

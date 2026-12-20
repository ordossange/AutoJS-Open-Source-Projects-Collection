"use client";

import { useRef, useState } from "react";
import { Send } from "lucide-react";
import { SITE } from "@/lib/site";

const field = "w-full bg-panel border border-line px-3 text-paper placeholder:text-muted focus:border-signal outline-none";

export function ContactForm({ initialCategory = "" }) {
  const loaded = useRef(Date.now());
  const [state, setState] = useState({ status: "idle", message: "", errors: {} });
  const sending = state.status === "sending";

  async function onSubmit(e) {
    e.preventDefault();
    const form = new FormData(e.currentTarget);
    const payload = Object.fromEntries(form.entries());
    payload.elapsed = Date.now() - loaded.current;
    setState({ status: "sending", message: "", errors: {} });
    try {
      const res = await fetch("/api/contact", { method: "POST", headers: { "Content-Type": "application/json" }, body: JSON.stringify(payload) });
      const data = await res.json().catch(() => ({}));
      if (res.ok) {
        e.currentTarget.reset();
        setState({ status: "success", message: "Message sent. AutoXyrium will reply from one of its company addresses.", errors: {} });
      } else {
        setState({ status: "error", message: data.error || "Something went wrong. Please try again.", errors: data.errors || {}, fallback: data.fallback });
      }
    } catch {
      setState({ status: "error", message: "Network problem. Check your connection and try again, or email directly.", errors: {}, fallback: true });
    }
  }

  const err = (k) => state.errors[k];
  const describe = (k) => (err(k) ? `${k}-err` : undefined);

  return (
    <form onSubmit={onSubmit} noValidate className="space-y-5">
      <div className="grid sm:grid-cols-2 gap-5">
        <div>
          <label htmlFor="name" className="block text-sm mb-1">Name</label>
          <input id="name" name="name" required maxLength={100} autoComplete="name" className={`${field} h-12`} aria-invalid={!!err("name")} aria-describedby={describe("name")} />
          {err("name") ? <p id="name-err" className="mt-1 text-sm text-signal">{err("name")}</p> : null}
        </div>
        <div>
          <label htmlFor="email" className="block text-sm mb-1">Email address</label>
          <input id="email" name="email" type="email" required maxLength={200} autoComplete="email" className={`${field} h-12`} aria-invalid={!!err("email")} aria-describedby={describe("email")} />
          {err("email") ? <p id="email-err" className="mt-1 text-sm text-signal">{err("email")}</p> : null}
        </div>
      </div>

      <div className="grid sm:grid-cols-2 gap-5">
        <div>
          <label htmlFor="organisation" className="block text-sm mb-1">Organisation <span className="text-muted">(optional)</span></label>
          <input id="organisation" name="organisation" maxLength={150} autoComplete="organization" className={`${field} h-12`} />
        </div>
        <div>
          <label htmlFor="category" className="block text-sm mb-1">What is this about?</label>
          <select id="category" name="category" required defaultValue={initialCategory} className={`${field} h-12`} aria-invalid={!!err("category")} aria-describedby={describe("category")}>
            <option value="" disabled>Choose a category</option>
            {SITE.enquiryCategories.map((c) => (<option key={c.value} value={c.value}>{c.label}</option>))}
          </select>
          {err("category") ? <p id="category-err" className="mt-1 text-sm text-signal">{err("category")}</p> : null}
        </div>
      </div>

      <div>
        <label htmlFor="message" className="block text-sm mb-1">Message</label>
        <textarea id="message" name="message" required rows={7} maxLength={5000} className={`${field} py-3`} aria-invalid={!!err("message")} aria-describedby={describe("message")} />
        {err("message") ? <p id="message-err" className="mt-1 text-sm text-signal">{err("message")}</p> : null}
      </div>

      {/* Honeypot: hidden from people, irresistible to bots */}
      <div aria-hidden="true" className="absolute -left-[9999px] h-0 w-0 overflow-hidden">
        <label>Leave this empty<input type="text" name="website" tabIndex={-1} autoComplete="off" /></label>
      </div>

      <button type="submit" className="btn" disabled={sending}>{sending ? "Sending" : "Send message"} <Send className="w-4 h-4" /></button>

      <div aria-live="polite" role="status">
        {state.status === "success" ? <p className="border border-signal text-signal p-4">{state.message}</p> : null}
        {state.status === "error" ? (
          <p className="border border-line p-4 text-paper">
            {state.message}{state.fallback ? <> You can reach me at <a className="link-u text-signal" href={`mailto:${SITE.emails.desk}`}>{SITE.emails.desk}</a>.</> : null}
          </p>
        ) : null}
      </div>
    </form>
  );
}

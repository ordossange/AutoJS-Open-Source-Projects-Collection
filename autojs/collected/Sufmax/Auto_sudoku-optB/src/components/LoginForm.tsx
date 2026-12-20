"use client";

import { useState, type FormEvent } from "react";

export default function LoginForm() {
  const [password, setPassword] = useState("");
  const [error, setError] = useState<string | null>(null);
  const [busy, setBusy] = useState(false);

  async function submit(e: FormEvent) {
    e.preventDefault();
    setBusy(true);
    setError(null);
    try {
      const res = await fetch("/api/auth/login", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ password }),
      });
      if (res.ok) {
        window.location.href = "/";
        return;
      }
      const data = (await res.json().catch(() => ({}))) as { error?: string };
      setError(data.error ?? "Connexion refusée");
    } catch {
      setError("Serveur injoignable");
    } finally {
      setBusy(false);
    }
  }

  return (
    <form onSubmit={submit} className="flex flex-col gap-4">
      <label className="label" htmlFor="password">
        Mot de passe
      </label>
      <input
        id="password"
        type="password"
        autoFocus
        required
        autoComplete="current-password"
        value={password}
        onChange={(e) => setPassword(e.target.value)}
        className="field w-full text-lg"
        placeholder="••••••••••"
      />
      <div className="flex items-center gap-5">
        <button type="submit" className="btn btn-primary" disabled={busy}>
          {busy ? "Vérification" : "Entrer"} <span className="arrow">→</span>
        </button>
        {error && <span className="text-sm font-bold text-[var(--danger)]">{error}</span>}
      </div>
    </form>
  );
}

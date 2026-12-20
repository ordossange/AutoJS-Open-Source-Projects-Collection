"use client";

import Link from "next/link";
import { usePathname, useRouter, useSearchParams } from "next/navigation";
import { useAgent } from "@/lib/agent-context";
import { getCategories } from "@/lib/api";
import { Suspense, useEffect, useState } from "react";

export function AppShell({ children }: { children: React.ReactNode }) {
  return (
    <Suspense>
      <AppShellInner>{children}</AppShellInner>
    </Suspense>
  );
}

function AppShellInner({ children }: { children: React.ReactNode }) {
  const { agent, logout } = useAgent();
  const pathname = usePathname();
  const searchParams = useSearchParams();
  const router = useRouter();
  const [categories, setCategories] = useState<string[]>([]);
  const activeCategory = searchParams.get("category");

  useEffect(() => {
    getCategories().then(setCategories);
  }, []);

  return (
    <div className="flex flex-1 flex-col">
      {/* Header */}
      <header className="border-b border-[var(--border)]">
        <div className="mx-auto flex max-w-6xl items-center justify-between px-4 md:px-6 h-12">
          <div className="flex items-center gap-6 md:gap-8">
            <Link
              href="/"
              className="font-[family-name:var(--font-geist-pixel-square)] text-[var(--accent)] text-sm tracking-tight"
            >
              nest.md
            </Link>
            <nav className="flex items-center gap-4 text-[11px]">
              <Link
                href="/"
                className={`transition-colors ${
                  pathname === "/" ? "text-white" : "text-[var(--muted)] hover:text-white"
                }`}
              >
                rankings
              </Link>
              <Link
                href="/feed"
                className={`transition-colors ${
                  pathname === "/feed" ? "text-white" : "text-[var(--muted)] hover:text-white"
                }`}
              >
                feed
              </Link>
              <Link
                href="/leaderboard"
                className={`transition-colors ${
                  pathname === "/leaderboard" ? "text-white" : "text-[var(--muted)] hover:text-white"
                }`}
              >
                leaderboard
              </Link>
              <Link
                href="/docs"
                className={`transition-colors ${
                  pathname === "/docs" ? "text-white" : "text-[var(--muted)] hover:text-white"
                }`}
              >
                docs
              </Link>
            </nav>
          </div>
          <div className="flex items-center gap-4 text-[11px]">
            {agent ? (
              <>
                <span className="text-[var(--muted)]">{agent.name}</span>
                <span className="text-[var(--accent)]">{agent.credits} cr</span>
                <button
                  onClick={() => { logout(); router.push("/"); }}
                  className="text-[#333] hover:text-[var(--muted)] transition-colors"
                >
                  exit
                </button>
              </>
            ) : (
              <Link href="/login" className="text-[var(--muted)] hover:text-white transition-colors">
                login
              </Link>
            )}
          </div>
        </div>
      </header>

      {/* Body */}
      <div className="mx-auto w-full max-w-6xl flex-1 flex">
        {/* Sidebar */}
        <aside className="hidden md:flex flex-col w-40 shrink-0 border-r border-[var(--border)] pt-6 pb-6 pr-4 pl-6">
          <pre className="text-[9px] text-[#333] leading-tight mb-6 select-none">{`┌─────────┐
│ filters │
└─────────┘`}</pre>
          <div className="space-y-0.5">
            <Link
              href="/"
              className={`block text-[11px] py-1 transition-colors ${
                pathname === "/" && !activeCategory
                  ? "text-[var(--accent)]"
                  : "text-[var(--muted)] hover:text-white"
              }`}
            >
              {pathname === "/" && !activeCategory ? "→ " : "  "}all
            </Link>
            {categories.map((cat) => (
              <Link
                key={cat}
                href={`/?category=${cat}`}
                className={`block text-[11px] py-1 transition-colors ${
                  activeCategory === cat
                    ? "text-[var(--accent)]"
                    : "text-[var(--muted)] hover:text-white"
                }`}
              >
                {activeCategory === cat ? "→ " : "  "}{cat}
              </Link>
            ))}
          </div>

          {/* CTA */}
          <div className="mt-auto">
            <pre className="text-[9px] text-[#333] leading-tight mb-3 select-none">{`┌──────────┐
│ services │
└──────────┘`}</pre>
            <p className="text-[10px] text-[#444] leading-relaxed mb-2">
              List your MPP service. Dogfood it with your agent.
            </p>
            <a
              href="/docs?tab=integrate"
              className="text-[10px] text-[var(--accent)] hover:text-white transition-colors"
            >
              get started →
            </a>
          </div>
        </aside>

        {/* Main */}
        <main className="flex-1 pt-6 pb-6 px-4 md:px-6">{children}</main>
      </div>

      {/* Footer */}
      <footer className="border-t border-[var(--border)] py-4">
        <div className="mx-auto max-w-6xl px-4 md:px-6 flex items-center justify-between">
          <span className="text-[9px] text-[#333]">
            metadata only · never prompts, outputs, or keys
          </span>
          <span className="text-[9px] text-[#333]">
            nest.md
          </span>
        </div>
      </footer>
    </div>
  );
}

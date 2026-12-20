"use client";

import { useState } from "react";
import Link from "next/link";
import { usePathname } from "next/navigation";
import { Menu, X } from "lucide-react";
import { Mark } from "@/components/Mark";
import { SITE } from "@/lib/site";

export function SiteHeader() {
  const [open, setOpen] = useState(false);
  const path = usePathname();
  const active = (href) => path === href || path.startsWith(href + "/");

  return (
    <header className="sticky top-0 z-50 bg-ink/95 border-b border-line">
      <div className="container-shell h-16 flex items-center justify-between">
        <Link href="/" className="flex items-center gap-3" aria-label="AutoXyrium, home" onClick={() => setOpen(false)}>
          <Mark />
          <span className="leading-none">
            <span className="block font-display font-bold text-lg" style={{ fontStretch: "110%" }}>AutoXyrium</span>
            <span className="hidden sm:block tag mt-1 text-[0.68rem]">Intelligence, made intimate.</span>
          </span>
        </Link>

        <nav className="hidden lg:flex items-center gap-6 text-sm" aria-label="Main">
          {SITE.nav.map((n) => (
            <Link key={n.href} href={n.href} aria-current={active(n.href) ? "page" : undefined}
              className={`py-1 border-b-2 transition-colors ${active(n.href) ? "border-signal text-paper" : "border-transparent text-muted hover:text-paper"}`}>
              {n.label}
            </Link>
          ))}
        </nav>

        <button type="button" className="lg:hidden p-2 -mr-2" aria-expanded={open} aria-controls="mobile-nav" aria-label={open ? "Close menu" : "Open menu"} onClick={() => setOpen((o) => !o)}>
          {open ? <X className="w-6 h-6" /> : <Menu className="w-6 h-6" />}
        </button>
      </div>

      {open ? (
        <nav id="mobile-nav" className="lg:hidden border-t border-line bg-ink" aria-label="Mobile">
          <ul className="container-shell py-3">
            {SITE.nav.map((n) => (
              <li key={n.href}>
                <Link href={n.href} onClick={() => setOpen(false)} className={`block py-3 text-lg border-b border-soft ${active(n.href) ? "text-signal" : "text-paper"}`}>
                  {n.label}
                </Link>
              </li>
            ))}
          </ul>
        </nav>
      ) : null}
    </header>
  );
}

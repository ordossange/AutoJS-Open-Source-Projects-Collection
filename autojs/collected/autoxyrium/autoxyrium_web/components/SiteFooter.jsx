import Link from "next/link";
import { Mark } from "@/components/Mark";
import { SITE } from "@/lib/site";

function Links({ items }) {
  return (
    <ul className="flex flex-wrap gap-x-4 gap-y-1 text-sm">
      {items.map((s) => (
        <li key={s.href}>
          <a href={s.href} target="_blank" rel="noopener noreferrer" className="link-u text-paper">{s.label}</a>
        </li>
      ))}
    </ul>
  );
}

// Laid out like the title block in the corner of an engineering drawing.
export function SiteFooter() {
  return (
    <footer className="mt-24 border-t border-line">
      <div className="container-shell py-12">
        <div className="frame grid md:grid-cols-[1.2fr_1fr_1fr]">
          <div className="p-6 md:border-r border-line">
            <div className="flex items-center gap-3"><Mark /><p className="font-display font-bold text-lg" style={{ fontStretch: "110%" }}>AutoXyrium</p></div>
            <p className="mt-3 text-sm text-muted max-w-xs">Intelligence, made intimate. A technology and product innovation company building personalised intelligent products. Founded by Thuh Mukangamwi.</p>
            <ul className="mt-4 text-sm space-y-1">
              <li><a className="link-u" href={`mailto:${SITE.emails.desk}`}>{SITE.emails.desk}</a></li>
              <li><a className="link-u" href={`mailto:${SITE.emails.thuh}`}>{SITE.emails.thuh}</a></li>
            </ul>
          </div>

          <div className="p-6 border-t md:border-t-0 md:border-r border-line">
            <p className="tag">Sheets</p>
            <ul className="mt-3 space-y-1 text-sm">
              <li><Link className="link-u" href="/">Home</Link></li>
              {SITE.nav.map((n) => (<li key={n.href}><Link className="link-u" href={n.href}>{n.label}</Link></li>))}
            </ul>
          </div>

          <div className="p-6 border-t md:border-t-0 border-line space-y-5">
            <div><p className="tag mb-2">AutoXyrium</p><Links items={SITE.socials.autoxyrium} /></div>
            <div><p className="tag mb-2">Founder (Thuh)</p><Links items={SITE.socials.thuh} /></div>
          </div>
        </div>

        <div className="mt-6 flex flex-col md:flex-row justify-between gap-3 text-xs text-muted">
          <p>&copy; {new Date().getFullYear()} AutoXyrium (Pty) Ltd. Made in South Africa.</p>
          <ul className="flex flex-wrap gap-x-4 gap-y-1">
            <li><Link className="link-u" href="/privacy-autoxyrium">Privacy</Link></li>
            <li><Link className="link-u" href="/terms">Seshly terms</Link></li>
            <li><Link className="link-u" href="/refund-policy">Refunds</Link></li>
            <li><Link className="link-u" href="/account-deletion">Account deletion</Link></li>
            <li><Link className="link-u" href="/seshly">Seshly</Link></li>
          </ul>
        </div>
      </div>
    </footer>
  );
}

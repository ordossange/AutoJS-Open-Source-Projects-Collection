import Link from "next/link";
import { ArrowUpRight } from "lucide-react";

export function PageHead({ kicker, title, children }) {
  return (
    <section className="relative border-b border-line">
      <div className="absolute inset-0 grid-paper pointer-events-none" aria-hidden="true" />
      <div className="container-shell relative pt-16 pb-14 sm:pt-24 sm:pb-20">
        {kicker ? <p className="tag mb-5">{kicker}</p> : null}
        <h1 className="display text-4xl sm:text-6xl max-w-4xl">{title}</h1>
        {children ? <div className="mt-6 max-w-2xl text-lg text-[#c3cfd7]">{children}</div> : null}
      </div>
    </section>
  );
}

const STATE_STYLE = {
  "in-development": "text-signal border-signal",
  designed: "text-paper border-muted",
  planned: "text-muted border-line",
  implemented: "text-signal border-signal",
  "earlier-venture": "text-muted border-line",
  live: "text-signal border-signal",
  concept: "text-paper border-muted border-dashed",
  future: "text-muted border-line border-dashed",
};

export function Status({ state, children }) {
  return <span className={`tag inline-block border px-2 py-0.5 ${STATE_STYLE[state] ?? "text-muted border-line"}`}>{children}</span>;
}

export function TextLink({ href, children, external }) {
  const cls = "inline-flex items-center gap-1 text-signal link-u";
  return external ? (
    <a href={href} target="_blank" rel="noopener noreferrer" className={cls}>{children}<ArrowUpRight className="w-4 h-4" /></a>
  ) : (
    <Link href={href} className={cls}>{children}<ArrowUpRight className="w-4 h-4" /></Link>
  );
}

export function Section({ id, className = "", children }) {
  return (
    <section id={id} className={`border-b border-line ${className}`}>
      <div className="container-shell py-16 sm:py-24">{children}</div>
    </section>
  );
}

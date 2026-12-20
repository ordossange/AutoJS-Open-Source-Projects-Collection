import Link from "next/link";
import { notFound } from "next/navigation";
import { Section, Status } from "@/components/ui";
import { getProject, getProjects, toHtml } from "@/lib/content";

export function generateStaticParams() {
  return getProjects().map((p) => ({ slug: p.slug }));
}

export function generateMetadata({ params }) {
  const p = getProject(params.slug);
  if (!p) return {};
  return { title: p.title, description: p.summary, alternates: { canonical: `/lab/${p.slug}` }, openGraph: { title: `${p.title} | The Lab`, description: p.summary } };
}

export default function Project({ params }) {
  const p = getProject(params.slug);
  if (!p) notFound();
  const isAxiom = p.slug === "axiom";

  return (
    <main>
      <section className="relative border-b border-line">
        <div className="absolute inset-0 grid-paper pointer-events-none" aria-hidden="true" />
        <div className="container-shell relative pt-14 pb-14 sm:pt-20 sm:pb-20">
          <Link href="/lab" className="tag link-u">&larr; The Lab</Link>
          <div className="mt-6 flex items-center gap-3"><Status state={p.status}>{p.statusLabel}</Status></div>
          <h1 className="display text-5xl sm:text-8xl mt-5">{p.title}</h1>
          <p className="mt-4 font-display text-2xl sm:text-3xl text-signal max-w-3xl" style={{ fontStretch: "108%", fontWeight: 700 }}>{p.tagline}</p>
        </div>
      </section>

      <Section>
        <div className="grid lg:grid-cols-[1.5fr_0.5fr] gap-12">
          <div className="prose-lab" dangerouslySetInnerHTML={{ __html: toHtml(p.body) }} />
          <aside className="space-y-8 text-sm self-start">
            {p.tech?.length ? (
              <div><p className="tag mb-2">Technologies</p><ul className="space-y-1">{p.tech.map((t) => <li key={t}>{t}</li>)}</ul></div>
            ) : null}
            {p.features?.length ? (
              <div>
                <p className="tag mb-2">Feature status</p>
                <ul className="space-y-2">
                  {p.features.map((f) => (<li key={f.name} className="flex items-center justify-between gap-3 border-b border-soft pb-2"><span>{f.name}</span><Status state={f.state}>{f.state}</Status></li>))}
                </ul>
              </div>
            ) : null}
            {isAxiom ? <Link href="/contact?topic=collaboration" className="btn">Discuss collaboration</Link> : null}
            {(p.status === "concept" || p.slug === "bolly") ? <Link href="/contact?topic=personalised-ai" className="btn">Discuss this idea</Link> : null}
            {p.slug === "seshly" ? <Link href="/seshly" className="btn btn-ghost">Policies</Link> : null}
          </aside>
        </div>
      </Section>
    </main>
  );
}

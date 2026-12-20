import Link from "next/link";
import { PageHead, Section, Status } from "@/components/ui";
import { getProjects } from "@/lib/content";

export const metadata = {
  title: "The Lab",
  description: "Engineering experiments, prototypes and products by Thuh Mukangamwi: AXIOM, Bolly and Seshly.",
  alternates: { canonical: "/lab" },
};

export default function Lab() {
  const projects = getProjects();
  const [lead, ...rest] = projects;
  return (
    <main>
      <PageHead kicker="The Lab" title="Products, prototypes and concepts.">
        What AutoXyrium is working on, what state it is really in, and what we have learned. Concepts are labelled as concepts, and nothing is shown as finished until it is.
      </PageHead>

      <Section>
        {lead ? (
          <Link href={`/lab/${lead.slug}`} className="frame block p-6 sm:p-10 bg-panel hover:border-signal transition-colors">
            <div className="flex gap-3 items-center"><Status state={lead.status}>{lead.statusLabel}</Status><span className="tag">Flagship product</span></div>
            <h2 className="display text-5xl sm:text-7xl mt-5">{lead.title}</h2>
            <p className="mt-3 font-display text-2xl text-signal" style={{ fontStretch: "108%", fontWeight: 700 }}>{lead.tagline}</p>
            <p className="mt-5 max-w-2xl text-[#c3cfd7]">{lead.summary}</p>
          </Link>
        ) : null}

        <ul className="mt-6 grid md:grid-cols-2 gap-6">
          {rest.map((p) => (
            <li key={p.slug}>
              <Link href={`/lab/${p.slug}`} className="block h-full border border-line p-6 hover:border-muted transition-colors">
                <Status state={p.status}>{p.statusLabel}</Status>
                <h2 className="h-section text-2xl mt-4">{p.title}</h2>
                <p className="mt-2 text-[#c3cfd7]">{p.tagline}</p>
                <p className="mt-3 text-sm text-muted">{p.summary}</p>
                {p.tech?.length ? <p className="tag mt-4">{p.tech.join(", ")}</p> : null}
              </Link>
            </li>
          ))}
          <li className="border border-dashed border-line p-6 text-muted">
            <p className="tag">Next on the bench</p>
            <p className="mt-3">More products, experiments, hardware and embedded projects will appear here as they&apos;re built.</p>
          </li>
        </ul>
      </Section>
    </main>
  );
}

import Link from "next/link";
import { PageHead, Section } from "@/components/ui";
import { getTimeline } from "@/lib/content";

export const metadata = {
  title: "Founder",
  description: "Thuh Mukangamwi, founder and sole director of AutoXyrium: Electrical and Computer Engineering student at UCT and the person behind the company.",
  alternates: { canonical: "/about" },
};

const INTERESTS = [
  "Electrical and electronic engineering", "Artificial intelligence", "Embedded systems", "Robotics and automation",
  "Sensors, control systems and wireless technologies", "Human-centred technology", "Entrepreneurship and product development",
  "Scientific research and innovation", "Education, mentorship and philanthropy", "Fitness and personal discipline",
];

const MARK = { done: "bg-paper", now: "bg-signal", next: "border border-muted" };
const LABEL = { done: "Done", now: "Now", next: "Ahead" };

export default function About() {
  const timeline = getTimeline();
  return (
    <main>
      <PageHead kicker="Our founder" title="The person behind AutoXyrium.">
        Thuh Mukangamwi, also known as Thuh or Thuhbest, is the founder and sole director of AutoXyrium (Pty) Ltd, an Electrical and Computer Engineering student at the University of Cape Town and an aspiring inventor. AutoXyrium has its own mission and direction, and you can read about it on the <Link className="link-u text-signal" href="/autoxyrium">company page</Link>.
      </PageHead>

      <Section>
        <div className="grid lg:grid-cols-[0.7fr_1.3fr] gap-12">
          <aside className="frame relative overflow-hidden bg-panel p-6 self-start max-w-sm">
            <div className="founder-glow" aria-hidden="true" />
            <dl className="relative space-y-5 text-sm">
              <div><dt className="tag">Name</dt><dd className="mt-1 text-lg">Thuh Mukangamwi</dd></div>
              <div><dt className="tag">Role</dt><dd className="mt-1">Founder and sole director, AutoXyrium (Pty) Ltd</dd></div>
              <div><dt className="tag">Studying</dt><dd className="mt-1">Electrical and Computer Engineering, University of Cape Town</dd></div>
            </dl>
          </aside>
          <div className="space-y-5 text-lg text-[#c3cfd7] max-w-2xl">
            <h2 className="h-section text-3xl text-paper">The founder&apos;s story</h2>
            <p>I didn&apos;t grow up with privilege. I experienced hardship and grew up within the shelter system, without the conventional support that many people take for granted.</p>
            <p>That shaped my ambitions and how I see the world. I don&apos;t tell it as a sob story. It&apos;s the foundation I&apos;m building on, and proof that where you start does not have to decide where you end up.</p>
            <p>I&apos;m drawn to technology that goes beyond conventional software: products that touch the physical world and improve how people live. I&apos;m just as drawn to education, mentorship, philanthropy and helping young people see what they&apos;re capable of.</p>
            <p>I&apos;m still a student. I&apos;m still learning, still experimenting, still building. I started AutoXyrium because I believe technology should be personal: built around the people who use it. The company&apos;s core is the same as mine.</p>
          </div>
        </div>
      </Section>

      <Section>
        <h2 className="h-section text-3xl sm:text-4xl">What I&apos;m interested in</h2>
        <ul className="mt-8 grid sm:grid-cols-2 lg:grid-cols-3 border-t border-l border-line">
          {INTERESTS.map((i) => (<li key={i} className="border-r border-b border-line p-4 text-[#c3cfd7]">{i}</li>))}
        </ul>
      </Section>

      <Section>
        <h2 className="h-section text-3xl sm:text-4xl">The founder&apos;s journey so far</h2>
        <p className="mt-3 text-muted max-w-xl">Dates are added only where I&apos;m sure of them. Open an entry to read more. The story is ongoing.</p>
        <ol className="mt-10 border-l border-line ml-2">
          {timeline.map((t) => (
            <li key={t.title} className="relative pl-8 pb-3">
              <span className={`absolute -left-[7px] top-[1.15rem] w-3 h-3 rounded-full ${MARK[t.status] ?? MARK.done}`} aria-hidden="true" />
              <details className="group">
                <summary className="cursor-pointer list-none py-2 flex items-baseline gap-4">
                  <span className="font-display font-bold text-xl" style={{ fontStretch: "106%" }}>{t.title}</span>
                  <span className="tag">{t.when ?? LABEL[t.status]}</span>
                </summary>
                <p className="pb-4 text-[#c3cfd7] max-w-xl">{t.body}</p>
              </details>
            </li>
          ))}
        </ol>
      </Section>
    </main>
  );
}

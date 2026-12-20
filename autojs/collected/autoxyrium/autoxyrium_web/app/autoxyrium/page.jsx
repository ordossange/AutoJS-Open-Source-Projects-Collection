import Link from "next/link";
import { PageHead, Section, Status, TextLink } from "@/components/ui";

export const metadata = {
  title: "The company",
  description: "AutoXyrium (Pty) Ltd is a technology and product innovation company developing personalised intelligent products. Intelligence, made intimate.",
  alternates: { canonical: "/autoxyrium" },
};

const FOCUS = ["Artificial intelligence", "Hardware engineering", "Software development", "Embedded systems", "Intelligent environments", "Human-machine interaction", "Automation"];

const DIFFERENT = [
  ["Built around the individual", "Most products serve a mass audience with one standardised experience. We design around a person's preferences, personality, routines, environment, values and taste."],
  ["Beyond settings", "Personalisation is more than wallpapers, colours or toggles. It is technology that adapts to how people live, work and interact."],
  ["Physical, not only digital", "Our ambitions go beyond conventional software. We want to build, experiment, engineer, manufacture and commercialise physical intelligent products."],
  ["Meaning over AI for its own sake", "We don't add AI to products just because we can. We build meaningful experiences through intelligent engineering."],
];

const STATUSES = [
  ["in-development", "In development", "Actively being worked on (AXIOM)."],
  ["designed", "Designed", "Worked out on paper, not yet built (Bolly)."],
  ["concept", "Product concept", "A direction we want to explore. Not an existing product (AI mirrors, intelligent environments)."],
  ["earlier-venture", "Earlier venture", "Part of the company's history (Seshly)."],
];

const AUDIENCES = [
  "Individuals interested in personalised AI products",
  "People with ideas for intelligent physical products",
  "Engineers and developers",
  "Researchers and academics",
  "Potential business partners",
  "Investors",
  "Organisations interested in collaboration",
];

export default function Company() {
  return (
    <main>
      <PageHead kicker="AutoXyrium (Pty) Ltd" title="Intelligence, made intimate.">
        AutoXyrium is a technology and product innovation company developing personalised intelligent products at the intersection of AI, hardware and software.
      </PageHead>

      <Section>
        <div className="grid md:grid-cols-2 gap-12">
          <div className="space-y-5 text-lg text-[#c3cfd7] max-w-xl">
            <p className="text-paper text-xl">You don&apos;t have to adapt to your technology. Your technology should adapt to you.</p>
            <p>Most conventional products are designed for mass audiences. We build products around individual users, so that technology feels like it belongs to the person using it. That is what &ldquo;Intelligence, made intimate.&rdquo; means.</p>
            <p>AutoXyrium is a company in its own right. It was founded by <Link className="link-u text-signal" href="/about">Thuh Mukangamwi</Link>, who leads it today, and it is built to grow beyond any one person.</p>
          </div>
          <div>
            <h2 className="h-section text-2xl">Where we work</h2>
            <ul className="mt-5 border-t border-line">{FOCUS.map((f) => (<li key={f} className="border-b border-line py-3 text-[#c3cfd7]">{f}</li>))}</ul>
          </div>
        </div>
      </Section>

      <Section>
        <h2 className="h-section text-3xl sm:text-4xl">What makes our approach different</h2>
        <dl className="mt-10 grid md:grid-cols-2 border-t border-l border-line">
          {DIFFERENT.map(([t, d]) => (
            <div key={t} className="border-r border-b border-line p-6">
              <dt className="font-display font-bold text-xl" style={{ fontStretch: "106%" }}>{t}</dt>
              <dd className="mt-2 text-[#c3cfd7]">{d}</dd>
            </div>
          ))}
        </dl>
      </Section>

      <Section>
        <h2 className="h-section text-3xl sm:text-4xl">What we build, and how far along it is</h2>
        <p className="mt-4 max-w-2xl text-[#c3cfd7]">We keep what is real and what is imagined clearly separate, and we never present a concept as a finished product.</p>
        <ul className="mt-8 border-t border-line">
          {STATUSES.map(([state, label, d]) => (
            <li key={state} className="border-b border-line py-4 grid sm:grid-cols-[14rem_1fr] gap-2 sm:gap-6 items-center">
              <span><Status state={state}>{label}</Status></span><span className="text-[#c3cfd7]">{d}</span>
            </li>
          ))}
        </ul>
        <div className="mt-6"><TextLink href="/lab">See every product in The Lab</TextLink></div>
      </Section>

      <Section>
        <div className="grid md:grid-cols-2 gap-6">
          <div className="frame p-8 bg-panel"><p className="tag mb-3">Mission</p><p className="text-lg">To develop personalised intelligent products that bring artificial intelligence closer to people through thoughtful engineering, meaningful interactions and individualised experiences.</p></div>
          <div className="frame p-8 bg-panel"><p className="tag mb-3">Vision</p><p className="text-lg">To advance a future where intelligent technology is not generic or detached from its users, but personalised around the people, environments and lives it serves.</p></div>
        </div>
        <p className="mt-6 max-w-2xl text-[#c3cfd7]">We want AutoXyrium to become a company recognised for developing distinctive intelligent products. We are early, and we are building step by step.</p>
      </Section>

      <Section>
        <div className="grid md:grid-cols-2 gap-12">
          <div>
            <h2 className="h-section text-3xl">Work with AutoXyrium</h2>
            <p className="mt-4 text-[#c3cfd7] max-w-md">Have an idea? Let&apos;s explore what we can build together. We&apos;re interested in discussing and developing personalised product concepts, though not every idea can be manufactured immediately.</p>
            <div className="mt-6 flex flex-wrap gap-4"><Link href="/contact" className="btn">Let&apos;s build your idea</Link></div>
            <p className="mt-6 text-sm text-muted">Company enquiries: <a className="link-u text-paper" href="mailto:desk@autoxyrium.com">desk@autoxyrium.com</a> &middot; <a className="link-u text-paper" href="mailto:thuh@autoxyrium.com">thuh@autoxyrium.com</a></p>
          </div>
          <div>
            <p className="tag mb-3">We want to hear from</p>
            <ul className="border-t border-line">{AUDIENCES.map((a) => (<li key={a} className="border-b border-line py-3 text-[#c3cfd7]">{a}</li>))}</ul>
          </div>
        </div>
      </Section>

      <Section>
        <p className="tag mb-3">Values</p>
        <h2 className="h-section text-3xl">Technology and human development belong together.</h2>
        <p className="mt-4 max-w-2xl text-[#c3cfd7] text-lg">Our long-term interests include education, mentorship, supporting children growing up in shelters and creating opportunities for disadvantaged communities. <Link className="link-u text-signal" href="/community">Read our commitment.</Link></p>
      </Section>
    </main>
  );
}

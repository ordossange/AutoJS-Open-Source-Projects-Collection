import Link from "next/link";
import { PageHead, Section } from "@/components/ui";

export const metadata = {
  title: "Community",
  description: "Because someone should show up: a long-term commitment to children growing up in shelters.",
  alternates: { canonical: "/community" },
};

const PILLARS = ["Educational assistance", "Mentorship", "Academic encouragement", "Sports and recreation", "Personal development", "Positive role models", "Community engagement"];
const WAYS = [
  ["Volunteer", "Give your time, regularly. Consistency matters more than quantity."],
  ["Take part in initiatives", "Join sessions and activities as they take shape."],
  ["Contribute resources", "Books, equipment, expertise or funding toward educational and sports activities."],
  ["Collaborate on community projects", "Organisations and individuals who want to build something together."],
  ["Support education", "Tutoring, mentoring and academic encouragement."],
];

export default function Community() {
  return (
    <main>
      <PageHead kicker="AutoXyrium · Values and impact" title="Because someone should show up.">
        Technology and human development are not opposites. AutoXyrium&apos;s founder knows what it&apos;s like when no one is in your corner, and what a difference it makes when someone believes in you.
      </PageHead>

      <Section>
        <div className="grid md:grid-cols-2 gap-12">
          <div className="space-y-5 text-lg text-[#c3cfd7] max-w-xl">
            <p>AutoXyrium&apos;s long-term interests include education, mentorship and opportunities for disadvantaged communities. Its founder is working toward a community initiative that supports children growing up in shelters. The aim is an environment where they feel supported, valued and loved, and are reminded that their circumstances do not define their future.</p>
            <p>This isn&apos;t only about donating things. It&apos;s about showing up consistently, which is the part that takes the most.</p>
            <p><strong className="text-paper">This is an ongoing initiative and a long-term commitment.</strong> It is in its early stages and I&apos;m building it step by step.</p>
          </div>
          <div>
            <h2 className="h-section text-2xl">What it will offer</h2>
            <ul className="mt-5 border-t border-line">{PILLARS.map((p) => (<li key={p} className="border-b border-line py-3 text-[#c3cfd7]">{p}</li>))}</ul>
          </div>
        </div>
      </Section>

      <Section>
        <h2 className="h-section text-3xl sm:text-4xl">How you can be part of it</h2>
        <ul className="mt-8 grid md:grid-cols-2 border-t border-l border-line">
          {WAYS.map(([t, d]) => (
            <li key={t} className="border-r border-b border-line p-6">
              <h3 className="font-display font-bold text-xl" style={{ fontStretch: "106%" }}>{t}</h3>
              <p className="mt-2 text-[#c3cfd7]">{d}</p>
            </li>
          ))}
          <li className="border-r border-b border-line p-6 flex items-center"><Link href="/contact?topic=community" className="btn">Get involved</Link></li>
        </ul>
      </Section>
    </main>
  );
}

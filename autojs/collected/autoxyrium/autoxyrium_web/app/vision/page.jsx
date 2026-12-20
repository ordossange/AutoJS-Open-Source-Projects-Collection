import Link from "next/link";
import { PageHead, Section } from "@/components/ui";

export const metadata = {
  title: "Vision",
  description: "The bigger picture, and the principles behind how Thuh Mukangamwi works and decides.",
  alternates: { canonical: "/vision" },
};

const AREAS = ["Artificial intelligence", "Physical computing", "Robotics", "Automation", "Human-machine interaction", "Intelligent environments", "Advanced engineering"];

const PRINCIPLES = [
  ["Build, don’t wait", "We believe in building rather than waiting for opportunities."],
  ["Circumstances aren’t destiny", "Where someone starts should not dictate their potential."],
  ["Engineering solves real problems", "We believe engineering is about solving real problems."],
  ["Stay curious", "Curiosity is something we never want to abandon."],
  ["Discipline over motivation", "Discipline matters more than temporary motivation."],
  ["Test ambitious ideas", "Ambitious ideas deserve to be tested, not dismissed."],
  ["Money should enable impact", "Financial success matters when it makes meaningful impact possible."],
  ["Faith", "The founder believes in God and in the importance of faith, and it shapes how the company is led."],
  ["Lifelong growth", "Personal development is a lifelong responsibility."],
];

export default function Vision() {
  return (
    <main>
      <PageHead kicker="AutoXyrium · Mission and vision" title="The future isn’t something we want to wait for. It’s something we want to engineer." />

      <Section>
        <div className="grid md:grid-cols-2 gap-6">
          <div className="frame p-8 bg-panel"><p className="tag mb-3">Mission</p><p className="text-lg">To develop personalised intelligent products that bring artificial intelligence closer to people through thoughtful engineering, meaningful interactions and individualised experiences.</p></div>
          <div className="frame p-8 bg-panel"><p className="tag mb-3">Vision</p><p className="text-lg">To advance a future where intelligent technology is not generic or detached from its users, but personalised around the people, environments and lives it serves.</p></div>
        </div>
        <p className="mt-6 max-w-2xl text-[#c3cfd7]">We want AutoXyrium to become a company recognised for developing distinctive intelligent products, and we want to explore what becomes possible when AI, hardware and software are designed around individuals. We are early, and we make no claims about our size or resources beyond what is on this site.</p>
      </Section>

      <Section>
        <div className="grid md:grid-cols-[1fr_1fr] gap-12">
          <div className="space-y-5 text-lg text-[#c3cfd7] max-w-xl">
            <p>The company&apos;s ambitions go beyond conventional software. The founder wants to become an inventor, engineer and entrepreneur who builds transformative technologies and companies, including technology that interacts with the physical world.</p>
            <p>We want to experiment, invent, research, engineer, manufacture and commercialise physical intelligent products, and to build something with international relevance. We also want to put real effort into education and into opportunities for children from disadvantaged backgrounds.</p>
            <p><strong className="text-paper">We&apos;re early in this journey.</strong> Nothing here is a claim that we&apos;ve arrived. It&apos;s a direction, and I&apos;m working toward it.</p>
          </div>
          <div>
            <h2 className="h-section text-2xl">Where I want to work</h2>
            <ul className="mt-5 border-t border-line">
              {AREAS.map((a) => (<li key={a} className="border-b border-line py-3 text-[#c3cfd7]">{a}</li>))}
            </ul>
          </div>
        </div>
      </Section>

      <Section id="how-i-think">
        <h2 className="display text-3xl sm:text-5xl">How we think</h2>
        <p className="mt-4 max-w-2xl text-[#c3cfd7]">These began as the founder&apos;s personal beliefs, and they are the core of the company too.</p>
        <dl className="mt-10 grid md:grid-cols-2 border-t border-l border-line">
          {PRINCIPLES.map(([t, d]) => (
            <div key={t} className="border-r border-b border-line p-6">
              <dt className="font-display font-bold text-xl" style={{ fontStretch: "106%" }}>{t}</dt>
              <dd className="mt-2 text-[#c3cfd7]">{d}</dd>
            </div>
          ))}
        </dl>
        <p className="mt-8 text-muted">Longer thoughts, lessons and company updates go in the <Link className="link-u text-paper" href="/journal">journal</Link>.</p>
      </Section>
    </main>
  );
}

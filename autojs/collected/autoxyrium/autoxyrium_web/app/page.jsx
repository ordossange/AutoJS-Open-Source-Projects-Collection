import Link from "next/link";
import { ArrowRight } from "lucide-react";
import { Section, Status, TextLink } from "@/components/ui";
import { Trace } from "@/components/Trace";
import { Mark } from "@/components/Mark";
import { getPosts, getProjects, formatDate } from "@/lib/content";

export const metadata = { alternates: { canonical: "/" } };

const FOCUS = [
  "Artificial intelligence", "Hardware engineering", "Software development", "Embedded systems",
  "Intelligent environments", "Human-machine interaction", "Automation",
];

const AUDIENCES = [
  "Individuals interested in personalised AI products",
  "People with ideas for intelligent physical products",
  "Engineers and developers",
  "Researchers and academics",
  "Potential business partners",
  "Investors and organisations interested in collaboration",
];

export default function Home() {
  const projects = getProjects();
  const find = (slug) => projects.find((p) => p.slug === slug);
  const axiom = find("axiom");
  const bolly = find("bolly");
  const seshly = find("seshly");
  const mirrors = find("ai-mirrors");
  const envs = find("intelligent-environments");
  const posts = getPosts().slice(0, 3);

  const directions = [
    { p: mirrors, line: "A mirror shaped around one person's lifestyle and preferences, not a screen attached to glass." },
    { p: bolly, title: "Personalised AI companions", line: "Desk companions and physical assistants that move AI beyond apps and generic voice assistants. Bolly is our first example.", href: "/lab/bolly", status: "designed", label: "Example: Bolly, in design" },
    { p: envs, line: "Homes and spaces that understand your routines, values and taste. Not another generic smart home." },
  ];

  return (
    <main>
      {/* HERO */}
      <section className="relative border-b border-line overflow-hidden">
        <div className="absolute inset-0 grid-paper pointer-events-none" aria-hidden="true" />
        <div className="container-shell relative grid lg:grid-cols-[1.25fr_0.75fr] gap-12 items-center pt-14 pb-16 sm:pt-20 sm:pb-24">
          <div>
            <p className="tag mb-6">AutoXyrium (Pty) Ltd &middot; Technology and product innovation</p>
            <h1 className="display text-[2.5rem] sm:text-6xl xl:text-7xl">Intelligence, made intimate.</h1>
            <p className="mt-7 max-w-xl text-xl text-paper">
              You don&apos;t have to adapt to your technology. Your technology should adapt to you.
            </p>
            <p className="mt-4 max-w-xl text-lg text-[#c3cfd7]">
              AutoXyrium develops personalised intelligent products at the intersection of artificial intelligence, hardware and software, built around individual people instead of mass audiences.
            </p>
            <div className="mt-9 flex flex-wrap gap-4">
              <Link href="/lab" className="btn">Explore our products <ArrowRight className="w-4 h-4" /></Link>
              <Link href="/contact" className="btn btn-ghost">Let&apos;s build your idea</Link>
            </div>
            <Trace className="mt-12 w-full h-14 sm:h-16" />
          </div>

          <div className="frame justify-self-center lg:justify-self-end w-full max-w-sm bg-panel p-10 text-center" aria-hidden="true">
            <Mark className="w-36 h-36 mx-auto" />
            <p className="mt-6 font-display font-bold text-2xl" style={{ fontStretch: "110%" }}>AutoXyrium</p>
            <p className="tag mt-2">AI &middot; Hardware &middot; Software</p>
            <p className="tag mt-6 border-t border-line pt-4">South Africa</p>
          </div>
        </div>
      </section>

      {/* WHO WE ARE */}
      <Section>
        <div className="grid md:grid-cols-[0.8fr_1.2fr] gap-10">
          <div>
            <p className="tag mb-4">Who we are</p>
            <h2 className="h-section text-3xl sm:text-4xl">A company building technology that belongs to the person using it.</h2>
          </div>
          <div className="space-y-5 text-lg text-[#c3cfd7] max-w-2xl">
            <p>AutoXyrium is a technology and product innovation company focused on personalised intelligent products. Most technology is designed for mass audiences and gives millions of people the same standardised experience. We take a different approach: we build around the individual, their preferences, personality, routines, environment, values and taste.</p>
            <p>We want technology to feel like it belongs to the person using it. That is what <strong className="text-paper">&ldquo;Intelligence, made intimate.&rdquo;</strong> means.</p>
            <TextLink href="/autoxyrium">About the company</TextLink>
          </div>
        </div>
        <ul className="mt-12 grid sm:grid-cols-2 lg:grid-cols-4 border-t border-l border-line">
          {FOCUS.map((f) => (<li key={f} className="border-r border-b border-line p-4 text-[#c3cfd7]">{f}</li>))}
        </ul>
      </Section>

      {/* WHAT WE BUILD */}
      <Section id="what-we-build">
        <p className="tag mb-4">What we build</p>
        <h2 className="h-section text-3xl sm:text-5xl max-w-3xl">Personalised intelligent products that combine AI, software and physical technology.</h2>
        <p className="mt-5 max-w-2xl text-[#c3cfd7]">These are our product directions. Each is labelled honestly: some are being worked on, some are concepts, and none is for sale.</p>

        <ul className="mt-10 grid md:grid-cols-3 gap-6">
          {directions.map(({ p, title, line, href, status, label }) => (
            <li key={title ?? p.slug}>
              <Link href={href ?? `/lab/${p.slug}`} className="block h-full border border-line p-6 hover:border-muted transition-colors">
                <Status state={status ?? p.status}>{label ?? p.statusLabel}</Status>
                <h3 className="h-section text-xl mt-4">{title ?? p.title}</h3>
                <p className="mt-2 text-[#c3cfd7]">{line}</p>
              </Link>
            </li>
          ))}
        </ul>
        <p className="mt-6 tag">Room is left for more: AutoXyrium is building toward a broader ecosystem of personalised intelligence.</p>
      </Section>

      {/* PRODUCTS */}
      <Section id="products">
        <div className="flex items-end justify-between gap-6 flex-wrap">
          <h2 className="h-section text-3xl sm:text-5xl">Our products</h2>
          <TextLink href="/lab">Everything in The Lab</TextLink>
        </div>

        <article className="frame mt-10 p-6 sm:p-10 grid lg:grid-cols-[1.3fr_1fr] gap-8 bg-panel">
          <div>
            <div className="flex items-center gap-3"><Status state={axiom.status}>{axiom.statusLabel}</Status><span className="tag">Flagship product</span></div>
            <h3 className="display text-5xl sm:text-7xl mt-5">{axiom.title}</h3>
            <p className="mt-4 font-display text-2xl sm:text-3xl text-signal" style={{ fontStretch: "108%", fontWeight: 700 }}>{axiom.tagline}</p>
          </div>
          <div className="flex flex-col justify-between gap-6">
            <p className="text-[#c3cfd7]">{axiom.summary}</p>
            <div className="flex flex-wrap gap-4">
              <Link href="/lab/axiom" className="btn">Follow the development</Link>
              <Link href="/contact?topic=collaboration" className="btn btn-ghost">Discuss collaboration</Link>
            </div>
          </div>
        </article>

        <div className="mt-6 grid md:grid-cols-[1.4fr_1fr] gap-6">
          <article className="border border-line p-6">
            <Status state={bolly.status}>{bolly.statusLabel}</Status>
            <h3 className="h-section text-2xl mt-4">{bolly.title}</h3>
            <p className="mt-2 text-[#c3cfd7]">{bolly.summary}</p>
            <div className="mt-4"><TextLink href="/lab/bolly">About Bolly</TextLink></div>
          </article>
          <article className="border border-soft p-6">
            <Status state={seshly.status}>{seshly.statusLabel}</Status>
            <h3 className="h-section text-xl mt-4">{seshly.title}</h3>
            <p className="mt-2 text-sm text-muted">{seshly.tagline} Part of AutoXyrium&apos;s history, and where the company learned to build and run a product.</p>
            <div className="mt-4"><TextLink href="/lab/seshly">What it taught us</TextLink></div>
          </article>
        </div>
      </Section>

      {/* PHILOSOPHY */}
      <Section>
        <p className="tag mb-5">Our philosophy</p>
        <h2 className="display text-3xl sm:text-5xl max-w-4xl">Technology should adapt to you.</h2>
        <div className="mt-8 grid md:grid-cols-2 gap-10 max-w-5xl text-lg text-[#c3cfd7]">
          <p>Personalisation should go beyond changing wallpapers, colours or settings. We want to explore technology that adapts to how people live, work, interact and experience their environments, so that a product reflects the individual who uses it.</p>
          <p>We don&apos;t want to add AI to existing products just because we can. We want to create meaningful experiences through intelligent engineering, and to understand how you want something done, not only what you ask for.</p>
        </div>
      </Section>

      {/* MISSION AND VISION */}
      <Section>
        <div className="grid md:grid-cols-2 gap-6">
          <div className="frame p-8 bg-panel">
            <p className="tag mb-3">Mission</p>
            <p className="text-lg">To develop personalised intelligent products that bring artificial intelligence closer to people through thoughtful engineering, meaningful interactions and individualised experiences.</p>
          </div>
          <div className="frame p-8 bg-panel">
            <p className="tag mb-3">Vision</p>
            <p className="text-lg">To advance a future where intelligent technology is not generic or detached from its users, but personalised around the people, environments and lives it serves.</p>
          </div>
        </div>
        <div className="mt-6"><TextLink href="/vision">Our long-term vision</TextLink></div>
      </Section>

      {/* WORK WITH US */}
      <Section>
        <div className="grid lg:grid-cols-[1.1fr_0.9fr] gap-12 items-start">
          <div>
            <p className="tag mb-4">Work with us</p>
            <h2 className="display text-3xl sm:text-5xl">Have an idea? Let&apos;s explore what we can build together.</h2>
            <p className="mt-5 max-w-xl text-[#c3cfd7] text-lg">We&apos;re interested in discussing and developing personalised product concepts. We can&apos;t promise every idea can be manufactured right away. We start by exploring and evaluating what is possible.</p>
            <div className="mt-8"><Link href="/contact" className="btn">Let&apos;s build your idea <ArrowRight className="w-4 h-4" /></Link></div>
          </div>
          <div>
            <p className="tag mb-3">We want to hear from</p>
            <ul className="border-t border-line">{AUDIENCES.map((a) => (<li key={a} className="border-b border-line py-3 text-[#c3cfd7]">{a}</li>))}</ul>
          </div>
        </div>
      </Section>

      {/* FOUNDER */}
      <Section>
        <div className="frame relative overflow-hidden bg-panel p-8 sm:p-12">
          <div className="founder-glow" aria-hidden="true" />
          <div className="relative">
            <p className="tag mb-4">Our founder</p>
            <h2 className="h-section text-3xl sm:text-4xl">Thuh Mukangamwi</h2>
            <div className="mt-5 space-y-4 text-lg text-[#c3cfd7] max-w-2xl">
              <p>Thuh founded AutoXyrium and is its sole director. He is studying Electrical and Computer Engineering at the University of Cape Town, and he built the company because he wants to invent and commercialise technology that matters, and to create opportunities for people who start where he started.</p>
              <p>He grew up in the shelter system, without many of the supports others take for granted. That is part of the foundation AutoXyrium is built on. Today he is still a student, still learning and still building.</p>
              <TextLink href="/about">Read the founder&apos;s story</TextLink>
            </div>
          </div>
        </div>
      </Section>

      {/* VALUES */}
      <Section>
        <div className="frame p-8 sm:p-12 bg-panel">
          <p className="tag mb-4">Values and impact</p>
          <h2 className="display text-3xl sm:text-5xl max-w-3xl">Because someone should show up.</h2>
          <p className="mt-5 max-w-2xl text-lg text-[#c3cfd7]">Technological advancement and human development are not opposites. AutoXyrium is committed, for the long term, to education, mentorship, supporting children growing up in shelters, and creating opportunities for disadvantaged communities. Not just donations. Showing up, again and again.</p>
          <div className="mt-7"><Link href="/community" className="btn">See our commitment</Link></div>
        </div>
      </Section>

      {/* JOURNAL */}
      <Section>
        <div className="flex items-end justify-between gap-6 flex-wrap">
          <h2 className="h-section text-3xl sm:text-4xl">From the journal</h2>
          <TextLink href="/journal">All entries</TextLink>
        </div>
        {posts.length ? (
          <ul className="mt-8 border-t border-line">
            {posts.map((p) => (
              <li key={p.slug} className="border-b border-line">
                <Link href={`/journal/${p.slug}`} className="grid sm:grid-cols-[10rem_1fr] gap-2 sm:gap-6 py-6 hover:bg-panel px-2 -mx-2">
                  <span className="tag pt-1">{formatDate(p.date)}</span>
                  <span><span className="block font-display text-xl font-bold" style={{ fontStretch: "106%" }}>{p.title}</span><span className="block mt-1 text-muted">{p.summary}</span></span>
                </Link>
              </li>
            ))}
          </ul>
        ) : (<p className="mt-6 text-muted">The first entries are on their way.</p>)}
      </Section>

      {/* CONNECT */}
      <section>
        <div className="container-shell py-20 sm:py-28 text-center">
          <h2 className="display text-4xl sm:text-6xl">Intelligence, made intimate.</h2>
          <p className="mt-5 mx-auto max-w-xl text-lg text-[#c3cfd7]">Individuals, engineers, researchers, partners and investors: we read everything.</p>
          <div className="mt-8 flex justify-center gap-4 flex-wrap">
            <Link href="/contact" className="btn">Let&apos;s build your idea</Link>
            <Link href="/autoxyrium" className="btn btn-ghost">About AutoXyrium</Link>
          </div>
        </div>
      </section>
    </main>
  );
}

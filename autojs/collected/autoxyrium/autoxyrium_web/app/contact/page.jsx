import { Mail } from "lucide-react";
import { PageHead, Section } from "@/components/ui";
import { ContactForm } from "@/components/ContactForm";
import { SITE } from "@/lib/site";

export const metadata = {
  title: "Contact",
  description: "Collaborate, fund, partner, invite or just talk technology with Thuh Mukangamwi and AutoXyrium.",
  alternates: { canonical: "/contact" },
};

export default function Contact({ searchParams }) {
  const topic = SITE.enquiryCategories.some((c) => c.value === searchParams?.topic) ? searchParams.topic : "";
  return (
    <main>
      <PageHead kicker="Contact AutoXyrium" title="Let’s build your idea.">
        Have an idea? Let&apos;s explore what we can build together. Personalised AI products, product development, engineering collaboration, partnerships, investment or a plain conversation about technology. We can&apos;t promise every idea can be manufactured right away, but we are glad to discuss, explore and evaluate it.
      </PageHead>

      <Section>
        <div className="grid lg:grid-cols-[1.4fr_0.6fr] gap-14">
          <ContactForm initialCategory={topic} />

          <aside className="space-y-10 self-start">
            <div>
              <p className="tag mb-3">Email directly</p>
              <ul className="space-y-2">
                <li><a className="link-u" href={`mailto:${SITE.emails.thuh}`}>{SITE.emails.thuh}</a><span className="block text-sm text-muted">The founder</span></li>
                <li><a className="link-u" href={`mailto:${SITE.emails.desk}`}>{SITE.emails.desk}</a><span className="block text-sm text-muted">AutoXyrium desk</span></li>
              </ul>
              <a href={`mailto:${SITE.emails.thuh}`} className="btn btn-ghost mt-5"><Mail className="w-4 h-4" /> Email me</a>
            </div>
            <div>
              <p className="tag mb-3">AutoXyrium</p>
              <ul className="space-y-1">{SITE.socials.autoxyrium.map((s) => (<li key={s.href}><a className="link-u" href={s.href} target="_blank" rel="noopener noreferrer">{s.label}</a></li>))}</ul>
            </div>
            <div>
              <p className="tag mb-3">Founder (Thuh)</p>
              <ul className="space-y-1">{SITE.socials.thuh.map((s) => (<li key={s.href}><a className="link-u" href={s.href} target="_blank" rel="noopener noreferrer">{s.label}</a></li>))}</ul>
            </div>
          </aside>
        </div>
      </Section>
    </main>
  );
}

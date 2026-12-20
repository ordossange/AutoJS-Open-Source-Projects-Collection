import Link from "next/link";
import { PageHead, Section } from "@/components/ui";
import { getPosts, formatDate } from "@/lib/content";

export const metadata = {
  title: "Journal",
  description: "Thoughts, engineering lessons, reflections and updates from Thuh Mukangamwi.",
  alternates: { canonical: "/journal" },
};

export default function Journal() {
  const posts = getPosts();
  return (
    <main>
      <PageHead kicker="Journal" title="Field notes from the work.">Thoughts, lessons and updates, written as it happens.</PageHead>
      <Section>
        {posts.length ? (
          <ul className="border-t border-line">
            {posts.map((p) => (
              <li key={p.slug} className="border-b border-line">
                <Link href={`/journal/${p.slug}`} className="grid sm:grid-cols-[11rem_1fr] gap-2 sm:gap-8 py-8 hover:bg-panel px-2 -mx-2">
                  <span className="tag pt-1">{formatDate(p.date)}</span>
                  <span>
                    <span className="block font-display text-2xl font-bold" style={{ fontStretch: "106%" }}>{p.title}</span>
                    <span className="block mt-2 text-[#c3cfd7] max-w-2xl">{p.summary}</span>
                    {p.tags?.length ? <span className="tag block mt-3">{p.tags.join(", ")}</span> : null}
                  </span>
                </Link>
              </li>
            ))}
          </ul>
        ) : (<p className="text-muted">The first entries are on their way.</p>)}
      </Section>
    </main>
  );
}

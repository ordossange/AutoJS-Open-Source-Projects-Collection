import Link from "next/link";
import { notFound } from "next/navigation";
import { Section } from "@/components/ui";
import { getPost, getPosts, toHtml, formatDate } from "@/lib/content";

export function generateStaticParams() {
  return getPosts().map((p) => ({ slug: p.slug }));
}

export function generateMetadata({ params }) {
  const p = getPost(params.slug);
  if (!p) return {};
  return {
    title: p.title,
    description: p.summary,
    alternates: { canonical: `/journal/${p.slug}` },
    openGraph: { title: p.title, description: p.summary, type: "article", publishedTime: p.date },
  };
}

export default function Post({ params }) {
  const p = getPost(params.slug);
  if (!p) notFound();
  return (
    <main>
      <Section>
        <article className="max-w-2xl">
          <Link href="/journal" className="tag link-u">&larr; Journal</Link>
          <p className="tag mt-8">{formatDate(p.date)}</p>
          <h1 className="display text-3xl sm:text-5xl mt-3">{p.title}</h1>
          <div className="prose-lab mt-8 text-lg" dangerouslySetInnerHTML={{ __html: toHtml(p.body) }} />
        </article>
      </Section>
    </main>
  );
}

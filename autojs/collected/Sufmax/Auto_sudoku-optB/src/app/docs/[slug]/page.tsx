import { readFile } from "node:fs/promises";
import path from "node:path";
import Link from "next/link";
import { notFound, redirect } from "next/navigation";
import { marked } from "marked";
import { isAuthenticated } from "@/lib/auth";

export const dynamic = "force-dynamic";

const DOCS: Record<string, { file: string; title: string }> = {
  audit: { file: "01-audit.md", title: "Audit" },
  architecture: { file: "02-architecture.md", title: "Architecture" },
  protocol: { file: "03-protocol.md", title: "Protocole" },
};

export default async function DocPage({ params }: { params: Promise<{ slug: string }> }) {
  if (!(await isAuthenticated())) redirect("/login");
  const { slug } = await params;
  const doc = DOCS[slug];
  if (!doc) notFound();
  const markdown = await readFile(path.join(process.cwd(), "docs", doc.file), "utf8");
  const html = await marked.parse(markdown);
  return (
    <main className="mx-auto max-w-[1240px] px-6 pb-32 pt-8 md:px-10">
      <nav className="flex flex-wrap items-center justify-between gap-4">
        <Link href="/" className="label hover:text-[var(--ink)]">
          ← Salle de contrôle
        </Link>
        <div className="flex gap-3">
          {Object.entries(DOCS).map(([key, d]) => (
            <Link key={key} href={`/docs/${key}`} className="chip" data-on={key === slug}>
              {d.title}
            </Link>
          ))}
        </div>
      </nav>
      <div className="mt-16 grid gap-10 md:grid-cols-[200px_1fr]">
        <aside className="hidden md:block">
          <span className="label">Phase 1</span>
          <div className="big-number mt-3">{doc.title.slice(0, 2)}.</div>
        </aside>
        <article className="doc" dangerouslySetInnerHTML={{ __html: html }} />
      </div>
    </main>
  );
}

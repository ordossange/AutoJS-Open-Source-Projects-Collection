import fs from "node:fs";
import path from "node:path";
import matter from "gray-matter";
import { marked } from "marked";

const ROOT = path.join(process.cwd(), "content");

function readDir(dir) {
  const full = path.join(ROOT, dir);
  if (!fs.existsSync(full)) return [];
  return fs
    .readdirSync(full)
    .filter((f) => f.endsWith(".md") && !f.startsWith("_"))
    .map((file) => {
      const raw = fs.readFileSync(path.join(full, file), "utf8");
      const { data, content } = matter(raw);
      return { slug: file.replace(/\.md$/, ""), ...data, body: content };
    });
}

export const toHtml = (md) => marked.parse(md ?? "");

export function getProjects() {
  return readDir("lab")
    .filter((p) => !p.draft)
    .sort((a, b) => (a.order ?? 99) - (b.order ?? 99));
}
export const getProject = (slug) => getProjects().find((p) => p.slug === slug);

export function getPosts() {
  return readDir("journal")
    .filter((p) => !p.draft)
    .map((p) => ({ ...p, date: p.date instanceof Date ? p.date.toISOString().slice(0, 10) : String(p.date ?? "") }))
    .sort((a, b) => (a.date < b.date ? 1 : -1));
}
export const getPost = (slug) => getPosts().find((p) => p.slug === slug);

export function getTimeline() {
  const file = path.join(ROOT, "timeline.json");
  return JSON.parse(fs.readFileSync(file, "utf8"));
}

export const formatDate = (iso) =>
  new Date(iso + "T00:00:00Z").toLocaleDateString("en-ZA", { year: "numeric", month: "long", day: "numeric", timeZone: "UTC" });

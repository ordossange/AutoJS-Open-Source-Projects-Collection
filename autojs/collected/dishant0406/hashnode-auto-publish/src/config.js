import { existsSync, readFileSync } from "node:fs";
import path from "node:path";

const REQUIRED_FIELDS = [
  "blog_path",
  "title",
  "seo_title",
  "seo_description",
  "seo_slug",
  "thumbnail_path"
];

export function loadConfig(configArg, cwd = process.cwd()) {
  if (!configArg) {
    throw new Error("A config path is required.");
  }

  const configPath = path.resolve(cwd, configArg);
  const raw = JSON.parse(readFileSync(configPath, "utf8"));
  return { configPath, config: normalizeConfig(raw, path.dirname(configPath)) };
}

export function normalizeConfig(raw, baseDir) {
  for (const field of REQUIRED_FIELDS) {
    if (!raw[field]) {
      throw new Error(`Missing config field: ${field}`);
    }
  }

  const blogPath = resolveLocal(raw.blog_path, baseDir);
  const thumbnailPath = isHttpUrl(raw.thumbnail_path)
    ? raw.thumbnail_path
    : resolveLocal(raw.thumbnail_path, baseDir);

  assertFileExists(blogPath, "Markdown file");
  if (!isHttpUrl(thumbnailPath)) {
    assertFileExists(thumbnailPath, "Thumbnail file");
  }

  return {
    blogPath,
    thumbnailPath,
    title: raw.title,
    seoTitle: raw.seo_title,
    seoDescription: raw.seo_description,
    seoSlug: raw.seo_slug,
    primaryKeyword: raw.primary_keyword ?? null,
    secondaryKeyword: raw.secondary_keyword ?? null,
    socialTips: Array.isArray(raw.social_tips) ? raw.social_tips : []
  };
}

export function readMarkdown(config) {
  return readFileSync(config.blogPath, "utf8");
}

export function isHttpUrl(value) {
  return /^https?:\/\//i.test(value);
}

export function tagInputs(config) {
  const names = [...new Set([config.primaryKeyword, config.secondaryKeyword].filter(Boolean))];
  return names.map((name) => ({ name, slug: slugify(name) }));
}

function resolveLocal(filePath, baseDir) {
  return path.isAbsolute(filePath) ? filePath : path.resolve(baseDir, filePath);
}

function assertFileExists(filePath, label) {
  if (!existsSync(filePath)) {
    throw new Error(`${label} not found: ${filePath}`);
  }
}

function slugify(value) {
  return value
    .toLowerCase()
    .trim()
    .replace(/[^a-z0-9]+/g, "-")
    .replace(/^-+|-+$/g, "");
}

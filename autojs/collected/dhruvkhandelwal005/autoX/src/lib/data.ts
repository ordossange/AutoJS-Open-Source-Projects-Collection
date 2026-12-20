import { readJson, removeFiles, writeJson } from "@/lib/storage";
import type { Question, Instruction, Post, PostIndexEntry } from "@/lib/types";

const QUESTIONS_PATH = "content/questions.json";
const INSTRUCTIONS_PATH = "mind/instructions.json";
const POSTS_INDEX_PATH = "posts/posts-index.json";

// Questions

export async function getQuestions(): Promise<Question[]> {
  const data = await readJson<{ questions: Question[] }>(QUESTIONS_PATH, {
    questions: [],
  });
  return data.questions;
}

async function saveQuestions(questions: Question[]) {
  await writeJson(QUESTIONS_PATH, { questions });
}

export async function addQuestions(texts: string[]): Promise<Question[]> {
  const questions = await getQuestions();
  const now = new Date().toISOString();
  const added: Question[] = texts
    .map((t) => t.trim())
    .filter(Boolean)
    .map((t) => ({
      id: crypto.randomUUID(),
      question: t,
      status: "unused" as const,
      createdAt: now,
    }));
  await saveQuestions([...questions, ...added]);
  return added;
}

export async function deleteQuestion(id: string) {
  const questions = await getQuestions();
  await saveQuestions(questions.filter((q) => q.id !== id));
}

export async function markQuestionUsed(id: string, postId: string) {
  const questions = await getQuestions();
  await saveQuestions(
    questions.map((q) =>
      q.id === id ? { ...q, status: "used" as const, postId } : q
    )
  );
}

export async function pickUnusedQuestion(): Promise<Question | null> {
  const questions = await getQuestions();
  const unused = questions.filter((q) => q.status === "unused");
  if (unused.length === 0) return null;
  return unused[Math.floor(Math.random() * unused.length)];
}

// Mind instructions

export async function getInstructions(): Promise<Instruction[]> {
  const data = await readJson<{ instructions: Instruction[] }>(
    INSTRUCTIONS_PATH,
    { instructions: [] }
  );
  return data.instructions;
}

export async function saveInstructions(instructions: Instruction[]) {
  await writeJson(INSTRUCTIONS_PATH, { instructions });
}

// Posts

export async function getPostsIndex(): Promise<PostIndexEntry[]> {
  const data = await readJson<{ posts: PostIndexEntry[] }>(POSTS_INDEX_PATH, {
    posts: [],
  });
  return data.posts;
}

export async function savePost(post: Post) {
  await writeJson(`posts/${post.id}.json`, post);
  const index = await getPostsIndex();
  const next = [{ id: post.id, createdAt: post.createdAt }, ...index];
  await writeJson(POSTS_INDEX_PATH, { posts: next });
}

export async function getPostsPage(offset: number, limit: number) {
  const index = await getPostsIndex();
  const slice = index.slice(offset, offset + limit);
  const posts = await Promise.all(
    slice.map((entry) => readJson<Post | null>(`posts/${entry.id}.json`, null))
  );
  return {
    posts: posts.filter((p): p is Post => p !== null),
    nextOffset: offset + limit,
    hasMore: offset + limit < index.length,
  };
}

export async function deletePost(id: string) {
  const index = await getPostsIndex();
  await writeJson(POSTS_INDEX_PATH, {
    posts: index.filter((e) => e.id !== id),
  });
  await removeFiles([
    `posts/${id}.json`,
    ...[1, 2, 3, 4].map((n) => `posts/${id}/slide-${n}.png`),
  ]);
}
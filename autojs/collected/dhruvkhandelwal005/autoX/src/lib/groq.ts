import Groq from "groq-sdk";

export type Point = { label: string; text: string };
export type Generated = {
  answer: string;
  caption: string;
  situation: string;
  prioritization: { subtitle: string; points: Point[] };
  execution: { subtitle: string; points: Point[] };
  result: { subtitle: string; highlights: string[]; reflection: string };
};

const MODELS = [
  process.env.GROQ_MODEL,
  "openai/gpt-oss-120b",
  "openai/gpt-oss-20b",
].filter((m): m is string => Boolean(m));

async function chatJson(
  system: string,
  user: string,
  temperature: number
): Promise<string> {
  const apiKey = process.env.GROQ_API_KEY;
  if (!apiKey) throw new Error("GROQ_API_KEY missing");
  const groq = new Groq({ apiKey });

  let lastError: unknown;
  for (const model of MODELS) {
    try {
      const res = await groq.chat.completions.create({
        model,
        temperature,
        response_format: { type: "json_object" },
        messages: [
          { role: "system", content: system },
          { role: "user", content: user },
        ],
      });
      return res.choices[0]?.message?.content ?? "";
    } catch (e) {
      lastError = e;
    }
  }
  throw lastError;
}

const str = (v: unknown) => (typeof v === "string" ? v.trim() : "");

function toPoints(v: unknown): Point[] {
  if (!Array.isArray(v)) return [];
  return (v as { label?: unknown; text?: unknown }[])
    .map((p) => ({
      label: str(p?.label).replace(/:+$/, "").trim(),
      text: str(p?.text),
    }))
    .filter((p) => p.label && p.text)
    .slice(0, 4);
}

type Section = {
  subtitle?: unknown;
  points?: unknown;
  highlights?: unknown;
  reflection?: unknown;
};

function parse(raw: string): Generated {
  const d = JSON.parse(raw) as {
    answer?: unknown;
    caption?: unknown;
    situation?: unknown;
    prioritization?: Section;
    execution?: Section;
    result?: Section;
  };
  const pri = d.prioritization ?? {};
  const exe = d.execution ?? {};
  const res = d.result ?? {};

  const out: Generated = {
    answer: str(d.answer),
    caption: str(d.caption),
    situation: str(d.situation),
    prioritization: { subtitle: str(pri.subtitle), points: toPoints(pri.points) },
    execution: { subtitle: str(exe.subtitle), points: toPoints(exe.points) },
    result: {
      subtitle: str(res.subtitle),
      highlights: Array.isArray(res.highlights)
        ? (res.highlights as unknown[]).map(str).filter(Boolean).slice(0, 2)
        : [],
      reflection: str(res.reflection),
    },
  };

  if (
    !out.answer ||
    !out.caption ||
    !out.situation ||
    !out.prioritization.subtitle ||
    out.prioritization.points.length < 3 ||
    !out.execution.subtitle ||
    out.execution.points.length < 3 ||
    !out.result.subtitle ||
    out.result.highlights.length < 2 ||
    !out.result.reflection
  ) {
    throw new Error("Invalid AI response shape");
  }
  return out;
}

export async function generateContent(
  question: string,
  instructions: string[]
): Promise<Generated> {
  const system = [
    "You write Instagram carousel content that teaches interview answers as a short real-world story.",
    "Reply with a single JSON object only. No markdown, no extra text.",
    instructions.length
      ? "Follow these style instructions:\n" +
        instructions.map((i) => `- ${i}`).join("\n")
      : "",
  ]
    .filter(Boolean)
    .join("\n");

  const user = `Interview question: ${question}

Tell the answer as the candidate's own story in 4 parts: Situation, Prioritization, Execution, Result. Works for behavioral and technical questions. For technical questions, narrate a real project where the candidate faced this problem.

Return JSON with exactly this shape:
{
  "answer": "interview answer, first person, 3 to 5 sentences",
  "situation": "sets the scenario and problem, first person",
  "prioritization": {
    "subtitle": "one sentence on how the candidate decided what mattered first",
    "points": [ { "label": "...", "text": "..." } ]
  },
  "execution": {
    "subtitle": "one sentence on how the work was done",
    "points": [ { "label": "...", "text": "..." } ]
  },
  "result": {
    "subtitle": "one sentence on the outcome",
    "highlights": ["...", "..."],
    "reflection": "what the candidate would do better next time"
  },
  "caption": "..."
}

Rules:
- situation: 1 to 2 sentences, max 25 words, starts with "We" or "I".
- Every subtitle: max 16 words, first person.
- prioritization.points and execution.points: exactly 4 each. label = 1 to 2 words (example: "Risk-First"). text = max 10 words, action phrase.
- result.highlights: exactly 2 short outcomes, 2 to 3 words each (example: "On-Time Launch").
- result.reflection: max 20 words, starts with "I'd".
- caption: exactly 3 lines separated by newline characters. Line 1: "Interviewer: " plus the question. Line 2: "Candidate: " plus one sentence, max 30 words, 4 to 5 key actions separated by commas, ending with an exclamation mark. Line 3: "Follow me for more...". No hashtags, no extra text.`;

  let lastError: unknown;
  for (let attempt = 0; attempt < 2; attempt++) {
    try {
      return parse(await chatJson(system, user, 0.6));
    } catch (e) {
      lastError = e;
    }
  }
  throw lastError;
}

export async function extractQuestions(raw: string): Promise<string[]> {
  const text = raw.trim().slice(0, 60000);
  if (!text) return [];

  const chunks: string[] = [];
  let current = "";
  for (const line of text.split("\n")) {
    if (current && current.length + line.length + 1 > 8000) {
      chunks.push(current);
      current = "";
    }
    current += line + "\n";
  }
  if (current.trim()) chunks.push(current);

  const system = [
    "You extract interview questions from messy pasted text.",
    'Reply with a single JSON object only: {"questions": ["..."]}.',
    "Rules:",
    "- Keep only genuine interview questions. Ignore answers, explanations, headings, numbering, links, and noise.",
    "- Remove numbering, bullets, and prefixes like Q1 or Question 3.",
    "- Fix spelling and spacing. Keep the meaning and original wording.",
    "- Never invent questions that are not in the text.",
    '- If no question exists, return {"questions": []}.',
  ].join("\n");

  const found: string[] = [];
  for (const chunk of chunks) {
    const out = await chatJson(system, `Text:\n"""\n${chunk}\n"""`, 0);
    const data = JSON.parse(out) as { questions?: unknown };
    if (Array.isArray(data.questions)) {
      for (const q of data.questions) {
        if (typeof q === "string" && q.trim()) found.push(q.trim());
      }
    }
  }

  const seen = new Set<string>();
  return found.filter((q) => {
    const key = q.toLowerCase().replace(/\s+/g, " ");
    if (seen.has(key)) return false;
    seen.add(key);
    return true;
  });
}
import "@/lib/fonts";
import { NextResponse } from "next/server";
import {
  getInstructions,
  markQuestionUsed,
  pickUnusedQuestion,
  savePost,
} from "@/lib/data";
import { generateContent } from "@/lib/groq";
import { buildSlides, svgToPng } from "@/lib/slides";
import { writeBinary } from "@/lib/storage";
import type { Post } from "@/lib/types";

export async function POST() {
  try {
    const q = await pickUnusedQuestion();
    if (!q) {
      return NextResponse.json(
        { error: "No unused questions. Add some in Content." },
        { status: 404 }
      );
    }

    const instructions = (await getInstructions())
      .filter((i) => i.enabled)
      .map((i) => i.text);

    const generated = await generateContent(q.question, instructions);

    const id = crypto.randomUUID();
    const svgs = buildSlides(q.question, generated);
    const pngs = await Promise.all(svgs.map((s) => svgToPng(s)));

    const images = pngs.map((_, i) => `posts/${id}/slide-${i + 1}.png`);
    await Promise.all(
      pngs.map((buf, i) => writeBinary(images[i], buf, "image/png"))
    );

    const post: Post = {
      id,
      createdAt: new Date().toISOString(),
      questionId: q.id,
      question: q.question,
      answer: generated.answer,
      caption: generated.caption,
      images,
    };

    await savePost(post);
    await markQuestionUsed(q.id, id);

    return NextResponse.json({ post });
  } catch (e) {
    return NextResponse.json(
      { error: e instanceof Error ? e.message : "Generation failed" },
      { status: 500 }
    );
  }
}
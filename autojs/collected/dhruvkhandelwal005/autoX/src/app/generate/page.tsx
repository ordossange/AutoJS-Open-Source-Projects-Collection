"use client";

import { useEffect, useState } from "react";
import { toast } from "sonner";
import { AppShell } from "@/components/app-shell";
import { PostCard } from "@/components/post-card";
import { Button } from "@/components/ui/button";
import type { Post, Question } from "@/lib/types";

export default function GeneratePage() {
  const [unused, setUnused] = useState<number | null>(null);
  const [loading, setLoading] = useState(false);
  const [post, setPost] = useState<Post | null>(null);

  async function refreshCount() {
    try {
      const res = await fetch("/api/questions");
      const data = (await res.json()) as { questions: Question[] };
      setUnused(data.questions.filter((q) => q.status === "unused").length);
    } catch {
      setUnused(null);
    }
  }

  useEffect(() => {
    void refreshCount();
  }, []);

  async function generate() {
    setLoading(true);
    try {
      const res = await fetch("/api/generate", { method: "POST" });
      const data = (await res.json()) as { post?: Post; error?: string };
      if (!res.ok || !data.post) throw new Error(data.error ?? "Failed");
      setPost(data.post);
      toast.success("Post generated");
      await refreshCount();
    } catch (e) {
      toast.error(e instanceof Error ? e.message : "Failed");
    } finally {
      setLoading(false);
    }
  }

  return (
    <AppShell>
      <div className="space-y-6">
        <div className="flex items-center justify-between gap-3">
          <p className="text-sm text-muted-foreground">
            Unused questions: {unused ?? "-"}
          </p>
          <Button onClick={generate} disabled={loading}>
            {loading ? "Generating..." : "Generate post"}
          </Button>
        </div>
        {post && <PostCard key={post.id} post={post} defaultOpen />}
      </div>
    </AppShell>
  );
}
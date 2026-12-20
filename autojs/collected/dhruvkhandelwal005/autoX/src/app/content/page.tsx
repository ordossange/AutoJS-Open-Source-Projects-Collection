"use client";

import { useEffect, useState } from "react";
import { toast } from "sonner";
import { AppShell } from "@/components/app-shell";
import { Badge } from "@/components/ui/badge";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Skeleton } from "@/components/ui/skeleton";
import { Textarea } from "@/components/ui/textarea";
import type { Question } from "@/lib/types";

export default function ContentPage() {
  const [questions, setQuestions] = useState<Question[] | null>(null);
  const [text, setText] = useState("");
  const [saving, setSaving] = useState(false);

  async function load() {
    try {
      const res = await fetch("/api/questions");
      const data = (await res.json()) as { questions: Question[] };
      setQuestions(data.questions);
    } catch {
      toast.error("Load failed");
      setQuestions([]);
    }
  }

  useEffect(() => {
    void load();
  }, []);

  async function add() {
    if (!text.trim()) return;
    setSaving(true);
    try {
      const res = await fetch("/api/questions", {
        method: "POST",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ raw: text }),
      });
      const data = (await res.json()) as {
        added?: Question[];
        found?: number;
        skipped?: number;
        error?: string;
      };
      if (!res.ok) throw new Error(data.error ?? "Failed");
      if (!data.found) {
        toast.error("No questions found in text");
      } else {
        toast.success(
          `${data.added?.length ?? 0} added, ${data.skipped ?? 0} duplicate`
        );
        setText("");
        await load();
      }
    } catch (e) {
      toast.error(e instanceof Error ? e.message : "Failed");
    } finally {
      setSaving(false);
    }
  }

  async function remove(id: string) {
    try {
      const res = await fetch(`/api/questions?id=${encodeURIComponent(id)}`, {
        method: "DELETE",
      });
      if (!res.ok) throw new Error();
      setQuestions((qs) => (qs ? qs.filter((q) => q.id !== id) : qs));
    } catch {
      toast.error("Delete failed");
    }
  }

  return (
    <AppShell>
      <div className="space-y-6">
        <Card>
          <CardHeader>
            <CardTitle>Add questions</CardTitle>
          </CardHeader>
          <CardContent className="space-y-3">
            <Textarea
              value={text}
              onChange={(e) => setText(e.target.value)}
              rows={8}
              placeholder="Paste anything. AI picks out the interview questions."
            />
            <Button onClick={add} disabled={saving || !text.trim()}>
              {saving ? "Extracting..." : "Extract and save"}
            </Button>
          </CardContent>
        </Card>

        <div className="space-y-2">
          {questions === null ? (
            <>
              <Skeleton className="h-12 w-full" />
              <Skeleton className="h-12 w-full" />
            </>
          ) : questions.length === 0 ? (
            <p className="text-sm text-muted-foreground">No questions yet.</p>
          ) : (
            questions.map((q) => (
              <div
                key={q.id}
                className="flex items-center justify-between gap-3 rounded-md border p-3"
              >
                <p className="text-sm">{q.question}</p>
                <div className="flex shrink-0 items-center gap-2">
                  <Badge variant={q.status === "used" ? "secondary" : "default"}>
                    {q.status}
                  </Badge>
                  <Button
                    variant="outline"
                    size="sm"
                    onClick={() => remove(q.id)}
                  >
                    Delete
                  </Button>
                </div>
              </div>
            ))
          )}
        </div>
      </div>
    </AppShell>
  );
}
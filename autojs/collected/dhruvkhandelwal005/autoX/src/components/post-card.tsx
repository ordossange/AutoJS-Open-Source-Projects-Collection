"use client";

import { useState } from "react";
import { toast } from "sonner";
import { Button } from "@/components/ui/button";
import { Card, CardContent, CardHeader, CardTitle } from "@/components/ui/card";
import { Textarea } from "@/components/ui/textarea";
import type { Post } from "@/lib/types";

export function PostCard({
  post,
  defaultOpen = false,
  onDelete,
}: {
  post: Post;
  defaultOpen?: boolean;
  onDelete?: (id: string) => Promise<void>;
}) {
  const [open, setOpen] = useState(defaultOpen);
  const [deleting, setDeleting] = useState(false);

  async function copyText(text: string) {
    try {
      await navigator.clipboard.writeText(text);
      toast.success("Copied");
    } catch {
      toast.error("Copy failed");
    }
  }

  async function copyImage(src: string) {
    try {
      const item = new ClipboardItem({
        "image/png": fetch(src).then((r) => {
          if (!r.ok) throw new Error("fetch failed");
          return r.blob();
        }),
      });
      await navigator.clipboard.write([item]);
      toast.success("Image copied");
    } catch {
      toast.error("Image copy failed");
    }
  }

  async function remove() {
    if (!onDelete) return;
    if (!window.confirm("Delete this post and its images?")) return;
    setDeleting(true);
    try {
      await onDelete(post.id);
    } finally {
      setDeleting(false);
    }
  }

  return (
    <Card>
      <CardHeader>
        <div className="flex items-start justify-between gap-3">
          <div>
            <CardTitle>{post.question}</CardTitle>
            <p className="mt-1 text-xs text-muted-foreground">
              {new Date(post.createdAt).toLocaleString()}
            </p>
          </div>
          <div className="flex shrink-0 gap-2">
            <Button
              variant="outline"
              size="sm"
              onClick={() => setOpen((o) => !o)}
            >
              {open ? "Hide" : "View"}
            </Button>
            {onDelete && (
              <Button
                variant="outline"
                size="sm"
                onClick={remove}
                disabled={deleting}
              >
                {deleting ? "Deleting..." : "Delete"}
              </Button>
            )}
          </div>
        </div>
      </CardHeader>
      {open && (
        <CardContent className="space-y-4">
          <div className="grid grid-cols-2 gap-3">
            {post.images.map((path, i) => {
              const src = `/api/image?pathname=${encodeURIComponent(path)}`;
              return (
                <div key={path} className="space-y-2">
                  <img
                    src={src}
                    alt={`Slide ${i + 1}`}
                    loading="lazy"
                    className="w-full rounded-md border"
                  />
                  <div className="flex items-center gap-3">
                    <Button
                      variant="outline"
                      size="sm"
                      onClick={() => copyImage(src)}
                    >
                      Copy
                    </Button>
                    <a
                      href={`${src}&download=1`}
                      download
                      className="text-xs text-muted-foreground underline"
                    >
                      Download
                    </a>
                  </div>
                </div>
              );
            })}
          </div>
          <div>
            <p className="mb-1 text-sm font-medium">Answer</p>
            <p className="whitespace-pre-wrap text-sm text-muted-foreground">
              {post.answer}
            </p>
          </div>
          <div className="space-y-2">
            <p className="text-sm font-medium">Caption</p>
            <Textarea readOnly value={post.caption} rows={8} />
            <Button size="sm" onClick={() => copyText(post.caption)}>
              Copy caption
            </Button>
          </div>
        </CardContent>
      )}
    </Card>
  );
}
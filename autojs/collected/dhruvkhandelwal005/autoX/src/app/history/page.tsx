"use client";

import { useEffect, useState } from "react";
import { toast } from "sonner";
import { AppShell } from "@/components/app-shell";
import { PostCard } from "@/components/post-card";
import { Button } from "@/components/ui/button";
import { Skeleton } from "@/components/ui/skeleton";
import type { Post } from "@/lib/types";

const PAGE_SIZE = 5;

type PageData = { posts: Post[]; nextOffset: number; hasMore: boolean };

export default function HistoryPage() {
  const [posts, setPosts] = useState<Post[]>([]);
  const [offset, setOffset] = useState(0);
  const [hasMore, setHasMore] = useState(false);
  const [loading, setLoading] = useState(true);

  async function loadPage(from: number) {
    setLoading(true);
    try {
      const res = await fetch(`/api/posts?offset=${from}&limit=${PAGE_SIZE}`);
      if (!res.ok) throw new Error();
      const data = (await res.json()) as PageData;
      setPosts((prev) => (from === 0 ? data.posts : [...prev, ...data.posts]));
      setOffset(data.nextOffset);
      setHasMore(data.hasMore);
    } catch {
      toast.error("Load failed");
    } finally {
      setLoading(false);
    }
  }

  useEffect(() => {
    void loadPage(0);
  }, []);

  async function handleDelete(id: string) {
    try {
      const res = await fetch(`/api/posts?id=${encodeURIComponent(id)}`, {
        method: "DELETE",
      });
      if (!res.ok) throw new Error();
      setPosts((prev) => prev.filter((p) => p.id !== id));
      setOffset((o) => Math.max(o - 1, 0));
      toast.success("Post deleted");
    } catch {
      toast.error("Delete failed");
    }
  }

  return (
    <AppShell>
      <div className="space-y-4">
        {posts.map((p) => (
          <PostCard key={p.id} post={p} onDelete={handleDelete} />
        ))}

        {loading && (
          <>
            <Skeleton className="h-20 w-full" />
            <Skeleton className="h-20 w-full" />
          </>
        )}

        {!loading && posts.length === 0 && (
          <p className="text-sm text-muted-foreground">No posts yet.</p>
        )}

        {!loading && hasMore && (
          <Button variant="outline" onClick={() => loadPage(offset)}>
            Load more
          </Button>
        )}
      </div>
    </AppShell>
  );
}
"use client";

import { useEffect, useState } from "react";
import { toast } from "sonner";
import { AppShell } from "@/components/app-shell";
import { Button } from "@/components/ui/button";
import { Input } from "@/components/ui/input";
import { Skeleton } from "@/components/ui/skeleton";
import { Switch } from "@/components/ui/switch";
import type { Instruction } from "@/lib/types";

export default function MindPage() {
  const [items, setItems] = useState<Instruction[] | null>(null);
  const [newText, setNewText] = useState("");
  const [saving, setSaving] = useState(false);

  useEffect(() => {
    async function load() {
      try {
        const res = await fetch("/api/instructions");
        const data = (await res.json()) as { instructions: Instruction[] };
        setItems(data.instructions);
      } catch {
        toast.error("Load failed");
        setItems([]);
      }
    }
    void load();
  }, []);

  function addLocal() {
    const t = newText.trim();
    if (!t) return;
    setItems((prev) => [
      ...(prev ?? []),
      { id: crypto.randomUUID(), text: t, enabled: true },
    ]);
    setNewText("");
  }

  function update(id: string, patch: Partial<Instruction>) {
    setItems((prev) =>
      prev ? prev.map((i) => (i.id === id ? { ...i, ...patch } : i)) : prev
    );
  }

  function remove(id: string) {
    setItems((prev) => (prev ? prev.filter((i) => i.id !== id) : prev));
  }

  async function save() {
    if (!items) return;
    setSaving(true);
    try {
      const res = await fetch("/api/instructions", {
        method: "PUT",
        headers: { "Content-Type": "application/json" },
        body: JSON.stringify({ instructions: items }),
      });
      const data = (await res.json()) as { instructions?: Instruction[] };
      if (!res.ok || !data.instructions) throw new Error();
      setItems(data.instructions);
      toast.success("Saved");
    } catch {
      toast.error("Save failed");
    } finally {
      setSaving(false);
    }
  }

  return (
    <AppShell>
      <div className="space-y-6">
        <div className="flex gap-2">
          <Input
            value={newText}
            onChange={(e) => setNewText(e.target.value)}
            onKeyDown={(e) => {
              if (e.key === "Enter") addLocal();
            }}
            placeholder="New instruction"
          />
          <Button variant="outline" onClick={addLocal}>
            Add
          </Button>
        </div>

        <div className="space-y-2">
          {items === null ? (
            <>
              <Skeleton className="h-12 w-full" />
              <Skeleton className="h-12 w-full" />
            </>
          ) : items.length === 0 ? (
            <p className="text-sm text-muted-foreground">
              No instructions yet.
            </p>
          ) : (
            items.map((i) => (
              <div
                key={i.id}
                className="flex items-center gap-3 rounded-md border p-3"
              >
                <Switch
                  checked={i.enabled}
                  onCheckedChange={(v) => update(i.id, { enabled: v })}
                />
                <Input
                  value={i.text}
                  onChange={(e) => update(i.id, { text: e.target.value })}
                />
                <Button variant="outline" size="sm" onClick={() => remove(i.id)}>
                  Delete
                </Button>
              </div>
            ))
          )}
        </div>

        <Button onClick={save} disabled={saving || items === null}>
          {saving ? "Saving..." : "Save changes"}
        </Button>
      </div>
    </AppShell>
  );
}
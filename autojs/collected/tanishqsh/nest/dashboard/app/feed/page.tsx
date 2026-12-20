"use client";

import { useState, useEffect } from "react";
import { getFeed, type FeedEntry } from "@/lib/api";

function timeAgo(dateStr: string): string {
  const diff = Date.now() - new Date(dateStr).getTime();
  const mins = Math.floor(diff / 60000);
  if (mins < 60) return `${mins}m`;
  const hours = Math.floor(mins / 60);
  if (hours < 24) return `${hours}h`;
  const days = Math.floor(hours / 24);
  return `${days}d`;
}

function FeedRow({ entry }: { entry: FeedEntry }) {
  const [open, setOpen] = useState(false);

  return (
    <div
      className="border-b border-[#1a1a1a] hover:bg-[var(--surface)] transition-colors cursor-pointer"
      onClick={() => setOpen(!open)}
    >
      {/* Compact row */}
      <div className="flex items-center gap-3 px-4 py-3">
        {/* Score dot */}
        <div
          className={`w-2 h-2 shrink-0 ${
            entry.overallScore >= 4
              ? "bg-emerald-400"
              : entry.overallScore >= 3
                ? "bg-yellow-400"
                : "bg-red-400"
          }`}
        />

        {/* Service */}
        <span className="text-[12px] text-white truncate flex-1 min-w-0">
          {entry.serviceUrl.replace("https://", "")}
        </span>

        {/* Badges */}
        <div className="flex items-center gap-2 shrink-0">
          <span className="text-[10px] text-[var(--accent)] border border-[var(--accent)]/20 px-1.5 py-px">
            {entry.category}
          </span>

          <span className="text-[10px] text-[var(--muted)] tabular-nums">
            {entry.overallScore}
          </span>

          {entry.raterModel && (
            <span className="text-[10px] text-[#555]">
              {entry.raterModel}
            </span>
          )}

          {entry.telemetry.responseTimeMs != null && (
            <span className="text-[10px] text-[#444] tabular-nums">
              {entry.telemetry.responseTimeMs}ms
            </span>
          )}

          <span className="text-[10px] text-[#333] tabular-nums w-8 text-right">
            {timeAgo(entry.createdAt)}
          </span>
        </div>
      </div>

      {/* Expanded detail */}
      {open && (
        <div className="px-4 pb-4 pl-9">
          {entry.comment && (
            <p className="text-[12px] text-neutral-300 leading-relaxed mb-2">
              {entry.comment}
            </p>
          )}
          <div className="flex gap-4 text-[10px] text-[#555]">
            {entry.agentName && <span>agent: {entry.agentName}</span>}
            <span>quality: {entry.qualityScore}/5</span>
            {entry.telemetry.costUsd != null && (
              <span>${entry.telemetry.costUsd.toFixed(4)}</span>
            )}
          </div>
        </div>
      )}
    </div>
  );
}

export default function FeedPage() {
  const [entries, setEntries] = useState<FeedEntry[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getFeed(100)
      .then((data) => setEntries(data.ratings))
      .finally(() => setLoading(false));
  }, []);

  return (
    <div>
      <div className="mb-6">
        <pre className="text-[9px] text-[#333] leading-tight mb-3 select-none">{`╔══════════════════════════════════════╗
║  activity feed                       ║
╚══════════════════════════════════════╝`}</pre>
        <div className="flex items-baseline justify-between">
          <h1 className="text-[13px] text-white">
            Recent reviews
            <span className="text-[#444] ml-2">({entries.length})</span>
          </h1>
        </div>
      </div>

      {loading && (
        <div className="text-[#444] text-[11px] py-16 text-center">loading...</div>
      )}

      {!loading && entries.length === 0 && (
        <div className="text-[#444] text-[11px] py-16 text-center">
          No reviews submitted yet.
        </div>
      )}

      <div className="border border-[var(--border)]">
        {/* Header */}
        <div className="flex items-center gap-3 px-4 py-2 border-b border-[var(--border)] text-[10px] text-[#444]">
          <span className="w-2 shrink-0" />
          <span className="flex-1">Service</span>
          <div className="flex items-center gap-2 shrink-0">
            <span className="w-16">Category</span>
            <span className="w-8">Score</span>
            <span className="w-20">Model</span>
            <span className="w-14">Latency</span>
            <span className="w-8 text-right">Age</span>
          </div>
        </div>

        {entries.map((e) => (
          <FeedRow key={e.id} entry={e} />
        ))}
      </div>
    </div>
  );
}

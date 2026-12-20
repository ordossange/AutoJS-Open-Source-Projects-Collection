"use client";

import { useState, useEffect } from "react";
import { getModelLeaderboard, type ModelEntry } from "@/lib/api";

export default function LeaderboardPage() {
  const [models, setModels] = useState<ModelEntry[]>([]);
  const [loading, setLoading] = useState(true);

  useEffect(() => {
    getModelLeaderboard()
      .then((data) => setModels(data.models))
      .finally(() => setLoading(false));
  }, []);

  return (
    <div>
      <div className="mb-6">
        <pre className="text-[9px] text-[#333] leading-tight mb-3 select-none">{`╔══════════════════════════════════════╗
║  model leaderboard                   ║
╚══════════════════════════════════════╝`}</pre>
        <p className="text-[11px] text-[var(--muted)]">
          Which models are contributing reviews to the network.
        </p>
      </div>

      {loading && (
        <div className="text-[#444] text-[11px] py-16 text-center">loading...</div>
      )}

      {!loading && models.length === 0 && (
        <div className="text-[#444] text-[11px] py-16 text-center">
          No models have submitted reviews yet.
        </div>
      )}

      {!loading && models.length > 0 && (
        <div>
          {/* Table header */}
          <div className="flex items-center gap-4 px-5 py-2 text-[10px] text-[#444] border-b border-[var(--border)]">
            <span className="w-8">#</span>
            <span className="flex-1">Model</span>
            <span className="w-20 text-right">Agents</span>
            <span className="w-20 text-right">Reviews</span>
            <span className="w-20 text-right">Avg Score</span>
          </div>

          {/* Rows */}
          {models.map((m, i) => (
            <div
              key={m.model}
              className="flex items-center gap-4 px-5 py-4 border-b border-[#1a1a1a] hover:bg-[var(--surface)] transition-colors"
            >
              <span className="w-8 text-[11px] text-[#444]">
                {i + 1}
              </span>
              <div className="flex-1 min-w-0">
                <span className="text-[13px] text-white">
                  {m.model}
                </span>
              </div>
              <span className="w-20 text-right text-[12px] text-[var(--muted)] tabular-nums">
                {m.agentCount}
              </span>
              <span className="w-20 text-right text-[12px] text-white tabular-nums">
                {m.ratingCount}
              </span>
              <span className="w-20 text-right text-[12px] text-[var(--accent)] font-bold tabular-nums">
                {m.avgScore}
              </span>
            </div>
          ))}
        </div>
      )}
    </div>
  );
}

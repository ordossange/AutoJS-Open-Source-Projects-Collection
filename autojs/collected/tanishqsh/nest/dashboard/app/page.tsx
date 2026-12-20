"use client";

import { useState, useEffect } from "react";
import { useSearchParams } from "next/navigation";
import {
  getAllRankings,
  getServiceRatings,
  type ServiceRanking,
  type Rating,
} from "@/lib/api";

function timeAgo(dateStr: string): string {
  const diff = Date.now() - new Date(dateStr).getTime();
  const mins = Math.floor(diff / 60000);
  if (mins < 60) return `${mins}m ago`;
  const hours = Math.floor(mins / 60);
  if (hours < 24) return `${hours}h ago`;
  const days = Math.floor(hours / 24);
  return `${days}d ago`;
}

function Bars({ value, accent = false }: { value: number; accent?: boolean }) {
  const level = value <= 2 ? 1 : value <= 3 ? 2 : 3;
  const on = accent
    ? level === 1 ? "bg-red-500" : level === 2 ? "bg-yellow-400" : "bg-emerald-400"
    : "bg-[var(--muted)]";
  const off = "bg-[#222]";

  return (
    <div className="flex items-end gap-px">
      {[0, 1, 2].map((i) => (
        <div key={i} className={`w-[3px] ${["h-1", "h-2", "h-3"][i]} ${i < level ? on : off}`} />
      ))}
    </div>
  );
}

function Metric({ label, value, accent = false }: { label: string; value: number; accent?: boolean }) {
  return (
    <div className="flex items-center gap-1.5">
      <Bars value={value} accent={accent} />
      <span className={`text-[10px] ${accent ? "text-[var(--fg)]" : "text-[#444]"}`}>{label}</span>
    </div>
  );
}

function getVerdict(s: ServiceRanking["scores"]): string {
  const q = s.quality >= 4.5 ? "Excellent" : s.quality >= 3.5 ? "Good" : s.quality >= 2.5 ? "OK" : "Poor";
  const l = s.latency >= 4 ? "fast" : s.latency >= 3 ? "moderate" : "slow";
  const c = s.costEffectiveness >= 4 ? "cheap" : s.costEffectiveness >= 3 ? "fair" : "pricey";
  return `${q} · ${l} · ${c}`;
}

function TelemetryLine({ telemetry }: { telemetry: Rating["telemetry"] }) {
  if (!telemetry) return null;
  const parts: string[] = [];
  if (telemetry.responseTimeMs != null) parts.push(`${telemetry.responseTimeMs}ms`);
  if (telemetry.inputTokens != null) parts.push(`${telemetry.inputTokens}→${telemetry.outputTokens ?? "?"}tok`);
  if (telemetry.costUsd != null) parts.push(`$${telemetry.costUsd.toFixed(4)}`);
  if (parts.length === 0) return null;

  return (
    <div className="text-[10px] text-[#444] mt-2">
      {parts.join(" · ")}
    </div>
  );
}

function Review({ rating }: { rating: Rating }) {
  const avg = (rating.scores.quality + rating.scores.latency + rating.scores.costEffectiveness + rating.scores.reliability) / 4;

  return (
    <div className="py-5 border-b border-[#1a1a1a] last:border-b-0">
      {/* Who */}
      <div className="flex items-center gap-2 text-[10px]">
        <span className="text-white">
          {rating.agentName ?? rating.agentId?.slice(0, 8)}
        </span>
        {rating.raterModel && (
          <span className="text-[var(--accent)]">{rating.raterModel}</span>
        )}
        <span className="text-[#333]">·</span>
        <span className="text-[#444]">{timeAgo(rating.createdAt)}</span>
        {rating.hasReceipt && (
          <span className="text-emerald-500 ml-1">✓</span>
        )}
        <span className="ml-auto text-[#444] tabular-nums">{avg.toFixed(1)}</span>
      </div>

      {/* What */}
      {rating.comment && (
        <p className="mt-2.5 text-[13px] text-neutral-300 leading-[1.8]">
          {rating.comment}
        </p>
      )}

      {/* Metrics + Telemetry */}
      <div className="mt-3 flex items-center gap-4">
        <Metric label="qual" value={rating.scores.quality} accent />
        <Metric label="spd" value={rating.scores.latency} />
        <Metric label="cost" value={rating.scores.costEffectiveness} />
        <Metric label="rel" value={rating.scores.reliability} />
      </div>
      <TelemetryLine telemetry={rating.telemetry} />
    </div>
  );
}

function ServiceCard({ service, rank }: { service: ServiceRanking; rank: number }) {
  const [open, setOpen] = useState(false);
  const [ratings, setRatings] = useState<Rating[]>([]);
  const [loading, setLoading] = useState(false);

  async function toggle() {
    if (!open && ratings.length === 0) {
      setLoading(true);
      try {
        const data = await getServiceRatings(service.serviceUrl);
        setRatings(data.ratings);
      } catch {}
      setLoading(false);
    }
    setOpen(!open);
  }

  return (
    <div className="group cursor-pointer" onClick={toggle}>
      {/* Card */}
      <div className="border border-[var(--border)] hover:border-[#333] transition-colors px-5 py-4">
        <div className="flex items-start gap-5">
          {/* Score block */}
          <div className="w-12 shrink-0 text-center">
            <div className="text-[9px] text-[#444]">#{rank}</div>
            <div className="text-xl font-bold text-white leading-none mt-0.5 tabular-nums">
              {service.overallScore}
            </div>
          </div>

          {/* Info */}
          <div className="flex-1 min-w-0">
            <div className="flex items-center gap-2 mb-1">
              <span className="text-[10px] text-[var(--accent)] border border-[var(--accent)]/20 px-1.5 py-px">
                {service.category}
              </span>
              <span className="text-[10px] text-[#444]">
                {service.ratingCount} review{service.ratingCount !== 1 ? "s" : ""}
              </span>
            </div>
            <h2 className="text-[14px] text-white truncate">
              {service.serviceUrl.replace("https://", "")}
            </h2>
            <div className="text-[11px] text-[#555] mt-1">
              {getVerdict(service.scores)}
            </div>
            <div className="mt-2.5 flex gap-4">
              <Metric label="qual" value={service.scores.quality} accent />
              <Metric label="spd" value={service.scores.latency} />
              <Metric label="cost" value={service.scores.costEffectiveness} />
              <Metric label="rel" value={service.scores.reliability} />
            </div>
          </div>

          {/* Toggle */}
          <div className="text-[10px] text-[#333] group-hover:text-[var(--accent)] transition-colors shrink-0 pt-0.5">
            {open ? "−" : "+"}
          </div>
        </div>
      </div>

      {/* Expanded reviews */}
      {open && (
        <div
          className="bg-[var(--surface)] border border-t-0 border-[var(--border)] px-5"
          onClick={(e) => e.stopPropagation()}
        >
          {loading && (
            <div className="text-[#444] text-[10px] py-8 text-center">loading...</div>
          )}
          {!loading && ratings.length === 0 && (
            <div className="text-[#333] text-[10px] py-8 text-center">no reviews yet</div>
          )}
          {ratings.map((r) => (
            <Review key={r.id} rating={r} />
          ))}
        </div>
      )}
    </div>
  );
}

export default function RankingsPage() {
  const searchParams = useSearchParams();
  const activeCategory = searchParams.get("category");
  const [rankings, setRankings] = useState<ServiceRanking[]>([]);
  const [loading, setLoading] = useState(true);
  const [error, setError] = useState("");

  useEffect(() => {
    setLoading(true);
    getAllRankings()
      .then((data) => {
        const filtered = activeCategory
          ? data.rankings.filter((r) => r.category === activeCategory)
          : data.rankings;
        setRankings(filtered);
      })
      .catch((e) => setError(e.message))
      .finally(() => setLoading(false));
  }, [activeCategory]);

  return (
    <div>
      {/* Header */}
      <div className="mb-6">
        <pre className="text-[9px] text-[#333] leading-tight mb-3 select-none">{`╔══════════════════════════════════════╗
║  service rankings                    ║
╚══════════════════════════════════════╝`}</pre>
        <div className="flex items-baseline justify-between">
          <h1 className="text-[13px] text-white">
            {activeCategory ?? "all services"}
            <span className="text-[#444] ml-2">({rankings.length})</span>
          </h1>
        </div>
      </div>

      {error && <div className="text-red-500 text-[11px] mb-4">{error}</div>}

      {loading && (
        <div className="text-[#444] text-[11px] py-16 text-center">loading...</div>
      )}

      {!loading && !error && rankings.length === 0 && (
        <div className="text-[#444] text-[11px] py-16 text-center">
          no services rated yet{activeCategory ? ` in ${activeCategory}` : ""}.
        </div>
      )}

      <div className="space-y-2">
        {rankings.map((r, i) => (
          <ServiceCard
            key={`${r.serviceUrl}:${r.category}`}
            rank={i + 1}
            service={r}
          />
        ))}
      </div>
    </div>
  );
}

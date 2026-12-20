import type {
  ReviewSample,
  RiskAssessment,
  RiskLevel,
  RiskSeverity,
  RiskSignal,
} from './types';

export const RISK_RULE_VERSION = 1 as const;
export const RISK_SIGNAL_WEIGHTS: Readonly<Record<RiskSeverity, number>> = {
  high: 55,
  medium: 30,
  weak: 12,
};

interface RiskRule {
  code: string;
  label: string;
  severity: RiskSeverity;
  matches: (text: string) => boolean;
}

export interface SingleReviewRisk {
  score: number;
  signals: Omit<RiskSignal, 'matchedReviewCount'>[];
}

export interface ReviewBatchRisk extends RiskAssessment {
  samples: ReviewSample[];
  analyzedReviewCount: number;
}

const RISK_RULES: readonly RiskRule[] = [
  {
    code: 'review_incentive',
    label: '好评奖励诱导',
    severity: 'high',
    matches: (text) => /(?:好评|五星).{0,8}(?:返现|红包|优惠券|奖励)/i.test(text),
  },
  {
    code: 'off_platform_contact',
    label: '站外联系或扫码引导',
    severity: 'high',
    matches: (text) => /(?:加.{0,3}(?:微信|v信|vx)|扫码.{0,8}(?:领|返|加群))/i.test(text),
  },
  {
    code: 'promotional_call',
    label: '营销号召表达',
    severity: 'medium',
    matches: (text) => /姐妹们冲|闭眼入|赶紧冲|限时优惠|关注有礼|收藏店铺/i.test(text),
  },
  {
    code: 'absolute_claim',
    label: '绝对化夸张表达',
    severity: 'medium',
    matches: (text) => /全网第一|百分百好评|绝对.{0,4}最好|完美无缺|天花板级别/i.test(text),
  },
  {
    code: 'template_phrase',
    label: '常见模板表达',
    severity: 'weak',
    matches: (text) => /绝绝子|yyds|无限回购|强烈推荐|良心商家|不踩雷/i.test(text),
  },
  {
    code: 'generic_praise',
    label: '泛化好评表达',
    severity: 'weak',
    matches: (text) => /味道不错|非常好吃|分量很足|价格实惠|服务很好/i.test(text),
  },
  {
    code: 'short_generic',
    label: '过短且信息有限',
    severity: 'weak',
    matches: (text) => text.length <= 10 && /好吃|不错|满意|推荐|很好|实惠/i.test(text),
  },
  {
    code: 'excessive_punctuation',
    label: '重复感叹符号',
    severity: 'weak',
    matches: (text) => /[!！]{3,}|[?？]{3,}/.test(text),
  },
];

function normalizeReview(text: string): string {
  return text.trim().replace(/\s+/g, ' ');
}

function roundScore(value: number): number {
  return Math.round(value * 100) / 100;
}

export function getRiskLevel(score: number, signalCount: number): RiskLevel {
  if (signalCount === 0) return 'insufficient';
  if (score < 30) return 'low';
  if (score < 60) return 'medium';
  return 'high';
}

export function assessSingleReview(text: string): SingleReviewRisk {
  const normalized = normalizeReview(text);
  if (!normalized) return { score: 0, signals: [] };

  const signals = RISK_RULES.filter((rule) => rule.matches(normalized)).map((rule) => ({
    code: rule.code,
    label: rule.label,
    severity: rule.severity,
  }));
  const score = Math.min(
    100,
    signals.reduce((total, signal) => total + RISK_SIGNAL_WEIGHTS[signal.severity], 0),
  );

  return { score, signals };
}

export function assessReviewBatch(reviews: readonly string[]): ReviewBatchRisk {
  const results = reviews
    .map((text) => ({ text: normalizeReview(text), risk: assessSingleReview(text) }))
    .filter((result) => result.text.length > 0);

  if (results.length === 0) {
    return {
      score: 0,
      level: 'insufficient',
      signals: [],
      samples: [],
      analyzedReviewCount: 0,
    };
  }

  const highestScore = Math.max(...results.map((result) => result.risk.score));
  const averageScore =
    results.reduce((total, result) => total + result.risk.score, 0) / results.length;
  const score = roundScore(0.6 * highestScore + 0.4 * averageScore);

  const signalsByCode = new Map<string, RiskSignal>();
  results.forEach(({ risk }) => {
    risk.signals.forEach((signal) => {
      const existing = signalsByCode.get(signal.code);
      signalsByCode.set(signal.code, {
        ...signal,
        matchedReviewCount: (existing?.matchedReviewCount ?? 0) + 1,
      });
    });
  });
  const signals = Array.from(signalsByCode.values()).sort(
    (left, right) =>
      RISK_SIGNAL_WEIGHTS[right.severity] - RISK_SIGNAL_WEIGHTS[left.severity] ||
      right.matchedReviewCount - left.matchedReviewCount ||
      left.code.localeCompare(right.code),
  );
  const samples = results
    .filter((result) => result.risk.signals.length > 0)
    .sort((left, right) => right.risk.score - left.risk.score)
    .slice(0, 4)
    .map(({ text, risk }) => ({
      text: text.slice(0, 120),
      score: risk.score,
      signalCodes: risk.signals.map((signal) => signal.code),
    }));

  return {
    score,
    level: getRiskLevel(score, signals.length),
    signals,
    samples,
    analyzedReviewCount: results.length,
  };
}

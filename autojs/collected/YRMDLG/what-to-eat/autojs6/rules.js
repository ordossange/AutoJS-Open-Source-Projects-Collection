'use strict';

var RISK_SIGNAL_WEIGHTS = {
  high: 55,
  medium: 30,
  weak: 12,
};

var RISK_RULES = [
  {
    code: 'review_incentive',
    label: '好评奖励诱导',
    severity: 'high',
    pattern: /(?:好评|五星).{0,8}(?:返现|红包|优惠券|奖励)/i,
  },
  {
    code: 'off_platform_contact',
    label: '站外联系或扫码引导',
    severity: 'high',
    pattern: /(?:加.{0,3}(?:微信|v信|vx)|扫码.{0,8}(?:领|返|加群))/i,
  },
  {
    code: 'promotional_call',
    label: '营销号召表达',
    severity: 'medium',
    pattern: /姐妹们冲|闭眼入|赶紧冲|限时优惠|关注有礼|收藏店铺/i,
  },
  {
    code: 'absolute_claim',
    label: '绝对化夸张表达',
    severity: 'medium',
    pattern: /全网第一|百分百好评|绝对.{0,4}最好|完美无缺|天花板级别/i,
  },
  {
    code: 'template_phrase',
    label: '常见模板表达',
    severity: 'weak',
    pattern: /绝绝子|yyds|无限回购|强烈推荐|良心商家|不踩雷/i,
  },
  {
    code: 'generic_praise',
    label: '泛化好评表达',
    severity: 'weak',
    pattern: /味道不错|非常好吃|分量很足|价格实惠|服务很好/i,
  },
  {
    code: 'short_generic',
    label: '过短且信息有限',
    severity: 'weak',
    matches: function (text) {
      return text.length <= 10 && /好吃|不错|满意|推荐|很好|实惠/i.test(text);
    },
  },
  {
    code: 'excessive_punctuation',
    label: '重复感叹符号',
    severity: 'weak',
    pattern: /[!！]{3,}|[?？]{3,}/,
  },
];

function normalizeReview(text) {
  return String(text == null ? '' : text).trim().replace(/\s+/g, ' ');
}

function roundScore(value) {
  return Math.round(value * 100) / 100;
}

function getRiskLevel(score, signalCount) {
  if (signalCount === 0) return 'insufficient';
  if (score < 30) return 'low';
  if (score < 60) return 'medium';
  return 'high';
}

function matchesRule(rule, text) {
  return rule.matches ? rule.matches(text) : rule.pattern.test(text);
}

function assessSingleReview(text) {
  var normalized = normalizeReview(text);
  if (!normalized) return { score: 0, signals: [] };

  var signals = [];
  var score = 0;
  for (var index = 0; index < RISK_RULES.length; index += 1) {
    var rule = RISK_RULES[index];
    if (!matchesRule(rule, normalized)) continue;
    signals.push({ code: rule.code, label: rule.label, severity: rule.severity });
    score += RISK_SIGNAL_WEIGHTS[rule.severity];
  }

  return { score: Math.min(100, score), signals: signals };
}

function assessReviewBatch(reviews) {
  var results = [];
  for (var index = 0; index < reviews.length; index += 1) {
    var text = normalizeReview(reviews[index]);
    if (text) results.push({ text: text, risk: assessSingleReview(text) });
  }

  if (results.length === 0) {
    return {
      score: 0,
      level: 'insufficient',
      signals: [],
      samples: [],
      analyzedReviewCount: 0,
    };
  }

  var highestScore = 0;
  var totalScore = 0;
  var signalsByCode = Object.create(null);
  for (var resultIndex = 0; resultIndex < results.length; resultIndex += 1) {
    var result = results[resultIndex];
    highestScore = Math.max(highestScore, result.risk.score);
    totalScore += result.risk.score;
    for (var signalIndex = 0; signalIndex < result.risk.signals.length; signalIndex += 1) {
      var signal = result.risk.signals[signalIndex];
      var existing = signalsByCode[signal.code];
      signalsByCode[signal.code] = {
        code: signal.code,
        label: signal.label,
        severity: signal.severity,
        matchedReviewCount: existing ? existing.matchedReviewCount + 1 : 1,
      };
    }
  }

  var score = roundScore(0.6 * highestScore + 0.4 * (totalScore / results.length));
  var signals = Object.keys(signalsByCode).map(function (code) {
    return signalsByCode[code];
  });
  signals.sort(function (left, right) {
    return (
      RISK_SIGNAL_WEIGHTS[right.severity] - RISK_SIGNAL_WEIGHTS[left.severity] ||
      right.matchedReviewCount - left.matchedReviewCount ||
      left.code.localeCompare(right.code)
    );
  });

  var samples = results
    .filter(function (result) {
      return result.risk.signals.length > 0;
    })
    .sort(function (left, right) {
      return right.risk.score - left.risk.score;
    })
    .slice(0, 4)
    .map(function (result) {
      return {
        text: result.text.slice(0, 120),
        score: result.risk.score,
        signalCodes: result.risk.signals.map(function (signal) {
          return signal.code;
        }),
      };
    });

  return {
    score: score,
    level: getRiskLevel(score, signals.length),
    signals: signals,
    samples: samples,
    analyzedReviewCount: results.length,
  };
}

module.exports = {
  RISK_RULES: RISK_RULES,
  RISK_SIGNAL_WEIGHTS: RISK_SIGNAL_WEIGHTS,
  assessReviewBatch: assessReviewBatch,
  assessSingleReview: assessSingleReview,
  getRiskLevel: getRiskLevel,
};

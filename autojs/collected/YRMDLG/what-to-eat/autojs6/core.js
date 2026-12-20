'use strict';

var riskRules = require('./rules');

var CAPTURE_IMPORT_URL = 'https://what-to-eat-zeta-ten.vercel.app/';
var MAX_CAPTURE_IMPORT_URL_LENGTH = 6000;
var UI_NOISE_PATTERN = /^(?:全部|有图|最新|默认|按时间|商家回复|展开|收起|查看更多|写评价|评价|推荐菜|店铺|首页|购物车|我的|订单|客服|分享|收藏|举报|点赞|筛选|排序)(?:\s*[（(]?\d+[）)]?)?$/;
var DISH_SUFFIX_PATTERN = /((?:螺蛳粉|麻辣烫|酸辣粉|牛肉面|刀削面|热干面|炸酱面|蛋炒饭|炸鸡)|[\u4e00-\u9fffA-Za-z0-9]{1,18}?(?:炒饭|盖饭|拌饭|米饭|拉面|拌面|汤面|面条|米线|河粉|米粉|馄饨|水饺|饺子|包子|烧卖|火锅|烧烤|串串|鸡排|汉堡|披萨|寿司|沙拉|蛋糕|奶茶|咖啡|果汁|排骨|牛排|豆腐|鸡翅|鸡腿|牛肉|羊肉|猪肉|虾|鱼|粥|汤|面|粉|饭))/g;

function normalizeText(value) {
  return String(value == null ? '' : value).trim().replace(/\s+/g, ' ');
}

function normalizeKey(value) {
  var key = normalizeText(value);
  if (typeof key.normalize === 'function') key = key.normalize('NFKC');
  return key.toLocaleLowerCase('zh-CN');
}

function toArray(value) {
  if (!value) return [];
  if (Array.isArray(value)) return value;
  if (typeof value.length === 'number') {
    var array = [];
    for (var index = 0; index < value.length; index += 1) array.push(value[index]);
    return array;
  }
  if (typeof value.size === 'function' && typeof value.get === 'function') {
    var list = [];
    for (var listIndex = 0; listIndex < value.size(); listIndex += 1) {
      list.push(value.get(listIndex));
    }
    return list;
  }
  return [];
}

function numberOrNull(value) {
  var number = Number(value);
  return isFinite(number) ? number : null;
}

function normalizeBounds(bounds) {
  if (!bounds) return null;
  var left = numberOrNull(bounds.left);
  var top = numberOrNull(bounds.top);
  var right = numberOrNull(bounds.right);
  var bottom = numberOrNull(bounds.bottom);
  if (left === null || top === null || right === null || bottom === null) return null;
  return { left: left, top: top, right: right, bottom: bottom };
}

function mapOcrResults(results, screenIndex) {
  var mapped = [];
  var source = toArray(results);
  for (var index = 0; index < source.length; index += 1) {
    var result = source[index];
    if (!result || typeof result.label !== 'string') continue;
    var text = normalizeText(result.label);
    if (!text) continue;
    var confidence = numberOrNull(result.confidence);
    mapped.push({
      text: text,
      confidence: confidence === null ? null : Math.max(0, Math.min(1, confidence)),
      bounds: normalizeBounds(result.bounds),
      screenIndex: Number(screenIndex) || 0,
    });
  }

  mapped.sort(function (left, right) {
    var leftTop = left.bounds ? left.bounds.top : Number.MAX_SAFE_INTEGER;
    var rightTop = right.bounds ? right.bounds.top : Number.MAX_SAFE_INTEGER;
    var leftX = left.bounds ? left.bounds.left : Number.MAX_SAFE_INTEGER;
    var rightX = right.bounds ? right.bounds.left : Number.MAX_SAFE_INTEGER;
    return leftTop - rightTop || leftX - rightX || left.text.localeCompare(right.text);
  });
  return mapped;
}

function countCjk(text) {
  var matches = text.match(/[\u3400-\u4dbf\u4e00-\u9fff]/g);
  return matches ? matches.length : 0;
}

function isInsideRegion(bounds, region) {
  if (!region || !bounds) return true;
  var centerX = (bounds.left + bounds.right) / 2;
  var centerY = (bounds.top + bounds.bottom) / 2;
  return (
    centerX >= region.left &&
    centerX <= region.right &&
    centerY >= region.top &&
    centerY <= region.bottom
  );
}

function extractReviewTexts(items, options) {
  var settings = options || {};
  var minCjk = settings.minCjk == null ? 4 : settings.minCjk;
  var maxLength = settings.maxLength == null ? 500 : settings.maxLength;
  var source = toArray(items);
  var seen = Object.create(null);
  var reviews = [];

  for (var index = 0; index < source.length; index += 1) {
    var item = source[index];
    var text = normalizeText(typeof item === 'string' ? item : item && item.text);
    var bounds = typeof item === 'string' ? null : item && item.bounds;
    if (!text || text.length > maxLength || countCjk(text) < minCjk) continue;
    if (!isInsideRegion(bounds, settings.region)) continue;
    if (UI_NOISE_PATTERN.test(text) || /^\d{4}[./-]\d{1,2}[./-]\d{1,2}/.test(text)) continue;
    var key = normalizeKey(text);
    if (seen[key]) continue;
    seen[key] = true;
    reviews.push(text);
  }
  return reviews;
}

function mergeReviewTexts(existingReviews, incomingReviews) {
  var reviews = [];
  var newReviews = [];
  var seen = Object.create(null);
  var existing = toArray(existingReviews);
  var incoming = toArray(incomingReviews);

  for (var index = 0; index < existing.length; index += 1) {
    var existingText = normalizeText(existing[index]);
    var existingKey = normalizeKey(existingText);
    if (!existingText || seen[existingKey]) continue;
    seen[existingKey] = true;
    reviews.push(existingText);
  }
  for (var incomingIndex = 0; incomingIndex < incoming.length; incomingIndex += 1) {
    var incomingText = normalizeText(incoming[incomingIndex]);
    var incomingKey = normalizeKey(incomingText);
    if (!incomingText || seen[incomingKey]) continue;
    seen[incomingKey] = true;
    reviews.push(incomingText);
    newReviews.push(incomingText);
  }

  return { reviews: reviews, newReviews: newReviews, newCount: newReviews.length };
}

function normalizeDishName(value) {
  return normalizeText(value)
    .replace(/^[#【\[]+|[】\]#]+$/g, '')
    .replace(/(?:\d+\s*人推荐|月售\s*\d+|[¥￥]\s*\d+(?:\.\d+)?)$/g, '')
    .trim();
}

function isDishCandidate(value) {
  var name = normalizeDishName(value);
  return name.length >= 2 && name.length <= 20 && countCjk(name) >= 1;
}

function extractDishNamesFromReview(review) {
  var text = normalizeText(review);
  var names = [];
  var seen = Object.create(null);
  DISH_SUFFIX_PATTERN.lastIndex = 0;
  var match;
  while ((match = DISH_SUFFIX_PATTERN.exec(text)) !== null) {
    var name = normalizeDishName(match[1]).replace(
      /^(?:今天|这次|刚刚|我|我们)?(?:点了|点的|吃了|吃的|尝了|尝的|要了|这份|一份|他家|他们家|店里|店里的)/,
      '',
    );
    if (!isDishCandidate(name) || seen[name]) continue;
    seen[name] = true;
    names.push(name);
  }
  return names;
}

function extractRecommendedDishNames(labels) {
  var names = [];
  var seen = Object.create(null);
  var source = toArray(labels);
  for (var index = 0; index < source.length; index += 1) {
    var text = normalizeText(source[index]).replace(
      /^(?:推荐菜|商家推荐|店铺推荐|必点|招牌菜)\s*[:：]?\s*/,
      '',
    );
    var parts = text.split(/[、,，;；|/·\n]+/);
    for (var partIndex = 0; partIndex < parts.length; partIndex += 1) {
      var name = normalizeDishName(parts[partIndex]);
      if (!isDishCandidate(name) || seen[name]) continue;
      seen[name] = true;
      names.push(name);
    }
  }
  return names;
}

function extractDishMentions(reviews, recommendedLabels) {
  var mentions = Object.create(null);
  var reviewSource = toArray(reviews);
  for (var reviewIndex = 0; reviewIndex < reviewSource.length; reviewIndex += 1) {
    var reviewNames = extractDishNamesFromReview(reviewSource[reviewIndex]);
    for (var nameIndex = 0; nameIndex < reviewNames.length; nameIndex += 1) {
      var reviewName = reviewNames[nameIndex];
      var reviewKey = normalizeKey(reviewName).replace(/\s+/g, '');
      var reviewMention = mentions[reviewKey] || {
        name: reviewName,
        reviewCount: 0,
        recommended: false,
      };
      reviewMention.reviewCount += 1;
      mentions[reviewKey] = reviewMention;
    }
  }

  var recommendedNames = extractRecommendedDishNames(recommendedLabels);
  for (var recommendedIndex = 0; recommendedIndex < recommendedNames.length; recommendedIndex += 1) {
    var recommendedName = recommendedNames[recommendedIndex];
    var recommendedKey = normalizeKey(recommendedName)
      .replace(/\s+/g, '')
      .toLocaleLowerCase('zh-CN');
    var recommendedMention = mentions[recommendedKey] || {
      name: recommendedName,
      reviewCount: 0,
      recommended: false,
    };
    recommendedMention.recommended = true;
    mentions[recommendedKey] = recommendedMention;
  }

  return Object.keys(mentions)
    .map(function (key) {
      var mention = mentions[key];
      var sources = [];
      if (mention.recommended) sources.push('recommended');
      if (mention.reviewCount > 0) sources.push('review');
      return {
        name: mention.name,
        mentionCount: Math.max(mention.reviewCount, mention.recommended ? 1 : 0),
        sources: sources,
      };
    })
    .sort(function (left, right) {
      return right.mentionCount - left.mentionCount || left.name.localeCompare(right.name);
    })
    .slice(0, 20);
}

function normalizeShopCandidates(candidates) {
  var source = toArray(candidates);
  var seen = Object.create(null);
  var normalized = [];
  for (var index = 0; index < source.length; index += 1) {
    var candidate = source[index] || {};
    var name = normalizeText(candidate.name);
    if (!name) continue;
    var platformShopId = candidate.platformShopId == null
      ? null
      : normalizeText(candidate.platformShopId) || null;
    var key = (platformShopId || '') + '\u0000' + name.toLocaleLowerCase('zh-CN');
    if (seen[key]) continue;
    seen[key] = true;
    var confidence = numberOrNull(candidate.ocrConfidence);
    normalized.push({
      name: name.slice(0, 80),
      platformShopId: platformShopId,
      ocrConfidence: confidence === null ? null : Math.max(0, Math.min(1, confidence)),
    });
  }
  normalized.sort(function (left, right) {
    return (
      (right.ocrConfidence == null ? -1 : right.ocrConfidence) -
        (left.ocrConfidence == null ? -1 : left.ocrConfidence) ||
      left.name.localeCompare(right.name)
    );
  });
  return normalized.slice(0, 3);
}

function createFingerprintSource(input) {
  var reviews = mergeReviewTexts([], input.reviews || []).reviews.slice().sort();
  var candidates = normalizeShopCandidates(input.shopCandidates || [])
    .map(function (candidate) {
      return { name: candidate.name, platformShopId: candidate.platformShopId };
    })
    .sort(function (left, right) {
      return (
        left.name.localeCompare(right.name) ||
        (left.platformShopId || '').localeCompare(right.platformShopId || '')
      );
    });
  return JSON.stringify({
    platform: 'taobao-flash',
    shopCandidates: candidates,
    reviews: reviews,
  });
}

function buildCaptureEnvelope(input) {
  var reviews = mergeReviewTexts([], input.reviews || []).reviews.slice(0, 500);
  if (reviews.length === 0) throw new Error('未识别到可导入的评论');
  if (!/^[a-f0-9]{64}$/i.test(String(input.contentFingerprint || ''))) {
    throw new Error('内容指纹格式无效');
  }
  var risk = riskRules.assessReviewBatch(reviews);
  return {
    schemaVersion: 1,
    captureId: String(input.captureId),
    contentFingerprint: String(input.contentFingerprint).toLowerCase(),
    installationId: String(input.installationId),
    platform: 'taobao-flash',
    capturedAt: String(input.capturedAt),
    shopCandidates: normalizeShopCandidates(input.shopCandidates || []),
    screenCount: Math.max(1, Math.min(6, Math.floor(Number(input.screenCount) || 1))),
    reviewCount: reviews.length,
    risk: { score: risk.score, level: risk.level, signals: risk.signals.slice(0, 8) },
    samples: risk.samples,
    dishMentions: extractDishMentions(reviews, input.recommendedLabels || []),
  };
}

function defaultBase64Encoder(text) {
  if (typeof Buffer !== 'undefined') return Buffer.from(text, 'utf8').toString('base64');
  throw new Error('当前环境没有可用的 UTF-8 Base64 编码器');
}

function encodeCaptureCode(envelope, base64Encoder) {
  var encode = base64Encoder || defaultBase64Encoder;
  var base64 = String(encode(JSON.stringify(envelope)));
  return 'wte1.' + base64.replace(/\+/g, '-').replace(/\//g, '_').replace(/=+$/g, '');
}

function buildCaptureImportUrl(envelope, options) {
  var settings = options || {};
  var baseUrl = String(settings.baseUrl || CAPTURE_IMPORT_URL).split('#')[0];
  var href = baseUrl + '#import=' + encodeCaptureCode(envelope, settings.base64Encoder);
  if (href.length > MAX_CAPTURE_IMPORT_URL_LENGTH) {
    throw new Error('采集数据过大，无法通过链接导入');
  }
  return href;
}

module.exports = {
  CAPTURE_IMPORT_URL: CAPTURE_IMPORT_URL,
  MAX_CAPTURE_IMPORT_URL_LENGTH: MAX_CAPTURE_IMPORT_URL_LENGTH,
  buildCaptureEnvelope: buildCaptureEnvelope,
  buildCaptureImportUrl: buildCaptureImportUrl,
  createFingerprintSource: createFingerprintSource,
  encodeCaptureCode: encodeCaptureCode,
  extractDishMentions: extractDishMentions,
  extractReviewTexts: extractReviewTexts,
  mapOcrResults: mapOcrResults,
  mergeReviewTexts: mergeReviewTexts,
  normalizeText: normalizeText,
};

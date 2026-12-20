'use strict';

var core = require('./core');

var TAOBAO_PACKAGE = 'com.taobao.taobao';
var REVIEW_TITLE_PATTERN = /^(?:评价|全部评价)(?:\s*[（(]?\d+[）)]?)?$/;
var REVIEW_FILTER_PATTERN = /^(?:全部|有图|最新|按时间|默认排序)(?:\s*[（(]?\d+[）)]?)?$/;
var RECOMMENDED_PATTERN = /^(?:推荐菜|商家推荐|店铺推荐|必点|招牌菜)\s*[:：]/;
var SHOP_NAME_PATTERN = /(?:店|馆|餐厅|小吃|食堂|料理|饭庄|茶饮|咖啡|烘焙)(?:[（(][^）)]{1,12}[）)])?$/;
var BOTTOM_NAV_PATTERN = /^(?:首页|购物车|订单|我的|去结算|立即购买|提交订单)$/;
var REVIEW_METADATA_PATTERN = /^(?:匿名用户|淘宝用户|用户\S{0,10}|口味\s*\d(?:\.\d)?|包装\s*\d(?:\.\d)?|配送\s*\d(?:\.\d)?|\d{1,2}[:：]\d{2})$/;

function centerY(line) {
  if (!line.bounds) return Number.MAX_SAFE_INTEGER;
  return (line.bounds.top + line.bounds.bottom) / 2;
}

function uniqueStrings(values) {
  var seen = Object.create(null);
  var result = [];
  for (var index = 0; index < values.length; index += 1) {
    var value = core.normalizeText(values[index]);
    if (!value || seen[value]) continue;
    seen[value] = true;
    result.push(value);
  }
  return result;
}

function findFirstLine(lines, pattern, maxY) {
  for (var index = 0; index < lines.length; index += 1) {
    if (centerY(lines[index]) <= maxY && pattern.test(lines[index].text)) return lines[index];
  }
  return null;
}

function buildReviewRegion(lines, width, height, titleLine) {
  var top = titleLine.bounds ? titleLine.bounds.bottom : Math.round(height * 0.12);
  for (var index = 0; index < lines.length; index += 1) {
    var line = lines[index];
    if (REVIEW_FILTER_PATTERN.test(line.text) && line.bounds && centerY(line) < height * 0.4) {
      top = Math.max(top, line.bounds.bottom);
    }
  }
  top += 4;

  var bottom = Math.round(height * 0.94);
  for (var bottomIndex = 0; bottomIndex < lines.length; bottomIndex += 1) {
    var bottomLine = lines[bottomIndex];
    if (
      bottomLine.bounds &&
      centerY(bottomLine) > height * 0.65 &&
      BOTTOM_NAV_PATTERN.test(bottomLine.text)
    ) {
      bottom = Math.min(bottom, bottomLine.bounds.top - 4);
    }
  }
  if (bottom <= top) return null;
  return { left: 0, top: top, right: width, bottom: bottom };
}

function extractRecommendedLabels(lines, region) {
  return uniqueStrings(
    lines
      .filter(function (line) {
        return RECOMMENDED_PATTERN.test(line.text) && (!region || centerY(line) >= region.top);
      })
      .map(function (line) {
        return line.text;
      }),
  );
}

function extractShopCandidates(lines, titleLine, platformShopId) {
  var titleY = titleLine.bounds ? titleLine.bounds.top : Number.MAX_SAFE_INTEGER;
  return lines
    .filter(function (line) {
      return (
        line.text.length >= 2 &&
        line.text.length <= 80 &&
        centerY(line) <= titleY + 8 &&
        SHOP_NAME_PATTERN.test(line.text) &&
        !BOTTOM_NAV_PATTERN.test(line.text)
      );
    })
    .sort(function (left, right) {
      return (
        (right.confidence == null ? -1 : right.confidence) -
          (left.confidence == null ? -1 : left.confidence) ||
        centerY(right) - centerY(left)
      );
    })
    .slice(0, 3)
    .map(function (line) {
      return {
        name: line.text,
        platformShopId: platformShopId || null,
        ocrConfidence: line.confidence,
      };
    });
}

function createScreenSignature(lines) {
  return lines
    .map(function (line) {
      return line.text;
    })
    .join('\u001f');
}

function inspectTaobaoScreen(input) {
  var width = Math.max(1, Number(input.width) || 1);
  var height = Math.max(1, Number(input.height) || 1);
  var lines = core.mapOcrResults(input.ocrResults || [], input.screenIndex || 0);
  if (input.packageName !== TAOBAO_PACKAGE) {
    return {
      isReviewPage: false,
      reason: 'wrong-package',
      lines: lines,
      reviewRegion: null,
      reviews: [],
      recommendedLabels: [],
      shopCandidates: [],
      screenSignature: createScreenSignature(lines),
    };
  }

  var titleLine = findFirstLine(lines, REVIEW_TITLE_PATTERN, height * 0.3);
  var filterLine = findFirstLine(lines, REVIEW_FILTER_PATTERN, height * 0.42);
  if (!titleLine || !filterLine) {
    return {
      isReviewPage: false,
      reason: 'missing-review-markers',
      lines: lines,
      reviewRegion: null,
      reviews: [],
      recommendedLabels: [],
      shopCandidates: [],
      screenSignature: createScreenSignature(lines),
    };
  }

  var region = buildReviewRegion(lines, width, height, titleLine);
  if (!region) {
    return {
      isReviewPage: false,
      reason: 'invalid-review-region',
      lines: lines,
      reviewRegion: null,
      reviews: [],
      recommendedLabels: [],
      shopCandidates: [],
      screenSignature: createScreenSignature(lines),
    };
  }

  var recommendedLabels = extractRecommendedLabels(lines, region);
  var excluded = Object.create(null);
  recommendedLabels.forEach(function (label) {
    excluded[label] = true;
  });
  var reviews = core.extractReviewTexts(lines, { region: region }).filter(function (text) {
    return (
      !excluded[text] &&
      !REVIEW_TITLE_PATTERN.test(text) &&
      !REVIEW_FILTER_PATTERN.test(text) &&
      !BOTTOM_NAV_PATTERN.test(text) &&
      !REVIEW_METADATA_PATTERN.test(text)
    );
  });

  return {
    isReviewPage: true,
    reason: null,
    lines: lines,
    reviewRegion: region,
    reviews: reviews,
    recommendedLabels: recommendedLabels,
    shopCandidates: extractShopCandidates(lines, titleLine, input.platformShopId),
    screenSignature: createScreenSignature(lines),
  };
}

function createCaptureState() {
  return {
    reviews: [],
    recommendedLabels: [],
    shopCandidates: [],
    screenSignatures: [],
    screenCount: 0,
    consecutiveNoNewScreens: 0,
    lastNewCount: 0,
    shouldStop: false,
  };
}

function mergeCandidates(existing, incoming) {
  var merged = existing.concat(incoming);
  var seen = Object.create(null);
  return merged.filter(function (candidate) {
    var key = (candidate.platformShopId || '') + '\u0000' + candidate.name;
    if (seen[key]) return false;
    seen[key] = true;
    return true;
  });
}

function mergeScreenCapture(previousState, inspection) {
  var state = previousState || createCaptureState();
  if (!inspection.isReviewPage) {
    return Object.assign({}, state, { shouldStop: true, invalidReason: inspection.reason });
  }

  var mergedReviews = core.mergeReviewTexts(state.reviews, inspection.reviews);
  var noNewCount = mergedReviews.newCount === 0 ? state.consecutiveNoNewScreens + 1 : 0;
  var screenCount = state.screenCount + 1;
  return {
    reviews: mergedReviews.reviews,
    recommendedLabels: uniqueStrings(state.recommendedLabels.concat(inspection.recommendedLabels)),
    shopCandidates: mergeCandidates(state.shopCandidates, inspection.shopCandidates),
    screenSignatures: uniqueStrings(state.screenSignatures.concat([inspection.screenSignature])),
    screenCount: screenCount,
    consecutiveNoNewScreens: noNewCount,
    lastNewCount: mergedReviews.newCount,
    shouldStop: noNewCount >= 2 || screenCount >= 6,
  };
}

module.exports = {
  TAOBAO_PACKAGE: TAOBAO_PACKAGE,
  createCaptureState: createCaptureState,
  inspectTaobaoScreen: inspectTaobaoScreen,
  mergeScreenCapture: mergeScreenCapture,
};

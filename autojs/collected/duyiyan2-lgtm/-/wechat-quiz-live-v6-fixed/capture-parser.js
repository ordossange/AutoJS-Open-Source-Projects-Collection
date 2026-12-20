"use strict";

function normalize(value) {
  return String(value == null ? "" : value)
    .toLowerCase()
    .replace(/[\s\u3000]/g, "")
    .replace(/[,，。！？；：、“”‘’（）()\[\]【】《》〈〉.!?;:'"`~_\-—–|]/g, "");
}

function optionStart(label) {
  var text = String(label || "");
  var separated = text.match(/^\s*([A-H])(?:[.．、:：\s]+|$)\s*(.*)$/i);
  if (separated) return separated;
  /* OCR 可能丢失选项字母后的标点，例如 "C.二次处理" -> "C二次处理"。 */
  return text.match(/^\s*([A-H])([\u3400-\u9fff\d].*)$/i);
}

function isProgress(label) {
  return /^\s*\d+\s*\/\s*\d+\s*$/.test(String(label || ""));
}

function isNoise(label, marker) {
  var text = String(label || "").replace(/^\s+|\s+$/g, "");
  var compact = normalize(text);
  if (!compact) return true;
  if (marker && compact.indexOf(normalize(marker)) >= 0) return true;
  if (/^(x|×|关闭)$/.test(compact)) return true;
  if (/^\d{1,2}:\d{2}$/.test(text)) return true;
  if (/^\d+\s*(s|秒)[)）]?$/.test(text.toLowerCase())) return true;
  if (/^\d+\s*[+%％]$/.test(text)) return true;
  if (isProgress(text)) return true;
  if (/^(https?:\/\/|www\.)/i.test(text)) return true;
  if (/^[\w.-]+\.(cn|com|net)(\/.*)?$/i.test(text)) return true;
  return false;
}

function joinLabels(items, start, end, marker) {
  var parts = [];
  for (var i = start; i < end; i += 1) {
    var label = String(items[i].label || "").replace(/^\s+|\s+$/g, "");
    if (!isNoise(label, marker)) parts.push(label);
  }
  return parts.join("").replace(/\s+/g, "");
}

function parseScreen(items, marker, requireProgress) {
  if (!items || !items.length) return null;

  var firstOption = -1;
  var progress = -1;
  var anchor = -1;
  var markerNorm = normalize(marker);
  var i;

  for (i = 0; i < items.length; i += 1) {
    var label = String(items[i].label || "");
    var compact = normalize(label);
    if (markerNorm && compact.indexOf(markerNorm) >= 0) anchor = i;
    if (/^[\w.-]+\.(cn|com|net)(\/.*)?$/i.test(label.replace(/\s/g, ""))) anchor = i;
    if (isProgress(label)) progress = i;
    if (firstOption < 0 && optionStart(label)) firstOption = i;
  }

  if (firstOption < 0) return null;
  if (requireProgress && progress < 0) return null;

  var questionStart = anchor >= 0 && anchor < firstOption ? anchor + 1 : 0;
  var questionEnd = progress >= questionStart && progress < firstOption ? progress : firstOption;
  var question = joinLabels(items, questionStart, questionEnd, marker);

  var options = [];
  var current = null;
  for (i = firstOption; i < items.length; i += 1) {
    var raw = String(items[i].label || "").replace(/^\s+|\s+$/g, "");
    var match = optionStart(raw);
    if (match) {
      current = {
        letter: match[1].toUpperCase(),
        text: String(match[2] || "").replace(/^\s+|\s+$/g, "")
      };
      options.push(current);
      continue;
    }
    if (current && !isNoise(raw, marker)) {
      if (/^(下一题|下一步|提交|交卷|完成|查看成绩)$/.test(raw)) break;
      current.text += raw;
    }
  }

  if (question.length < 4 || options.length < 2) return null;
  return {
    question: question,
    options: options,
    progress: progress >= 0 ? String(items[progress].label || "") : "",
    id: normalize(question + "|" + options.map(function (o) {
      return o.letter + o.text;
    }).join("|"))
  };
}

if (typeof module !== "undefined") {
  module.exports = {
    normalize: normalize,
    optionStart: optionStart,
    parseScreen: parseScreen
  };
}

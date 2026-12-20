'use strict'
// Screen size gate (pure). Every task coordinate is an actual pixel at
// 1080x2400 portrait, so a member phone must be forced to that size first
// (`adb shell wm size 1080x2400`); `wm size` also changes the screenshot
// size, so the first capture must match too.
// check({width, height, rotation, shotWidth, shotHeight, scaling}) ->
//   {ok: true[, scaled: true]} | {ok: false, reason, expected, got, hint}
// rotation: Surface rotation 0..3 (1/3 = landscape); shot size optional.
// scaling (config/cycle.json screen_scaling, default off): also admits the
// sizes screen-geometry.js scales ('scaled': 20:9 portrait, 540-2160 px wide);
// the screenshot must then match the reported size (docs/screen-compatibility.md).

const geometry = require('./screen-geometry.js')

const EXPECTED_W = 1080
const EXPECTED_H = 2400
const EXPECTED = EXPECTED_W + 'x' + EXPECTED_H
const FIX = 'Chạy trên máy tính: adb shell wm size ' + EXPECTED + ' (xem docs/screen-compatibility.md)'

function num (value) {
  const n = Number(value)
  return isFinite(n) && n > 0 ? Math.round(n) : 0
}

function refuse (reason, got, hint) {
  return { ok: false, reason: reason, expected: EXPECTED, got: got, hint: hint }
}

// Screenshot (when given) must be wantW x wantH
function shotRefusal (info, wantW, wantH) {
  if (info.shotWidth === undefined && info.shotHeight === undefined) return null
  const sw = num(info.shotWidth)
  const sh = num(info.shotHeight)
  if (sw === wantW && sh === wantH) return null
  return refuse('wrong-shot', sw + 'x' + sh, 'Ảnh chụp màn hình ' + sw + 'x' + sh + ', cần ' + wantW + 'x' + wantH + '. ' + FIX)
}

function check (input) {
  const info = input || {}
  const w = num(info.width)
  const h = num(info.height)
  const rotation = Number(info.rotation) || 0
  const got = w + 'x' + h
  if (!w || !h) return refuse('unknown-size', got, 'Không đọc được kích thước màn hình. ' + FIX)
  if (rotation === 1 || rotation === 3 || w > h) {
    return refuse('landscape', got, 'Màn hình đang nằm ngang: xoay dọc rồi bấm BẮT ĐẦU lại')
  }
  const scaled = info.scaling === true && geometry.statusOf(w, h) === 'scaled'
  if (scaled) return shotRefusal(info, w, h) || { ok: true, scaled: true }
  if (w !== EXPECTED_W || h !== EXPECTED_H) {
    const accepted = info.scaling === true ? ' hoặc màn 20:9' : ''
    return refuse('wrong-size', got, 'Màn hình ' + got + ', cần ' + EXPECTED + accepted + '. ' + FIX)
  }
  return shotRefusal(info, EXPECTED_W, EXPECTED_H) || { ok: true }
}

// One-line Vietnamese message for toast / log
function message (result) {
  return result && !result.ok ? '⛔ Sai kích thước màn hình: ' + result.hint : ''
}

module.exports = { check: check, message: message, EXPECTED_W: EXPECTED_W, EXPECTED_H: EXPECTED_H }

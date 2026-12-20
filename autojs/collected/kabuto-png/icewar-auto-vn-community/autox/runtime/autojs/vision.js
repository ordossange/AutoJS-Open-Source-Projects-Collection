'use strict'
// AutoX.js (OpenCV 4.5.5 Java interop) implementation of the `vision`
// interface the core modules use, one object per captured frame:
//   find(cond)             template match like tools/observe_matcher.py
//   match(entry, thr)      tutorial region_match (scales, pick topmost)
//   meanRgb(ltrb)          channel means (dominant, march blue edge)
//   greenRowFractions(ltrb, margin)  rally 'Gia nhập' colour column
//   hsvFraction(ltrb, lo, hi)        OpenCV HSV band share (H 0..180)
//   findHand(handCfg)      masked multi-scale tutorial hand pointer
//   width, height, release()
// With a screen geometry (src/core/screen-geometry.js) that is not the
// identity, createVision wraps the frame in vision-scaled.js: callers keep
// passing 1080x2400 reference regions and get reference boxes back.
// Regions arrive as [left, top, right, bottom] (manifest format) and become
// OpenCV Rects here. Frames are RGBA (ImageWrapper.getMat); gray = RGBA2GRAY,
// the same weights Python uses. Derived Mats are released every poll; the
// captured image itself is never recycled (AutoX reuses it).
// Needs no AutoX global at load time (vision-scaled.js is pure JS), so it
// also loads under Node.

const scaledVision = require('./vision-scaled.js')

const DEFAULT_THRESHOLD = 0.88
const MIN_BRIGHTNESS_RATIO = 0.7
const HAND_DOWNSCALE = 0.5

let cv = null

// Load OpenCV natives once (blocks off the UI thread) and bind the classes
function initOpenCv () {
  if (cv) return cv
  runtime.getImages().initOpenCvIfNeeded()
  cv = {
    Core: org.opencv.core.Core,
    CvType: org.opencv.core.CvType,
    Mat: org.opencv.core.Mat,
    MatOfDouble: org.opencv.core.MatOfDouble,
    MatOfPoint: org.opencv.core.MatOfPoint,
    Rect: org.opencv.core.Rect,
    Scalar: org.opencv.core.Scalar,
    Size: org.opencv.core.Size,
    Imgproc: org.opencv.imgproc.Imgproc
  }
  return cv
}

function release () {
  for (let i = 0; i < arguments.length; i++) {
    if (arguments[i]) arguments[i].release()
  }
}

// Pixel variance of a single-channel Mat
function variance (mat) {
  const mean = new cv.MatOfDouble()
  const std = new cv.MatOfDouble()
  try {
    cv.Core.meanStdDev(mat, mean, std)
    const s = std.toArray()[0]
    return s * s
  } finally {
    release(mean, std)
  }
}

function toGray (mat) {
  const gray = new cv.Mat()
  const channels = mat.channels()
  if (channels === 4) cv.Imgproc.cvtColor(mat, gray, cv.Imgproc.COLOR_RGBA2GRAY)
  else if (channels === 3) cv.Imgproc.cvtColor(mat, gray, cv.Imgproc.COLOR_RGB2GRAY)
  else mat.copyTo(gray)
  return gray
}

function toRgb (mat) {
  const rgb = new cv.Mat()
  if (mat.channels() === 4) cv.Imgproc.cvtColor(mat, rgb, cv.Imgproc.COLOR_RGBA2RGB)
  else mat.copyTo(rgb)
  return rgb
}

function resized (mat, factor, interpolation) {
  const out = new cv.Mat()
  cv.Imgproc.resize(mat, out, new cv.Size(0, 0), factor, factor,
    interpolation === undefined ? cv.Imgproc.INTER_LINEAR : interpolation)
  return out
}

// Screen-geometry interpolation name ('area' | 'linear') -> OpenCV flag
function interpolationFlag (name) {
  return name === 'area' ? cv.Imgproc.INTER_AREA : cv.Imgproc.INTER_LINEAR
}

function trunc (value) {
  return value < 0 ? Math.ceil(value) : Math.floor(value)
}

// Gray/RGB template Mats, loaded once from `dir` and kept for the whole run
function createTemplateStore (dir) {
  initOpenCv()
  const gray = {}
  const rgb = {}
  const scaled = {}
  const hands = {}

  function read (name, convert) {
    const img = images.read(files.join(dir, name))
    if (!img) throw new Error('template missing: ' + name)
    try {
      return convert(img.getMat())
    } finally {
      img.recycle()
    }
  }
  function grayOf (name) {
    if (!gray[name]) gray[name] = read(name, toGray)
    return gray[name]
  }
  function rgbOf (name) {
    if (!rgb[name]) rgb[name] = read(name, toRgb)
    return rgb[name]
  }
  // Template-only resizes are cached; Python recomputes the same result per call.
  // interpolation: screen-geometry name for screen-scaled templates (separate
  // cache entries); omitted = INTER_LINEAR, the 1080x2400 behaviour
  function grayScaled (name, scale, interpolation) {
    if (scale === 1) return grayOf(name)
    const key = name + '@' + scale + (interpolation ? ':' + interpolation : '')
    if (!scaled[key]) {
      scaled[key] = resized(grayOf(name), scale, interpolation ? interpolationFlag(interpolation) : undefined)
    }
    return scaled[key]
  }
  // Hand variants (colour template, skin/white mask): the full hand and its
  // upper `top_fracs` parts; per scale the resized pair (tools/tutorial_runner.load_hand).
  // screenScale (geometry factor, default 1) multiplies every scale.
  function handVariants (cfg, screenScale) {
    const extra = screenScale === undefined ? 1 : screenScale
    const key = cfg.template + '|' + (cfg.top_fracs || []).join(',') + (extra === 1 ? '' : '@' + extra)
    if (hands[key]) return hands[key]
    const tpl = rgbOf(cfg.template)
    const ch = new java.util.ArrayList()
    cv.Core.split(tpl, ch)
    const r = ch.get(0)
    const b = ch.get(2)
    const bright = new cv.Mat()
    const warm = new cv.Mat()
    const mask = new cv.Mat()
    cv.Core.compare(r, new cv.Scalar(150), bright, cv.Core.CMP_GT)
    cv.Core.compare(r, b, warm, cv.Core.CMP_GE)
    cv.Core.bitwise_and(bright, warm, mask)
    const kernel = cv.Mat.ones(3, 3, cv.CvType.CV_8U)
    cv.Imgproc.erode(mask, mask, kernel)
    release(ch.get(0), ch.get(1), ch.get(2), bright, warm, kernel)
    const parts = [{ tpl: tpl, mask: mask }]
    ;(cfg.top_fracs || []).forEach(frac => {
      const h = trunc(tpl.rows() * frac)
      parts.push({ tpl: tpl.submat(0, h, 0, tpl.cols()).clone(), mask: mask.submat(0, h, 0, mask.cols()).clone() })
    })
    const variants = parts.map(part => {
      const byScale = {}
      cfg.scales.forEach(scale => {
        const k = HAND_DOWNSCALE * scale * extra
        const t = resized(part.tpl, k)
        const tGray = new cv.Mat()
        cv.Imgproc.cvtColor(t, tGray, cv.Imgproc.COLOR_RGB2GRAY)
        byScale[scale] = { tpl: t, gray: tGray, mask: resized(part.mask, k, cv.Imgproc.INTER_NEAREST) }
      })
      return byScale
    })
    hands[key] = variants
    return variants
  }
  function preload (names) {
    names.forEach(grayOf)
  }
  function exists (name) {
    return files.exists(files.join(dir, name))
  }
  return {
    gray: grayOf,
    grayScaled: grayScaled,
    handVariants: handVariants,
    preload: preload,
    exists: exists
  }
}

// One frame. owned: recycle the image on release (images.read frames);
// captured frames are never recycled. geometry (optional): non-identity
// screen geometry -> reference-space wrapper (vision-scaled.js).
function createVision (img, store, owned, geometry) {
  const frame = createFrame(img, store, owned)
  return geometry && !geometry.identity ? scaledVision.wrap(frame, geometry) : frame
}

// Device-pixel frame. find/match/findHand take optional screen-scale
// arguments that only the scaled wrapper passes.
function createFrame (img, store, owned) {
  initOpenCv()
  const rgba = img.getMat()
  const width = rgba.cols()
  const height = rgba.rows()
  let grayFrame = null
  let smallRgb = null

  function gray () {
    if (!grayFrame) grayFrame = toGray(rgba)
    return grayFrame
  }
  // Exact region; out-of-frame regions are config errors (Python raises too)
  function rectOf (ltrb) {
    if (!(ltrb[0] >= 0 && ltrb[0] < ltrb[2] && ltrb[2] <= width && ltrb[1] >= 0 && ltrb[1] < ltrb[3] && ltrb[3] <= height)) {
      throw new Error('region is outside screenshot: ' + JSON.stringify(ltrb))
    }
    return new cv.Rect(ltrb[0], ltrb[1], ltrb[2] - ltrb[0], ltrb[3] - ltrb[1])
  }
  // numpy-style slice: clipped to the frame, null when empty
  function clippedRect (ltrb) {
    const l = Math.max(0, ltrb[0])
    const t = Math.max(0, ltrb[1])
    const r = Math.min(width, ltrb[2])
    const b = Math.min(height, ltrb[3])
    return r > l && b > t ? new cv.Rect(l, t, r - l, b - t) : null
  }

  // tplScale/interpolation: template resize for a scaled screen (wrapper only)
  function find (cond, tplScale, interpolation) {
    const tpl = tplScale === undefined ? store.gray(cond.template) : store.grayScaled(cond.template, tplScale, interpolation)
    const threshold = cond.threshold === undefined ? DEFAULT_THRESHOLD : cond.threshold
    const region = cond.region
    const roi = gray().submat(rectOf(region))
    const res = new cv.Mat()
    let win = null
    try {
      if (tpl.rows() > roi.rows() || tpl.cols() > roi.cols()) throw new Error('template is larger than search region: ' + cond.template)
      // tools/observe_matcher.py: a flat template never matches
      if (variance(tpl) === 0) return null
      cv.Imgproc.matchTemplate(roi, tpl, res, cv.Imgproc.TM_CCOEFF_NORMED)
      const best = cv.Core.minMaxLoc(res)
      const x = Math.round(best.maxLoc.x)
      const y = Math.round(best.maxLoc.y)
      win = roi.submat(new cv.Rect(x, y, tpl.cols(), tpl.rows()))
      // Python scores flat windows -1; a flat best window here means no match
      if (variance(win) < 1e-6) return null
      // Normalized correlation ignores brightness: an icon dimmed under a modal
      // still scores ~0.98, so the window must stay close to the template's
      const target = cv.Core.mean(tpl).val[0]
      const brightness = target > 0 ? cv.Core.mean(win).val[0] / target : 1
      const found = best.maxVal >= threshold && brightness >= MIN_BRIGHTNESS_RATIO && brightness <= 1 / MIN_BRIGHTNESS_RATIO
      return found ? [region[0] + x, region[1] + y, region[0] + x + tpl.cols(), region[1] + y + tpl.rows()] : null
    } finally {
      release(win, res, roi)
    }
  }

  function match (entry, threshold) {
    const limit = entry.threshold === undefined ? threshold : entry.threshold
    const area = clippedRect(entry.region)
    if (area === null) return null
    const crop = gray().submat(area)
    let best = null
    try {
      const scales = entry.scales || [1]
      for (let i = 0; i < scales.length; i++) {
        let tpl = store.grayScaled(entry.template, scales[i], entry.interpolation)
        if (tpl.rows() > crop.rows() || tpl.cols() > crop.cols()) continue
        let res = new cv.Mat()
        try {
          cv.Imgproc.matchTemplate(crop, tpl, res, cv.Imgproc.TM_CCOEFF_NORMED)
          if (entry.pick === 'topmost') {
            let hits = new cv.Mat()
            let points = new cv.MatOfPoint()
            try {
              cv.Core.compare(res, new cv.Scalar(limit), hits, cv.Core.CMP_GE)
              cv.Core.findNonZero(hits, points)
              if (points.rows() > 0) {
                // findNonZero scans row by row: the first hit is the topmost
                let p = points.get(0, 0)
                let cand = { score: res.get(p[1], p[0])[0], x: p[0], y: p[1], w: tpl.cols(), h: tpl.rows() }
                if (best === null || cand.y < best.y) best = cand
              }
            } finally {
              release(hits, points)
            }
            continue
          }
          let mm = cv.Core.minMaxLoc(res)
          if (best === null || mm.maxVal > best.score) {
            best = { score: mm.maxVal, x: mm.maxLoc.x, y: mm.maxLoc.y, w: tpl.cols(), h: tpl.rows() }
          }
        } finally {
          res.release()
        }
      }
    } finally {
      crop.release()
    }
    if (best === null || !(best.score >= limit)) return null
    const left = area.x + Math.round(best.x)
    const top = area.y + Math.round(best.y)
    return [left, top, left + best.w, top + best.h]
  }

  function meanRgb (ltrb) {
    const roi = rgba.submat(rectOf(ltrb))
    try {
      const m = cv.Core.mean(roi).val
      return [m[0], m[1], m[2]]
    } finally {
      roi.release()
    }
  }

  // Per row of the region: share of pixels with G - R >= margin and G - B >= margin
  function greenRowFractions (ltrb, margin) {
    const roi = rgba.submat(rectOf(ltrb))
    const ch = new java.util.ArrayList()
    const r = new cv.Mat()
    const g = new cv.Mat()
    const b = new cv.Mat()
    const diff = new cv.Mat()
    const overR = new cv.Mat()
    const overB = new cv.Mat()
    const sums = new cv.Mat()
    try {
      cv.Core.split(roi, ch)
      ch.get(0).convertTo(r, cv.CvType.CV_16S)
      ch.get(1).convertTo(g, cv.CvType.CV_16S)
      ch.get(2).convertTo(b, cv.CvType.CV_16S)
      cv.Core.subtract(g, r, diff)
      cv.Core.compare(diff, new cv.Scalar(margin), overR, cv.Core.CMP_GE)
      cv.Core.subtract(g, b, diff)
      cv.Core.compare(diff, new cv.Scalar(margin), overB, cv.Core.CMP_GE)
      cv.Core.bitwise_and(overR, overB, overR)
      cv.Core.reduce(overR, sums, 1, cv.Core.REDUCE_SUM, cv.CvType.CV_32S)
      const rows = sums.rows()
      const buf = java.lang.reflect.Array.newInstance(java.lang.Integer.TYPE, rows)
      sums.get(0, 0, buf)
      const cols = roi.cols()
      const out = []
      for (let i = 0; i < rows; i++) out.push(buf[i] / 255 / cols)
      return out
    } finally {
      for (let i = 0; i < ch.size(); i++) ch.get(i).release()
      release(r, g, b, diff, overR, overB, sums, roi)
    }
  }

  function hsvFraction (ltrb, lo, hi) {
    const area = clippedRect(ltrb)
    if (area === null) return 0
    const roi = rgba.submat(area)
    const rgb = toRgb(roi)
    const hsv = new cv.Mat()
    const band = new cv.Mat()
    try {
      cv.Imgproc.cvtColor(rgb, hsv, cv.Imgproc.COLOR_RGB2HSV)
      cv.Core.inRange(hsv, new cv.Scalar(lo[0], lo[1], lo[2]), new cv.Scalar(hi[0], hi[1], hi[2]), band)
      return cv.Core.countNonZero(band) / (area.width * area.height)
    } finally {
      release(band, hsv, rgb, roi)
    }
  }

  function small () {
    if (!smallRgb) {
      const rgb = toRgb(rgba)
      smallRgb = resized(rgb, HAND_DOWNSCALE)
      rgb.release()
    }
    return smallRgb
  }

  // Best masked match over all variants and scales on a half-size frame;
  // a match whose masked pixels are darker than min_brightness_ratio of the
  // template's scores 0 (pointer left behind a dim overlay)
  // screenScale: geometry factor on a scaled screen (wrapper only)
  function findHand (cfg, screenScale) {
    const extra = screenScale === undefined ? 1 : screenScale
    const frame = small()
    const variants = store.handVariants(cfg, extra)
    let best = { score: -1, scale: 1, x: 0, y: 0, part: null }
    variants.forEach(byScale => {
      cfg.scales.forEach(scale => {
        const part = byScale[scale]
        if (part.tpl.rows() > frame.rows() || part.tpl.cols() > frame.cols()) return
        const res = new cv.Mat()
        try {
          cv.Imgproc.matchTemplate(frame, part.tpl, res, cv.Imgproc.TM_CCOEFF_NORMED, part.mask)
          // res[~isfinite] = 0: NaN -> 0, +inf (> 2) -> 0
          cv.Core.patchNaNs(res, 0)
          cv.Imgproc.threshold(res, res, 2, 0, cv.Imgproc.THRESH_TOZERO_INV)
          const mm = cv.Core.minMaxLoc(res)
          if (mm.maxVal > best.score) {
            best = { score: mm.maxVal, scale: scale, x: Math.round(mm.maxLoc.x), y: Math.round(mm.maxLoc.y), part: part }
          }
        } finally {
          res.release()
        }
      })
    })
    let score = best.score
    if (best.part !== null) {
      const t = best.part.gray
      const seenColour = frame.submat(new cv.Rect(best.x, best.y, t.cols(), t.rows()))
      const seen = new cv.Mat()
      try {
        cv.Imgproc.cvtColor(seenColour, seen, cv.Imgproc.COLOR_RGB2GRAY)
        const ratio = cfg.min_brightness_ratio === undefined ? 0 : cfg.min_brightness_ratio
        if (cv.Core.mean(seen, best.part.mask).val[0] < ratio * cv.Core.mean(t, best.part.mask).val[0]) score = 0
      } finally {
        release(seen, seenColour)
      }
    }
    return {
      score: score,
      tip: [
        trunc(best.x / HAND_DOWNSCALE + cfg.tip_offset[0] * best.scale * extra),
        trunc(best.y / HAND_DOWNSCALE + cfg.tip_offset[1] * best.scale * extra)
      ]
    }
  }

  // Fast card-rank detector for Điền Kỵ. It matches binary glyph templates
  // against blue normal-card digits and brown item-card digits, avoiding the
  // native PaddleOCR path.
  function cardRanks (ltrb) {
    const area = clippedRect(ltrb)
    if (area === null) return []
    const roi = rgba.submat(area)
    const rgb = toRgb(roi)
    const hsv = new cv.Mat()
    const blue = new cv.Mat()
    const brown = new cv.Mat()
    const mask = new cv.Mat()
    const candidates = []
    try {
      cv.Imgproc.cvtColor(rgb, hsv, cv.Imgproc.COLOR_RGB2HSV)
      cv.Core.inRange(hsv, new cv.Scalar(98, 90, 35), new cv.Scalar(115, 255, 250), blue)
      cv.Core.inRange(hsv, new cv.Scalar(0, 80, 20), new cv.Scalar(30, 255, 225), brown)
      cv.Core.bitwise_or(blue, brown, mask)
      for (let rank = 1; rank <= 10; rank++) {
        let tpl = store.gray('dien-ky-rank-' + rank + '.png')
        if (tpl.rows() > mask.rows() || tpl.cols() > mask.cols()) continue
        let scores = new cv.Mat()
        try {
          cv.Imgproc.matchTemplate(mask, tpl, scores, cv.Imgproc.TM_CCOEFF_NORMED)
          for (let hit = 0; hit < 12; hit++) {
            let best = cv.Core.minMaxLoc(scores)
            if (best.maxVal < 0.72) break
            let x = Math.round(best.maxLoc.x)
            let y = Math.round(best.maxLoc.y)
            candidates.push({
              rank: rank,
              score: best.maxVal,
              x: x,
              y: y,
              w: tpl.cols(),
              h: tpl.rows()
            })
            let left = Math.max(0, x - Math.floor(tpl.cols() / 2))
            let top = Math.max(0, y - Math.floor(tpl.rows() / 2))
            let right = Math.min(scores.cols(), x + tpl.cols() + Math.floor(tpl.cols() / 2))
            let bottom = Math.min(scores.rows(), y + tpl.rows() + Math.floor(tpl.rows() / 2))
            let blocked = scores.submat(new cv.Rect(left, top, right - left, bottom - top))
            blocked.setTo(new cv.Scalar(-1))
            blocked.release()
          }
        } finally {
          scores.release()
        }
      }
    } finally {
      release(mask, brown, blue, hsv, rgb, roi)
    }

    // Prefer the two-digit template when it overlaps a spurious rank-1 match.
    candidates.sort(function (a, b) {
      if ((a.rank === 10) !== (b.rank === 10)) return a.rank === 10 ? -1 : 1
      return b.score - a.score
    })
    const accepted = []
    candidates.forEach(function (candidate) {
      const overlaps = accepted.some(function (other) {
        const left = Math.max(candidate.x, other.x)
        const top = Math.max(candidate.y, other.y)
        const right = Math.min(candidate.x + candidate.w, other.x + other.w)
        const bottom = Math.min(candidate.y + candidate.h, other.y + other.h)
        if (right <= left || bottom <= top) return false
        const intersection = (right - left) * (bottom - top)
        return intersection / Math.min(candidate.w * candidate.h, other.w * other.h) >= 0.35
      })
      if (!overlaps) accepted.push(candidate)
    })
    accepted.sort(function (a, b) { return a.x - b.x })
    return accepted.slice(0, 10).map(function (candidate) {
      return {
        text: String(candidate.rank),
        bounds: [
          area.x + candidate.x,
          area.y + candidate.y,
          area.x + candidate.x + candidate.w,
          area.y + candidate.y + candidate.h
        ],
        confidence: candidate.score
      }
    })
  }

  // OCR using PaddleOCR - returns array of {text, bounds: [l,t,r,b], confidence}
  // Returns empty array if paddle is unavailable or region is invalid
  function ocr (ltrb) {
    if (typeof paddle === 'undefined' || typeof paddle.ocr !== 'function') {
      return []
    }
    try {
      const rect = clippedRect(ltrb)
      if (!rect) return []
      const crop = images.clip(img, rect.x, rect.y, rect.width, rect.height)
      try {
        const results = paddle.ocr(crop)
        if (!results || !Array.isArray(results)) return []
        return results.map(function (r) {
          // paddle.ocr returns {text, bounds: Rect, confidence}
          // Convert bounds to [l,t,r,b] relative to original region
          const b = r.bounds
          return {
            text: r.text || '',
            bounds: b ? [ltrb[0] + b.left, ltrb[1] + b.top, ltrb[0] + b.right, ltrb[1] + b.bottom] : null,
            confidence: r.confidence || 0
          }
        })
      } finally {
        crop.recycle()
      }
    } catch (e) {
      return []
    }
  }


  return {
    width: width,
    height: height,
    find: find,
    match: match,
    meanRgb: meanRgb,
    greenRowFractions: greenRowFractions,
    hsvFraction: hsvFraction,
    findHand: findHand,
    ocr: ocr,
    cardRanks: cardRanks,
    release: function () {
      release(grayFrame, smallRgb)
      grayFrame = null
      smallRgb = null
      if (owned) img.recycle()
    }
  }
}

module.exports = {
  initOpenCv: initOpenCv,
  createTemplateStore: createTemplateStore,
  createVision: createVision
}

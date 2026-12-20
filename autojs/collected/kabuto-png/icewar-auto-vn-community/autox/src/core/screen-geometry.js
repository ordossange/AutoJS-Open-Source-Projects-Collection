'use strict'
// Reference -> device screen geometry (docs/screen-compatibility.md). Every task
// coordinate, region and template is authored at 1080x2400 portrait (20:9).
// Decisions stay in that reference space; only the AutoX I/O boundary
// (runtime/autojs/device.js taps/swipes/crops, runtime/autojs/vision.js
// regions/templates/boxes) converts through this transform.
//
// Model: uniform scale s = deviceWidth / 1080, then a vertical placement per
// anchor for the leftover height (deviceHeight - 2400 * s):
//   top     y' = y * s                      (HUD, titles)
//   centre  y' = H / 2 + (y - 1200) * s     (dialogs)
//   bottom  y' = H - (2400 - y) * s         (bottom bar, Xuất chinh)
// Without an explicit anchor the reference y picks one: y < 800 top,
// y >= 1600 bottom, centre between. On a 20:9 screen the three coincide.
//
// status: 'reference' (1080x2400, identity), 'scaled' (20:9 within
// ASPECT_TOLERANCE, scale in [MIN_SCALE, MAX_SCALE]), 'uncalibrated' (other
// aspect or scale: no layout verified, never used), 'invalid' (no size or
// landscape). Scaling is off unless the caller enables it (SCALING_ENABLED).
// Python mirror: tools/screen_geometry.py (same numbers, parity-tested).

const REF_W = 1080
const REF_H = 2400
const ASPECT_TOLERANCE = 0.005 // relative difference of H/W from 20:9
const MIN_SCALE = 0.5
const MAX_SCALE = 2
const TOP_ZONE_END = 800
const BOTTOM_ZONE_START = 1600
const ANCHORS = ['top', 'centre', 'bottom']
// Off by default: the 1080x2400 gate (screen-size-policy.js) stays in force
const SCALING_ENABLED = false
const EPS = 1e-9

function anchorAt (y) {
  if (y < TOP_ZONE_END) return 'top'
  if (y >= BOTTOM_ZONE_START) return 'bottom'
  return 'centre'
}

function checkAnchor (anchor) {
  if (anchor !== undefined && anchor !== null && ANCHORS.indexOf(anchor) === -1) {
    throw new Error('unknown screen anchor: ' + anchor)
  }
  return anchor || null
}

function clamp (value, low, high) {
  return Math.min(high, Math.max(low, value))
}

function statusOf (width, height) {
  if (!(width > 0 && height > 0)) return 'invalid'
  if (width > height) return 'invalid'
  if (width === REF_W && height === REF_H) return 'reference'
  const scale = width / REF_W
  const drift = Math.abs(height / width / (REF_H / REF_W) - 1)
  if (drift > ASPECT_TOLERANCE || scale < MIN_SCALE || scale > MAX_SCALE) return 'uncalibrated'
  return 'scaled'
}
// create(width, height, safeArea?) -> geometry for a device viewport of that size
// safeArea: { top, bottom, left, right } in device pixels (optional)
function create (width, height, safeArea) {
  const w = Number(width)
  const h = Number(height)
  const status = statusOf(w, h)
  const identity = status === 'reference'
  const safe = safeArea || { top: 0, bottom: 0, left: 0, right: 0 }
  // Effective height excludes safe areas for scaling calculation
  const effectiveH = h - safe.top - safe.bottom
  const s = w / REF_W
  function deviceY (y, anchor) {
    // Top anchor: offset by safe area top
    if (anchor === 'top') return safe.top + y * s
    // Bottom anchor: offset from bottom safe area
    if (anchor === 'bottom') return h - safe.bottom - (REF_H - y) * s
    // Centre: use effective center
    return safe.top + effectiveH / 2 + (y - REF_H / 2) * s
  }
  function refY (y, anchor) {
    if (anchor === 'top') return (y - safe.top) / s
    if (anchor === 'bottom') return REF_H - (h - safe.bottom - y) / s
    return REF_H / 2 + (y - safe.top - effectiveH / 2) / s
  }
  // Inverse with no anchor given: the anchor whose own zone holds the result
  function refYAuto (y) {
    for (let i = 0; i < ANCHORS.length; i++) {
      let candidate = refY(y, ANCHORS[i])
      if (anchorAt(candidate) === ANCHORS[i]) return candidate
    }
    return refY(y, 'centre')
  }

  // Anchor of a reference point (explicit wins)
  function anchorForPoint (y, anchor) {
    return checkAnchor(anchor) || anchorAt(y)
  }
  // Anchor of a reference region: its vertical centre
  function anchorForRegion (ltrb, anchor) {
    return checkAnchor(anchor) || anchorAt((ltrb[1] + ltrb[3]) / 2)
  }

  // Reference point -> device pixel, kept on the screen
  function toDevicePoint (x, y, anchor) {
    if (identity) return [x, y]
    const a = anchorForPoint(y, anchor)
    return [clamp(Math.round(x * s), 0, w), clamp(Math.round(deviceY(y, a)), 0, h)]
  }

  // Reference region -> device region, rounded outward. An edge inside the
  // reference frame is clamped to the device frame (rounding or anchor
  // overhang); an edge already outside stays outside, so vision's strict
  // region check still rejects it like it does at 1080x2400.
  function toDeviceRegion (ltrb, anchor) {
    if (identity) return [ltrb[0], ltrb[1], ltrb[2], ltrb[3]]
    const a = anchorForRegion(ltrb, anchor)
    function edgeX (v, round) {
      const out = round(v * s)
      return v >= 0 && v <= REF_W ? clamp(out, 0, w) : out
    }
    function edgeY (v, round) {
      const out = round(deviceY(v, a))
      return v >= 0 && v <= REF_H ? clamp(out, 0, h) : out
    }
    const floor = v => Math.floor(v + EPS)
    const ceil = v => Math.ceil(v - EPS)
    return [edgeX(ltrb[0], floor), edgeY(ltrb[1], floor), edgeX(ltrb[2], ceil), edgeY(ltrb[3], ceil)]
  }

  // Device point -> reference (anchor omitted: inferred per zone)
  function toRefPoint (x, y, anchor) {
    if (identity) return [x, y]
    const a = checkAnchor(anchor)
    return [Math.round(x / s), Math.round(a ? refY(y, a) : refYAuto(y))]
  }

  // Device box (matched in a region mapped with `anchor`) -> reference box
  function toRefBox (ltrb, anchor) {
    if (identity) return [ltrb[0], ltrb[1], ltrb[2], ltrb[3]]
    const a = checkAnchor(anchor)
    function y (v) {
      return Math.round(a ? refY(v, a) : refYAuto(v))
    }
    return [Math.round(ltrb[0] / s), y(ltrb[1]), Math.round(ltrb[2] / s), y(ltrb[3])]
  }

  // Device row index of reference row y (for per-row samples)
  function toDeviceRow (y, anchor) {
    if (identity) return y
    return Math.floor(deviceY(y + 0.5, checkAnchor(anchor) || anchorAt(y)) + EPS)
  }

  // Template resize factor on this screen for a reference-space factor
  // (tutorial `scales`), 4 decimals so cache keys stay stable
  function templateScale (factor) {
    const f = factor === undefined ? 1 : factor
    if (identity) return f
    return Math.round(f * s * 10000) / 10000
  }

  return {
    refWidth: REF_W,
    refHeight: REF_H,
    width: w,
    height: h,
    scale: identity ? 1 : s,
    status: status,
    identity: identity && safe.top === 0 && safe.bottom === 0,
    usable: status === 'reference' || status === 'scaled',
    safeArea: safe,
    // 'area' shrinks templates (s < 1), 'linear' grows them
    interpolation: s < 1 ? 'area' : 'linear',
    anchorForPoint: anchorForPoint,
    anchorForRegion: anchorForRegion,
    toDevicePoint: toDevicePoint,
    toDeviceRegion: toDeviceRegion,
    toDeviceRow: toDeviceRow,
    toRefPoint: toRefPoint,
    toRefBox: toRefBox,
    templateScale: templateScale
  }
}

// The geometry a run uses, or throws when the screen is not usable.
// enabled false (default SCALING_ENABLED): null, i.e. no transform at all
// (the 1080x2400 gate applies); 1080x2400 always gives the identity.
// safeArea: optional { top, bottom, left, right } for notch compensation
function forScreen (width, height, enabled, safeArea) {
  const on = enabled === undefined ? SCALING_ENABLED : Boolean(enabled)
  if (!on && !safeArea) return null
  const geo = create(width, height, safeArea)
  if (!geo.usable) {
    throw new Error('screen ' + width + 'x' + height + ' is ' + geo.status + ' (calibrated: 20:9 portrait, ' +
      REF_W * MIN_SCALE + '-' + REF_W * MAX_SCALE + ' px wide)')
  }
  return geo
}

module.exports = {
  REF_W: REF_W,
  REF_H: REF_H,
  ASPECT_TOLERANCE: ASPECT_TOLERANCE,
  MIN_SCALE: MIN_SCALE,
  MAX_SCALE: MAX_SCALE,
  TOP_ZONE_END: TOP_ZONE_END,
  BOTTOM_ZONE_START: BOTTOM_ZONE_START,
  ANCHORS: ANCHORS,
  SCALING_ENABLED: SCALING_ENABLED,
  anchorAt: anchorAt,
  statusOf: statusOf,
  create: create,
  forScreen: forScreen
}

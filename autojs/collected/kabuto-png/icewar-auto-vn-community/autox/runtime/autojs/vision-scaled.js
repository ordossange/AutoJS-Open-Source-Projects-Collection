'use strict'
// Reference-space view of a device frame (screen-geometry.js): the core keeps
// passing 1080x2400 regions; here they become device regions, templates are
// resized by the screen factor (cached in the template store per factor and
// interpolation) and matched boxes, tips and per-row samples come back in
// reference space. vision.js only uses this when the geometry is not the
// identity, so a 1080x2400 screen never goes through it. Pure JS (no OpenCV):
// tested under Node with a fake frame (test/screen-geometry.test.js).
//
// Optional `anchor` ('top' | 'centre' | 'bottom'): cond.anchor / entry.anchor
// on template conditions, a trailing argument on the colour samplers;
// omitted = picked from the region's vertical centre.

// frame: createFrame() of vision.js (device pixels); geo: screen geometry
function wrap (frame, geo) {
  const scale1 = geo.templateScale(1)

  function find (cond) {
    const anchor = geo.anchorForRegion(cond.region, cond.anchor)
    const box = frame.find({
      template: cond.template,
      region: geo.toDeviceRegion(cond.region, anchor),
      threshold: cond.threshold
    }, scale1, geo.interpolation)
    return box === null ? null : geo.toRefBox(box, anchor)
  }

  function match (entry, threshold) {
    const anchor = geo.anchorForRegion(entry.region, entry.anchor)
    const box = frame.match({
      template: entry.template,
      region: geo.toDeviceRegion(entry.region, anchor),
      scales: (entry.scales || [1]).map(f => geo.templateScale(f)),
      pick: entry.pick,
      threshold: entry.threshold,
      interpolation: geo.interpolation
    }, threshold)
    return box === null ? null : geo.toRefBox(box, anchor)
  }

  function meanRgb (ltrb, anchor) {
    return frame.meanRgb(geo.toDeviceRegion(ltrb, anchor))
  }

  // One share per reference row of ltrb: each reads the device row that
  // reference row lands on, so row counts and offsets stay in reference px
  function greenRowFractions (ltrb, margin, anchor) {
    const a = geo.anchorForRegion(ltrb, anchor)
    const device = geo.toDeviceRegion(ltrb, a)
    const rows = frame.greenRowFractions(device, margin)
    const out = []
    for (let y = ltrb[1]; y < ltrb[3]; y++) {
      let i = geo.toDeviceRow(y, a) - device[1]
      out.push(rows[Math.min(rows.length - 1, Math.max(0, i))])
    }
    return out
  }

  // Share of pixels is size-independent: only the region moves
  function hsvFraction (ltrb, lo, hi, anchor) {
    return frame.hsvFraction(geo.toDeviceRegion(ltrb, anchor), lo, hi)
  }

  function findHand (cfg) {
    const hand = frame.findHand(cfg, scale1)
    return { score: hand.score, tip: geo.toRefPoint(hand.tip[0], hand.tip[1]) }
  }

  // OCR with coordinate scaling
  function ocr (ltrb, anchor) {
    if (typeof frame.ocr !== 'function') return []
    const a = geo.anchorForRegion(ltrb, anchor)
    const deviceRegion = geo.toDeviceRegion(ltrb, a)
    const results = frame.ocr(deviceRegion)
    // Convert bounds back with the same anchor used for the OCR crop.
    return results.map(function (r) {
      return {
        text: r.text,
        bounds: r.bounds ? geo.toRefBox(r.bounds, a) : null,
        confidence: r.confidence
      }
    })
  }

  function cardRanks (ltrb, anchor) {
    if (typeof frame.cardRanks !== 'function') return []
    const a = geo.anchorForRegion(ltrb, anchor)
    const deviceRegion = geo.toDeviceRegion(ltrb, a)
    return frame.cardRanks(deviceRegion).map(function (result) {
      return {
        text: result.text,
        bounds: result.bounds ? geo.toRefBox(result.bounds, a) : null,
        confidence: result.confidence
      }
    })
  }

  return {
    width: geo.refWidth,
    height: geo.refHeight,
    deviceWidth: frame.width,
    deviceHeight: frame.height,
    find: find,
    match: match,
    meanRgb: meanRgb,
    greenRowFractions: greenRowFractions,
    hsvFraction: hsvFraction,
    findHand: findHand,
    ocr: ocr,
    cardRanks: cardRanks,
    release: function () {
      frame.release()
    }
  }
}

module.exports = { wrap: wrap }

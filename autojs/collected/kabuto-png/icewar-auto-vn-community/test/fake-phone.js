'use strict'
// Test double for the core `device` + per-frame `vision` interfaces. A screen
// is {templates: {name: [l, t, r, b]}, rgb: {'l,t,r,b': [r, g, b]},
// greenRows: [fractions]}; find() reports a template only when its box lies
// inside the searched region. Taps/backs can switch the screen via handlers.

const VN = 'com.starlight.sg.oversea.vn'

function inside (box, region) {
  return box[0] >= region[0] && box[1] >= region[1] && box[2] <= region[2] && box[3] <= region[3]
}

function fakeVision (screen) {
  const s = screen || {}
  const templates = s.templates || {}
  return {
    width: 1080,
    height: 2400,
    find: cond => {
      const box = templates[cond.template]
      return box && inside(box, cond.region) ? box : null
    },
    meanRgb: region => (s.rgb && s.rgb[region.join(',')]) || [0, 0, 0],
    ocr: () => s.ocr || [],
    greenRowFractions: () => s.greenRows || [],
    released: false,
    release: function () { this.released = true }
  }
}

// options: {screen, foreground: fn(phone) -> pkg, onTap: fn(x, y, phone),
//   onBack: fn(phone), onSleep: fn(ms, phone), onLaunch: fn(phone)}
function createFakePhone (options) {
  const opts = options || {}
  const phone = {
    screen: opts.screen || {},
    clock: 1000000,
    taps: [],
    backs: 0,
    launches: 0,
    events: [],
    stop: false,
    captures: 0,
    snaps: [],
    snap: rect => {
      phone.snaps.push(rect)
      return 'jpeg:' + rect.join(',')
    },
    capture: () => {
      phone.captures++
      return fakeVision(phone.screen)
    },
    foreground: () => (opts.foreground ? opts.foreground(phone) : VN),
    tap: (x, y) => {
      phone.taps.push([x, y])
      if (opts.onTap) opts.onTap(x, y, phone)
    },
    swipes: [],
    swipe: (x1, y1, x2, y2, ms) => {
      phone.swipes.push([x1, y1, x2, y2, ms])
    },
    back: () => {
      phone.backs++
      if (opts.onBack) opts.onBack(phone)
    },
    sleep: ms => {
      phone.clock += ms
      if (opts.onSleep) opts.onSleep(ms, phone)
    },
    now: () => phone.clock,
    launch: () => {
      phone.launches++
      if (opts.onLaunch) opts.onLaunch(phone)
    },
    stopRequested: () => phone.stop,
    keyboardShown: () => false,
    log: event => phone.events.push(event)
  }
  return phone
}

module.exports = { VN: VN, fakeVision: fakeVision, createFakePhone: createFakePhone }

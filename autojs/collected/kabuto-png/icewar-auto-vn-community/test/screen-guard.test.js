'use strict'
const test = require('node:test')
const assert = require('node:assert/strict')
const fs = require('node:fs')
const vm = require('node:vm')
const path = require('node:path')

const source = fs.readFileSync(path.join(__dirname, '../autox/runtime/autojs/screen-guard.js'), 'utf8')

test('unlock safely clears only scheduled timers, including repeated cleanup', () => {
  const pending = new Set()
  let nextId = 1
  const runtime = {
    module: { exports: {} },
    clearTimeout (id) {
      if (id == null) throw new TypeError('AutoX clearTimeout requires a timer id')
      pending.delete(id)
    },
    setTimeout () {
      const id = nextId++
      pending.add(id)
      return id
    },
    device: {
      getBrightnessMode: () => 0,
      getBrightness: () => 100,
      setBrightness: () => {},
      setBrightnessMode: () => {}
    },
    floaty: {
      rawWindow: () => {
        const win = {
          hint: { setAlpha: () => {} },
          root: { setOnTouchListener: handler => { win.touch = handler } },
          setSize: () => {}, setTouchable: () => {}, close: () => {}
        }
        runtime.win = win
        return win
      }
    },
    android: { view: { MotionEvent: { ACTION_DOWN: 0, ACTION_UP: 1, ACTION_CANCEL: 3 } } }
  }
  vm.runInNewContext(source, runtime)
  const guard = runtime.module.exports.createGuard({ write: () => {}, onUnlock: () => {} })
  guard.unlock() // never locked: no timer exists
  guard.lock()
  guard.unlock() // locked, no touch: still no timer
  guard.lock()
  runtime.win.touch(null, { getActionMasked: () => 0 }) // pending hold timer
  runtime.win.touch(null, { getActionMasked: () => 1 }) // cancel hold, schedule hint timer
  assert.equal(pending.size, 1)
  guard.unlock()
  assert.equal(pending.size, 0)
  guard.unlock() // cleanup may run again after an interrupted worker
})

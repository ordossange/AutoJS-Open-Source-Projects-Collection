'use strict'
// AutoX side of the 1080x2400 gate (src/core/screen-size-policy.js). Called
// from main.js start(): gate() before the worker starts (reported size and
// rotation), gateShot() right after requestScreenCapture (capture size), so a
// wrong size stops before any tap. Passes silently at 1080x2400. scaling
// (config/cycle.json screen_scaling) also admits scaled 20:9 sizes.

const policy = require('../../src/core/screen-size-policy.js')

function rotation () {
  try {
    return context.getSystemService(context.WINDOW_SERVICE).getDefaultDisplay().getRotation()
  } catch (err) {
    return 0
  }
}

function report (result, write) {
  if (result.ok) return result
  const msg = policy.message(result)
  toast(msg)
  console.error(msg)
  if (write) write('start refused: screen ' + result.reason + ' ' + result.got + ' (need ' + result.expected + ')')
  return result
}

// Reported size only (no capture permission needed)
function gate (write, scaling) {
  return report(policy.check({ width: device.width, height: device.height, rotation: rotation(), scaling: scaling === true }), write)
}

// After requestScreenCapture: also checks the first screenshot's size
function gateShot (write, scaling) {
  let sw = 0
  let sh = 0
  try {
    const img = captureScreen()
    if (img) {
      sw = img.getWidth()
      sh = img.getHeight()
    }
  } catch (err) {
    console.error('screen-size: capture failed ' + err)
  }
  return report(policy.check({
    width: device.width, height: device.height, rotation: rotation(), shotWidth: sw, shotHeight: sh, scaling: scaling === true
  }), write)
}

// Reference status bar height (Nothing phone with notch)
const REFERENCE_STATUS_BAR = 136

// Get the current device's status bar height in pixels
function getStatusBarHeight () {
  try {
    const res = context.getResources()
    const statusBarId = res.getIdentifier('status_bar_height', 'dimen', 'android')
    return statusBarId > 0 ? res.getDimensionPixelSize(statusBarId) : 0
  } catch (err) {
    return 0
  }
}

// Y offset to apply to coords calibrated for Nothing (136px status bar)
// Returns the px to subtract from reference Y to hit correct position
function getStatusBarOffset () {
  return REFERENCE_STATUS_BAR - getStatusBarHeight()
}

module.exports = { gate: gate, gateShot: gateShot, getStatusBarOffset: getStatusBarOffset, getStatusBarHeight: getStatusBarHeight }

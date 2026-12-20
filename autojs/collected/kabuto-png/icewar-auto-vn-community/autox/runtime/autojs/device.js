'use strict'
// AutoX.js implementation of the core `device` interface. Every tap goes
// through accessibility gestures (no root); the core checks the foreground
// package before each one. Needs requestScreenCapture() granted beforehand.
// Requires nothing at load time, so it also loads under Node.

const visionLib = require('./vision.js')
const screenGeometry = require('../../src/core/screen-geometry.js')
const safeAreaLib = require('../../src/core/safe-area.js')
const VN_PACKAGE = require('../../src/core/js-compat.js').VN_PACKAGE

// Reference device: Nothing Phone (2) 1080x2400 with 80px notch safe area
const REFERENCE_SAFE_TOP = 80

const TYPE_INPUT_METHOD = 2 // AccessibilityWindowInfo.TYPE_INPUT_METHOD
const MAX_SHOTS = 40

function stamp (date) {
  const pad = n => (n < 10 ? '0' : '') + n
  return pad(date.getHours()) + ':' + pad(date.getMinutes()) + ':' + pad(date.getSeconds())
}

// hooks: {store (template store), write(line), stopRequested() -> bool,
//   pass(fn) -> runs one gesture through the touch lock (screen-guard.js),
//   shotsDir (optional) -> where shot() keeps diagnostic screenshots,
//   scaling (optional, default screen-geometry SCALING_ENABLED = false) ->
//   map 1080x2400 reference coordinates to this screen (docs/screen-compatibility.md),
//   safeArea (optional) -> override detected safe area { top, bottom, left, right }}
// Callers always pass reference coordinates; tap/swipe/snap take an optional
// trailing anchor ('top' | 'centre' | 'bottom') used only when scaling.
function createPhone (hooks) {
  const globalBack = back
  const globalHome = home
  const globalClick = click
  const globalSleep = sleep
  const globalSwipe = swipe
  const pass = hooks.pass || (fn => fn())
  const scaling = hooks.scaling === undefined ? screenGeometry.SCALING_ENABLED : Boolean(hooks.scaling)

  // Detect safe area for this device
  let detectedSafeArea = null
  function getSafeArea () {
    if (detectedSafeArea !== null) return detectedSafeArea
    // Allow override from hooks
    if (hooks.safeArea) {
      detectedSafeArea = hooks.safeArea
      return detectedSafeArea
    }
    try {
      // Try to load from config first (cached detection)
      const configPath = files.join(files.cwd(), 'config', 'device-profile.json')
      detectedSafeArea = safeAreaLib.loadFromConfig(configPath)
      if (!detectedSafeArea) {
        // Detect fresh
        detectedSafeArea = safeAreaLib.detect(context, device.width)
        // Save for next time
        safeAreaLib.saveToConfig(detectedSafeArea, configPath)
      }
    } catch (e) {
      // Fallback: use reference safe area scaled to device width
      const scale = device.width / 1080
      detectedSafeArea = { top: Math.round(REFERENCE_SAFE_TOP * scale), bottom: 0, left: 0, right: 0, hasNotch: false }
    }
    return detectedSafeArea
  }

  let geo

  // null = no transform (scaling off and no notch). With scaling on or notch
  // detected, geometry handles coordinate transforms.
  function geometry () {
    if (geo === undefined) {
      const safe = getSafeArea()
      // Use geometry if scaling enabled OR device has a notch
      const needsTransform = scaling || safe.hasNotch
      geo = needsTransform ? screenGeometry.forScreen(device.width, device.height, scaling, safe) : null
    }
    return geo
  }

  return {
    capture: function () {
      const img = captureScreen()
      if (!img) throw new Error('captureScreen returned nothing')
      const g = geometry()
      if (g && (img.getWidth() !== g.width || img.getHeight() !== g.height)) {
        throw new Error('screenshot ' + img.getWidth() + 'x' + img.getHeight() + ' does not match screen ' + g.width + 'x' + g.height)
      }
      return visionLib.createVision(img, hooks.store, false, g)
    },
    // Cropped diagnostic screenshot for bounded recovery evidence.
    snap: function (rect, anchor) {
      const img = captureScreen()
      if (!img) throw new Error('captureScreen returned nothing')
      const g = geometry()
      const r = g ? g.toDeviceRegion(rect, anchor) : rect
      const crop = images.clip(img, r[0], r[1], r[2] - r[0], r[3] - r[1])
      try {
        return images.toBase64(crop, 'jpg', 85)
      } finally {
        crop.recycle()
      }
    },
    // Diagnostic JPEG of the whole screen into hooks.shotsDir, keeping the
    // newest MAX_SHOTS; returns the file name, or null. Never throws: a
    // missing screenshot must not change what the bot does.
    shot: function (name) {
      if (!hooks.shotsDir) return null
      try {
        const img = captureScreen()
        if (!img) return null
        const d = new Date()
        const pad = n => (n < 10 ? '0' : '') + n
        const fileName = '' + d.getFullYear() + pad(d.getMonth() + 1) + pad(d.getDate()) + '-' +
          stamp(d).replace(/:/g, '') + '-' + String(name).replace(/[^a-z0-9-]/gi, '_') + '.jpg'
        const path = files.join(hooks.shotsDir, fileName)
        files.ensureDir(path)
        images.save(img, path, 'jpg', 60)
        const all = files.listDir(hooks.shotsDir).filter(f => /\.jpg$/.test(String(f))).sort()
        for (let i = 0; i < all.length - MAX_SHOTS; i++) files.remove(files.join(hooks.shotsDir, all[i]))
        return fileName
      } catch (err) {
        return null
      }
    },
    // "" until accessibility has seen an event
    foreground: function () {
      return String(currentPackage() || '')
    },
    tap: function (x, y, anchor) {
      const g = geometry()
      let px, py
      if (!g) {
        px = x; py = y
      } else {
        const p = g.toDevicePoint(x, y, anchor)
        px = p[0]; py = p[1]
      }
      // Try accessibility click first
      let success = false
      pass(() => { success = globalClick(px, py) })
      // Fallback to shell tap if accessibility click fails
      if (!success) {
        try {
          const r = shell('input tap ' + Math.round(px) + ' ' + Math.round(py), false)
          if (r.code === 0) {
            hooks.write && hooks.write('[tap] shell fallback at ' + px + ',' + py)
          }
        } catch (e) {
          // shell not available, ignore
        }
      }
    },
    // AutoX swipe(x1, y1, x2, y2, durationMs): accessibility drag gesture.
    // Scaled: both ends use the start point's anchor so the drag keeps its length.
    swipe: function (x1, y1, x2, y2, ms, anchor) {
      const g = geometry()
      if (!g) {
        pass(() => globalSwipe(x1, y1, x2, y2, ms))
        return
      }
      const a = g.anchorForPoint(y1, anchor)
      const p1 = g.toDevicePoint(x1, y1, a)
      const p2 = g.toDevicePoint(x2, y2, a)
      pass(() => globalSwipe(p1[0], p1[1], p2[0], p2[1], ms))
    },
    back: function () {
      globalBack()
    },
    sleep: function (ms) {
      if (ms > 0) globalSleep(ms)
    },
    launch: function () {
      // The control panel can leave currentPackage() stuck on AutoX while the
      // game activity is already visible underneath. A real activity switch
      // makes accessibility observe the game package before the cycle starts.
      globalHome()
      globalSleep(500)
      app.launch(VN_PACKAGE)
    },
    now: function () {
      return Date.now()
    },
    stopRequested: function () {
      return hooks.stopRequested()
    },
    // Soft keyboard up (tutorial name entry). Python reads `dumpsys
    // input_method`, which an app cannot; here the accessibility window list
    // is searched for an input-method window. False when the list is unavailable.
    keyboardShown: function () {
      try {
        const windows = auto.windows
        if (!windows) return false
        const count = windows.length !== undefined ? windows.length : windows.size()
        for (let i = 0; i < count; i++) {
          let w = windows.length !== undefined ? windows[i] : windows.get(i)
          if (w && w.getType() === TYPE_INPUT_METHOD) return true
        }
      } catch (err) {
        return false
      }
      return false
    },
    log: function (event) {
      hooks.write(stamp(new Date()) + ' ' + JSON.stringify(event))
    },
    // Get detected safe area info
    getSafeArea: function () {
      return getSafeArea()
    },
    // Get current geometry (for debugging)
    getGeometry: function () {
      return geometry()
    },
    // Force re-detection of safe area
    resetSafeArea: function () {
      detectedSafeArea = null
      geo = undefined
    }
  }
}

module.exports = { createPhone: createPhone }

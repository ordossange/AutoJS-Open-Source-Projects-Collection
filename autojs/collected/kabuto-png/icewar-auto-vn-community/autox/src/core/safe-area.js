'use strict'
// Safe area detection for devices with notches, punch holes, and rounded corners.
// Android 9+ provides DisplayCutout API; older devices use heuristics.
//
// The safe area insets are the pixels from each edge that may be obscured by
// hardware (notch, status bar, navigation bar, rounded corners).
//
// Usage:
//   const { detect } = require('./safe-area.js')
//   const insets = detect(context)  // { top, bottom, left, right, hasNotch }

const c = require('./js-compat.js')

// Known device profiles (model -> insets at 1080 width)
// These are fallbacks when API detection fails
const DEVICE_PROFILES = {
  // Nothing Phone (1) - punch hole top-left
  'A063': { top: 83, bottom: 0, left: 0, right: 0, hasNotch: true },
  // Nothing Phone (2) - punch hole top-left  
  'A065': { top: 80, bottom: 0, left: 0, right: 0, hasNotch: true },
  // Pixel 6/7 - punch hole top-center
  'Pixel 6': { top: 88, bottom: 0, left: 0, right: 0, hasNotch: true },
  'Pixel 7': { top: 88, bottom: 0, left: 0, right: 0, hasNotch: true },
  // Samsung S21/S22 - punch hole top-center
  'SM-G99': { top: 76, bottom: 0, left: 0, right: 0, hasNotch: true },
  // iPhone-style wide notch (rare on Android)
  'wide_notch': { top: 120, bottom: 0, left: 0, right: 0, hasNotch: true },
  // Default - standard status bar only
  'default': { top: 48, bottom: 0, left: 0, right: 0, hasNotch: false }
}

// Scale insets from 1080 reference to actual width
function scaleInsets(insets, width) {
  var scale = width / 1080
  return {
    top: Math.round(insets.top * scale),
    bottom: Math.round(insets.bottom * scale),
    left: Math.round(insets.left * scale),
    right: Math.round(insets.right * scale),
    hasNotch: insets.hasNotch
  }
}

// Try to detect safe area using Android APIs (requires Android 9+)
function detectFromAPI(context) {
  try {
    // Get the activity's window
    var activity = context.getActivity ? context.getActivity() : context
    if (!activity || !activity.getWindow) return null
    
    var window = activity.getWindow()
    if (!window) return null
    
    var decorView = window.getDecorView()
    if (!decorView) return null
    
    // Try WindowInsets API (Android 10+)
    var rootWindowInsets = decorView.getRootWindowInsets()
    if (rootWindowInsets) {
      // Android 11+ has getInsets()
      if (rootWindowInsets.getInsets) {
        var WindowInsets = android.view.WindowInsets
        var systemBars = rootWindowInsets.getInsets(
          WindowInsets.Type.systemBars() | WindowInsets.Type.displayCutout()
        )
        return {
          top: systemBars.top,
          bottom: systemBars.bottom,
          left: systemBars.left,
          right: systemBars.right,
          hasNotch: rootWindowInsets.getDisplayCutout() !== null
        }
      }
      
      // Android 9-10 fallback
      var cutout = rootWindowInsets.getDisplayCutout()
      var hasNotch = cutout !== null
      var safeTop = hasNotch ? cutout.getSafeInsetTop() : 0
      var safeBottom = hasNotch ? cutout.getSafeInsetBottom() : 0
      var safeLeft = hasNotch ? cutout.getSafeInsetLeft() : 0
      var safeRight = hasNotch ? cutout.getSafeInsetRight() : 0
      
      // Add system bars
      var systemTop = rootWindowInsets.getSystemWindowInsetTop()
      var systemBottom = rootWindowInsets.getSystemWindowInsetBottom()
      
      return {
        top: Math.max(safeTop, systemTop),
        bottom: Math.max(safeBottom, systemBottom),
        left: safeLeft,
        right: safeRight,
        hasNotch: hasNotch
      }
    }
    
    // Pre-Android 9 fallback: use visible display frame
    var rect = new android.graphics.Rect()
    decorView.getWindowVisibleDisplayFrame(rect)
    var display = activity.getWindowManager().getDefaultDisplay()
    var metrics = new android.util.DisplayMetrics()
    display.getRealMetrics(metrics)
    
    return {
      top: rect.top,
      bottom: metrics.heightPixels - rect.bottom,
      left: rect.left,
      right: metrics.widthPixels - rect.right,
      hasNotch: rect.top > 60  // Heuristic: status bar > 60px likely has notch
    }
  } catch (e) {
    return null
  }
}

// Detect from device model
function detectFromModel(width) {
  try {
    var model = android.os.Build.MODEL || ''
    var device = android.os.Build.DEVICE || ''
    
    // Check known profiles
    for (var key in DEVICE_PROFILES) {
      if (key !== 'default' && (model.indexOf(key) !== -1 || device.indexOf(key) !== -1)) {
        return scaleInsets(DEVICE_PROFILES[key], width)
      }
    }
  } catch (e) {
    // Ignore
  }
  return null
}

// Main detection function
// context: Android Context or Activity
// width: screen width in pixels (for scaling)
function detect(context, width) {
  // Try API detection first
  var fromAPI = detectFromAPI(context)
  if (fromAPI) return fromAPI
  
  // Try model-based detection
  var fromModel = detectFromModel(width || 1080)
  if (fromModel) return fromModel
  
  // Return scaled default
  return scaleInsets(DEVICE_PROFILES['default'], width || 1080)
}

// Save detected insets to config for persistence
function saveToConfig(insets, configPath) {
  try {
    var config = {}
    if (files.exists(configPath)) {
      config = JSON.parse(files.read(configPath))
    }
    config.safeArea = insets
    config.safeAreaDetectedAt = Date.now()
    files.write(configPath, JSON.stringify(config, null, 2))
    return true
  } catch (e) {
    return false
  }
}

// Load insets from config
function loadFromConfig(configPath) {
  try {
    if (files.exists(configPath)) {
      var config = JSON.parse(files.read(configPath))
      if (config.safeArea) return config.safeArea
    }
  } catch (e) {
    // Ignore
  }
  return null
}

module.exports = {
  detect: detect,
  detectFromAPI: detectFromAPI,
  detectFromModel: detectFromModel,
  scaleInsets: scaleInsets,
  saveToConfig: saveToConfig,
  loadFromConfig: loadFromConfig,
  DEVICE_PROFILES: DEVICE_PROFILES
}

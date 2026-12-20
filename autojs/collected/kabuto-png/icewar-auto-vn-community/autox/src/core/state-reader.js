'use strict'
// OCR-based game state reader. Reads stamina, resources, and timers from the HUD.
// Uses PaddleOCR via vision.ocr() to extract numbers from screen regions.
//
// City HUD layout (1080x2400):
// - Top bar: [avatar] [food] [gold] [VIP] [stamina/troops] [timer]
// - Stamina shown as "x/200" with wheat icon, timer shows recovery
// - Resources in gold coin popup: lương/gỗ/than/sắt/vàng
// - Profile popup: exact power + stamina x/200

const c = require('./js-compat.js')

// HUD regions for OCR (1080x2400 resolution)
const REGIONS = {
  // Top bar stamina display: "40/40" style or "x/200"
  stamina: [440, 85, 540, 135],
  staminaTimer: [545, 85, 630, 135],
  
  // Top bar resources  
  food: [170, 75, 290, 115],
  gold: [170, 105, 270, 145],
  
  // March counter "x/6" on world map
  marchCount: [200, 345, 260, 385],
  
  // Stamina popup (when "Nhận thêm" shown)
  staminaPopup: [260, 525, 410, 575], // "15/200" in popup
}

// Parse "x/y" format, returns {current, max} or null
function parseRatio (text) {
  const m = text.match(/(\d+)\s*\/\s*(\d+)/)
  if (m) return { current: parseInt(m[1], 10), max: parseInt(m[2], 10) }
  return null
}

// Parse timer "HH:MM:SS" or "MM:SS", returns seconds or null
function parseTimer (text) {
  const m = text.match(/(\d+):(\d+)(?::(\d+))?/)
  if (!m) return null
  if (m[3] !== undefined) {
    return parseInt(m[1], 10) * 3600 + parseInt(m[2], 10) * 60 + parseInt(m[3], 10)
  }
  return parseInt(m[1], 10) * 60 + parseInt(m[2], 10)
}

// Parse number with optional suffix (k, m, K, M)
function parseNumber (text) {
  const clean = text.replace(/[,.\s]/g, '').toLowerCase()
  const m = clean.match(/(\d+(?:\.\d+)?)\s*([km])?/)
  if (!m) return null
  let val = parseFloat(m[1])
  if (m[2] === 'k') val *= 1000
  if (m[2] === 'm') val *= 1000000
  return Math.round(val)
}

// Read all OCR results from a region, return best match
function ocrRegion (vision, region) {
  const results = vision.ocr(region)
  if (!results || results.length === 0) return null
  // Return highest confidence result
  let best = results[0]
  for (let i = 1; i < results.length; i++) {
    if (results[i].confidence > best.confidence) best = results[i]
  }
  return best.text
}

// Read game state from current screen
// Returns: {stamina: {current, max, timer?}, food?, gold?, marches: {current, max}?}
function readState (device) {
  const vision = device.capture()
  const state = {}
  
  try {
    // Try stamina from HUD
    let staminaText = ocrRegion(vision, REGIONS.stamina)
    if (staminaText) {
      var ratio = parseRatio(staminaText)
      if (ratio) {
        state.stamina = ratio
        // Try to read timer too
        const timerText = ocrRegion(vision, REGIONS.staminaTimer)
        if (timerText) {
          const secs = parseTimer(timerText)
          if (secs !== null) state.stamina.timerSecs = secs
        }
      }
    }
    
    // Try stamina from popup (higher priority if visible)
    let popupText = ocrRegion(vision, REGIONS.staminaPopup)
    if (popupText) {
      var ratio = parseRatio(popupText)
      if (ratio && ratio.max >= 100) { // Popup shows x/200
        state.stamina = ratio
      }
    }
    
    // Resources
    let foodText = ocrRegion(vision, REGIONS.food)
    if (foodText) {
      var val = parseNumber(foodText)
      if (val !== null) state.food = val
    }
    
    let goldText = ocrRegion(vision, REGIONS.gold)
    if (goldText) {
      var val = parseNumber(goldText)
      if (val !== null) state.gold = val
    }
    
    // March count
    let marchText = ocrRegion(vision, REGIONS.marchCount)
    if (marchText) {
      var ratio = parseRatio(marchText)
      if (ratio) state.marches = ratio
    }
    
  } finally {
    vision.release()
  }
  
  return state
}

// Check if stamina is sufficient for an action
function hasStamina (device, required) {
  const state = readState(device)
  if (!state.stamina) {
    device.log({ action: 'state-check', why: 'stamina not readable' })
    return true // Assume OK if can't read
  }
  const ok = state.stamina.current >= required
  device.log({ 
    action: 'state-check', 
    stamina: state.stamina.current + '/' + state.stamina.max,
    required: required,
    ok: ok
  })
  return ok
}

module.exports = {
  REGIONS: REGIONS,
  parseRatio: parseRatio,
  parseTimer: parseTimer,
  parseNumber: parseNumber,
  readState: readState,
  hasStamina: hasStamina
}

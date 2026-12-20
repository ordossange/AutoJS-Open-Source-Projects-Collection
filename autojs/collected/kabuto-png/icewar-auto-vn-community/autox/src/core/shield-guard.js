'use strict'
// Auto-shield: monitor for attack notifications and activate shield when needed.
// Designed for BlueStacks operation.
//
// Detection: OCR the chat area for attack keywords like "tấn công thành của bạn"
// Action: Open inventory > Khác tab > find shield item > use it

const c = require('./js-compat.js')
const recovery = require('./popup-recovery.js')

// Coordinates for 1080x2400 screen
const CITY_TAP = [540, 1200] // tap center to ensure city view
const HANH_TRANG_TAP = [300, 2330] // inventory button
const KHAC_TAB_TAP = [630, 1960] // "Khác" tab in inventory
const BACK_ARROW_TAP = [95, 2310]

// Chat area to scan for attack messages
const CHAT_REGION = [30, 1880, 700, 2020]

// Shield item templates
const SHIELD_8H = 'shield-8h.png'
const SHIELD_24H = 'shield-24h.png'
const SHIELD_3D = 'shield-3d.png'

// Attack detection keywords (Vietnamese)
const ATTACK_KEYWORDS = [
  'tấn công thành',
  'đang bị tấn công',
  'bị tấn công',
  'đội quân địch'
]

// Shield status region (on main castle)
const SHIELD_TIMER_REGION = [300, 700, 780, 820]

const POLL_MS = 5000 // check every 5 seconds
const SHIELD_COOLDOWN_MS = 30 * 60 * 1000 // don't retry for 30 min after use

// Templates to preload
const templates = [SHIELD_8H, SHIELD_24H, SHIELD_3D]

function createShieldGuard (phone, options) {
  options = options || {}
  const write = options.write || function () {}
  
  var lastShieldUse = 0
  var running = false
  
  function log (msg) {
    write('[shield-guard] ' + msg)
  }
  
  // Check if under attack by scanning chat for keywords
  function isUnderAttack () {
    var img = phone.screenshot()
    if (!img) return false
    
    try {
      // OCR the chat region
      var text = phone.ocrRegion(CHAT_REGION)
      if (!text) return false
      
      text = text.toLowerCase()
      for (var i = 0; i < ATTACK_KEYWORDS.length; i++) {
        if (text.indexOf(ATTACK_KEYWORDS[i]) >= 0) {
          log('Attack detected: ' + ATTACK_KEYWORDS[i])
          return true
        }
      }
    } catch (e) {
      // OCR not available, skip
    }
    return false
  }
  
  // Check if shield is currently active (timer visible on castle)
  function hasActiveShield () {
    var img = phone.screenshot()
    if (!img) return false
    
    try {
      // Look for timer text pattern like "XNgàyXGiờXphút"
      var text = phone.ocrRegion(SHIELD_TIMER_REGION)
      if (text && (text.indexOf('Ngày') >= 0 || text.indexOf('Giờ') >= 0 || text.indexOf('phút') >= 0)) {
        log('Shield active: ' + text.trim())
        return true
      }
    } catch (e) {
      // OCR not available
    }
    return false
  }
  
  // Navigate to inventory > Khác tab
  function openShieldInventory () {
    log('Opening inventory...')
    phone.tap(HANH_TRANG_TAP)
    phone.sleep(2000)
    
    // Tap Khác tab
    phone.tap(KHAC_TAB_TAP)
    phone.sleep(1500)
    return true
  }
  
  // Find and use a shield item (prefer longer duration)
  function useShieldItem () {
    // Try to find shield items in order: 3d > 24h > 8h
    var shields = [
      { template: SHIELD_3D, name: '3-day shield' },
      { template: SHIELD_24H, name: '24-hour shield' },
      { template: SHIELD_8H, name: '8-hour shield' }
    ]
    
    for (var i = 0; i < shields.length; i++) {
      var match = phone.find(shields[i].template)
      if (match) {
        log('Found ' + shields[i].name + ', using...')
        phone.tap([match.x, match.y])
        phone.sleep(1000)
        
        // Confirm usage if dialog appears
        var confirm = phone.find('confirm-use.png')
        if (confirm) {
          phone.tap([confirm.x, confirm.y])
          phone.sleep(1000)
        }
        
        return true
      }
    }
    
    log('No shield items found in inventory')
    return false
  }
  
  // Main guard routine
  function guard () {
    // Cooldown check
    if (Date.now() - lastShieldUse < SHIELD_COOLDOWN_MS) {
      return false
    }
    
    // Already has shield?
    if (hasActiveShield()) {
      return false
    }
    
    // Under attack?
    if (!isUnderAttack()) {
      return false
    }
    
    log('Under attack! Activating shield...')
    
    // Navigate to shield inventory
    if (!openShieldInventory()) {
      log('Failed to open inventory')
      recovery.tryRecovery(phone)
      return false
    }
    
    // Use shield
    if (useShieldItem()) {
      lastShieldUse = Date.now()
      log('Shield activated successfully')
      
      // Return to city
      phone.tap(BACK_ARROW_TAP)
      phone.sleep(1000)
      return true
    }
    
    // Failed - return to city
    phone.tap(BACK_ARROW_TAP)
    phone.sleep(1000)
    return false
  }
  
  // Run guard loop until slotEnd
  function run (slotEnd) {
    running = true
    log('Shield guard started')
    
    while (running && Date.now() < slotEnd) {
      try {
        guard()
      } catch (e) {
        log('Error: ' + String(e))
      }
      phone.sleep(POLL_MS)
    }
    
    log('Shield guard stopped')
  }
  
  function stop () {
    running = false
  }
  
  return {
    run: run,
    stop: stop,
    guard: guard, // single check
    isUnderAttack: isUnderAttack,
    hasActiveShield: hasActiveShield
  }
}

module.exports = {
  createShieldGuard: createShieldGuard,
  templates: templates,
  ATTACK_KEYWORDS: ATTACK_KEYWORDS
}

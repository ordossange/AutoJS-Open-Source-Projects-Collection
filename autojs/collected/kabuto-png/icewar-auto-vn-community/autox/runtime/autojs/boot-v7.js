'use strict'
// AutoX v7-compatible entry point. NO ui mode - console only.
// Run directly to test v7 compatibility before using main.js.

// Show console for output (v7 has visible console)
console.show()
log('=== AutoX v7 Boot ===')
log('Time: ' + new Date().toLocaleString())

// ---- 1. Check AutoX globals ----
var globals = ['files', 'storages', 'engines', 'threads', 'toast', 'app']
var missing = []
globals.forEach(function (name) {
  if (typeof this[name] === 'undefined') missing.push(name)
})
if (missing.length) {
  console.error('Missing globals: ' + missing.join(', '))
} else {
  log('All required globals present')
}

// ---- 2. Find project root ----
// When launched via RunIntentActivity, cwd may be /sdcard not script dir.
// Derive root from script's actual path or search known locations.
var root = null
var scriptPath = null
try {
  // engines.myEngine().source.getFile() gives absolute script path
  var engine = engines.myEngine()
  if (engine && engine.source && engine.source.getFile) {
    scriptPath = String(engine.source.getFile())
    log('Script path: ' + scriptPath)
  }
} catch (err) {
  log('Could not get script path: ' + err)
}

try {
  // Try script's parent dirs first, fall back to known location
  var searchDirs = []
  if (scriptPath) {
    var parent = new java.io.File(scriptPath).getParent()
    for (var i = 0; i < 4 && parent; i++) {
      searchDirs.push(String(parent))
      parent = new java.io.File(parent).getParent()
    }
  }
  // Also try cwd
  searchDirs.push(files.cwd())
  // Fallback: known deployment path
  searchDirs.push(files.join(files.getSdcardPath(), '脚本', 'icewar'))
  
  for (var j = 0; j < searchDirs.length; j++) {
    var dir = searchDirs[j]
    if (dir && files.exists(files.join(dir, 'config/cycle.json'))) {
      root = dir
      break
    }
  }
  if (root) {
    log('Project root: ' + root)
  } else {
    console.warn('Project root not found in: ' + searchDirs.join(', '))
  }
} catch (err) {
  console.error('Root search failed: ' + err)
}

// ---- 3. Test require (absolute path from root) ----
var jsCompat = null
if (root) {
  try {
    var compatPath = files.join(root, 'src/core/js-compat.js')
    log('Loading: ' + compatPath)
    jsCompat = require(compatPath)
    log('js-compat loaded')
    log('  VN_PACKAGE: ' + jsCompat.VN_PACKAGE)
    log('  SCREEN_W: ' + jsCompat.SCREEN_W)
    log('  SCREEN_H: ' + jsCompat.SCREEN_H)
  } catch (err) {
    console.error('Require js-compat failed: ' + err)
  }
} else {
  log('Skipping require test - no root found')
}

// ---- 4. Test storage ----
try {
  var testStorage = storages.create('icewar-v7-test')
  testStorage.put('boot', Date.now())
  var retrieved = testStorage.get('boot')
  log('Storage works: ' + (typeof retrieved === 'number' ? 'OK' : 'FAIL'))
  testStorage.remove('boot')
} catch (err) {
  console.error('Storage test failed: ' + err)
}

// ---- 5. Test file operations ----
try {
  var sdcard = files.getSdcardPath()
  log('SD card: ' + sdcard)
  var testFile = files.join(sdcard, '脚本', 'icewar-v7-test.txt')
  files.write(testFile, 'v7 test ' + Date.now())
  var content = files.read(testFile)
  log('File write/read: ' + (content.indexOf('v7 test') === 0 ? 'OK' : 'FAIL'))
  files.remove(testFile)
} catch (err) {
  console.error('File test failed: ' + err)
}

// ---- 6. Test threads ----
try {
  var threadOk = false
  var t = threads.start(function () {
    threadOk = true
  })
  t.join(500)
  log('Threads: ' + (threadOk ? 'OK' : 'FAIL'))
} catch (err) {
  console.error('Thread test failed: ' + err)
}

// ---- 7. Summary ----
log('=== v7 Boot Complete ===')
toast('v7 boot done')

// Keep console visible
log('Console will stay open. Tap X to close.')

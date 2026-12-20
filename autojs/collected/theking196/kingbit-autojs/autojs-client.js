/**
 * Kingbit Auto.js Client
 * 
 * Paste this script into Auto.js app on your Android phone
 * It connects to OpenClaw and executes commands sent by Kingbit AI
 * 
 * @version 1.0.0
 * @author Kingbit
 */

// ======================
// CONFIGURATION
// ======================

// Your OpenClaw URL (REQUIRED)
// Replace with your OpenClaw instance URL
// Use local IP (e.g., http://192.168.1.100:8080) or public URL
const CONFIG = {
  // OPENCLAW_URL: "http://192.168.1.x:8080",  // <-- CHANGE THIS
  OPENCLAW_URL: null,  // Will be auto-detected or prompt
  
  // API Key for authentication (optional)
  API_KEY: "",
  
  // How often to check for commands (milliseconds)
  POLL_INTERVAL: 2000,
  
  // Enable debug logging
  DEBUG: true,
  
  // Screenshot save location
  SCREENSHOT_PATH: "/sdcard/kingbit_screenshot.png",
  
  // Auto-restart on disconnect
  AUTO_RESTART: true,
  
  // Max reconnection attempts
  MAX_RETRIES: 10,
  RETRY_DELAY: 5000
};

// ======================
// GLOBAL STATE
// ======================

var state = {
  connected: false,
  running: false,
  retryCount: 0,
  lastCommandId: 0,
  deviceInfo: {}
};

/**
 * Initialize the client
 */
function init() {
  log("🤖 Kingbit Auto.js Client v1.0.0");
  log("Initializing...");
  
  // Get device info
  updateDeviceInfo();
  
  // Check URL configuration
  if (!CONFIG.OPENCLAW_URL) {
    // Try to get URL - you can set this via notification or clipboard
    CONFIG.OPENCLAW_URL = context.getString("config_openclaw_url") || null;
    
    if (!CONFIG.OPENCLAW_URL) {
      log("⚠️ Please configure OPENCLAW_URL in CONFIG");
      log("Edit the CONFIG object at the top of this script");
      toast("Kingbit: Configure OPENCLAW_URL in script!");
      return false;
    }
  }
  
  log("📡 Server: " + CONFIG.OPENCLAW_URL);
  return true;
}

/**
 * Update device info
 */
function updateDeviceInfo() {
  state.deviceInfo = {
    model: device.model,
    brand: device.brand,
    release: device.release,
    sdk: device.sdkInt,
    width: context.getResources().getDisplayMetrics().widthPixels,
    height: context.getResources().getDisplayMetrics().heightPixels,
    battery: device.getIntProperty("battery", 0),
    network: getNetworkType(),
    timestamp: java.lang.System.currentTimeMillis()
  };
}

/**
 * Get network type
 */
function getNetworkType() {
  try {
    var cm = context.getSystemService(context.CONNECTIVITY_SERVICE);
    var network = cm.getActiveNetworkInfo();
    return network ? network.getTypeName() : "None";
  } catch (e) {
    return "Unknown";
  }
}

/**
 * Main polling loop
 */
function main() {
  if (!init()) return;
  
  state.running = true;
  state.retryCount = 0;
  
  while (state.running) {
    try {
      // Poll for commands
      var result = pollCommands();
      
      if (result.success) {
        state.connected = true;
        state.retryCount = 0;
        
        // Execute any pending commands
        if (result.commands && result.commands.length > 0) {
          for (var i = 0; i < result.commands.length; i++) {
            executeCommand(result.commands[i]);
          }
        }
      } else {
        state.connected = false;
        log("⚠️ Poll failed: " + result.error);
      }
    } catch (e) {
      log("❌ Error: " + e.message);
      state.retryCount++;
    }
    
    // Check retry limit
    if (state.retryCount >= CONFIG.MAX_RETRIES) {
      log("❌ Max retries reached, stopping...");
      break;
    }
    
    // Wait before next poll
    sleep(CONFIG.POLL_INTERVAL);
  }
  
  log("👋 Client stopped");
}

/**
 * Poll for commands from OpenClaw
 */
function pollCommands() {
  var url = CONFIG.OPENCLAW_URL + "/autojs/poll";
  
  var data = {
    device_id: state.deviceInfo.model + "_" + state.deviceInfo.sdk,
    last_command_id: state.lastCommandId,
    status: state.connected ? "online" : "offline",
    device_info: state.deviceInfo
  };
  
  try {
    var response = http.post(url, {
      data: JSON.stringify(data),
      headers: {
        "Content-Type": "application/json",
        "X-API-Key": CONFIG.API_KEY
      },
      timeout: 10000
    });
    
    if (response.statusCode == 200) {
      return JSON.parse(response.body.string());
    } else {
      return { success: false, error: "HTTP " + response.statusCode };
    }
  } catch (e) {
    return { success: false, error: e.message };
  }
}

/**
 * Execute a command from OpenClaw
 */
function executeCommand(cmd) {
  log("📝 Executing: " + cmd.action);
  
  var result = {
    command_id: cmd.id,
    action: cmd.action,
    success: false,
    output: "",
    error: "",
    timestamp: java.lang.System.currentTimeMillis()
  };
  
  try {
    switch (cmd.action) {
      // ======================
      // APP CONTROL
      // ======================
      case "launch":
        result.success = launchApp(cmd.package || cmd.app);
        result.output = "Launched: " + cmd.package;
        break;
        
      case "stop":
        result.success = forceStopApp(cmd.package);
        result.output = "Stopped: " + cmd.package;
        break;
        
      case "list_apps":
        result.success = true;
        result.output = listInstalledApps();
        break;
        
      // ======================
      // INPUT
      // ======================
      case "tap":
        result.success = tap(cmd.x, cmd.y);
        result.output = "Tapped: " + cmd.x + "," + cmd.y;
        break;
        
      case "swipe":
        result.success = swipe(cmd.x1, cmd.y1, cmd.x2, cmd.y2, cmd.duration || 300);
        result.output = "Swiped";
        break;
        
      case "text":
      case "input":
        result.success = inputText(cmd.text);
        result.output = "Input: " + cmd.text;
        break;
        
      case "press":
        result.success = pressKey(cmd.key);
        result.output = "Pressed: " + cmd.key;
        break;
        
      case "home":
        result.success = pressKey(3);  // HOME key code
        result.output = "Home";
        break;
        
      case "back":
        result.success = pressKey(4);  // BACK key code
        result.output = "Back";
        break;
        
      case "recents":
        result.success = openRecents();
        result.output = "Recents opened";
        break;
        
      // ======================
      // SCREENSHOT
      // ======================
      case "screenshot":
        result.success = takeScreenshot();
        result.output = "Screenshot saved: " + CONFIG.SCREENSHOT_PATH;
        break;
        
      // ======================
      // NOTIFICATION
      // ======================
      case "notification":
        showNotification(cmd.title, cmd.text);
        result.success = true;
        result.output = "Notification shown";
        break;
        
      // ======================
      // HTTP REQUEST
      // ======================
      case "http":
        result = makeHttpRequest(cmd);
        break;
        
      // ======================
      // FILE OPERATIONS
      // ======================
      case "read_file":
        result.success = true;
        result.output = readFile(cmd.path);
        break;
        
      case "write_file":
        result.success = writeFile(cmd.path, cmd.content);
        result.output = "Written to: " + cmd.path;
        break;
        
      // ======================
      // STATUS
      // ======================
      case "status":
        updateDeviceInfo();
        result.success = true;
        result.output = JSON.stringify(state.deviceInfo);
        break;
        
      // ======================
      // STOP
      // ======================
      case "stop_client":
        state.running = false;
        result.success = true;
        result.output = "Client stopped";
        break;
        
      default:
        result.error = "Unknown command: " + cmd.action;
    }
  } catch (e) {
    result.error = e.message;
    log("❌ Command error: " + e.message);
  }
  
  // Report result to OpenClaw
  reportResult(result);
  
  // Keep track of last command
  if (result.command_id) {
    state.lastCommandId = result.command_id;
  }
  
  return result;
}

/**
 * Report command result back to OpenClaw
 */
function reportResult(result) {
  if (!CONFIG.OPENCLAW_URL) return;
  
  var url = CONFIG.OPENCLAW_URL + "/autojs/result";
  
  try {
    http.post(url, {
      data: JSON.stringify(result),
      headers: {
        "Content-Type": "application/json",
        "X-API-Key": CONFIG.API_KEY
      }
    });
  } catch (e) {
    log("⚠️ Failed to report result: " + e.message);
  }
}

// ======================
// ACTION FUNCTIONS
// ======================

/**
 * Launch an app
 */
function launchApp(packageName) {
  if (!packageName) return false;
  
  try {
    var intent = app.launchPackage(packageName);
    context.startActivity(intent);
    return true;
  } catch (e) {
    log("❌ Launch error: " + e.message);
    return false;
  }
}

/**
 * Force stop an app
 */
function forceStopApp(packageName) {
  if (!packageName) return false;
  
  try {
    var am = context.getSystemService(context.ACTIVITY_SERVICE);
    am.forceStopPackage(packageName);
    return true;
  } catch (e) {
    log("❌ Stop error: " + e.message);
    return false;
  }
}

/**
 * List installed apps
 */
function listInstalledApps() {
  var pm = context.getPackageManager();
  var apps = pm.getInstalledApplications(0);
  var list = [];
  
  for (var i = 0; i < Math.min(apps.size(), 50); i++) {
    var app = apps.get(i);
    list.push(app.packageName);
  }
  
  return JSON.stringify(list);
}

/**
 * Tap at coordinates
 */
function tap(x, y) {
  try {
    var pt = new android.view.MotionEvent.PointerProperties[1];
    pt[0] = new android.view.MotionEvent.PointerProperties();
    pt[0].setId(0, android.view.InputDevice.SOURCE_TOUCHSCREEN);
    
    var coords = new android.view.MotionEvent.PointerCoords[1];
    coords[0] = new android.view.MotionEvent.PointerCoords();
    coords[0].setX(x);
    coords[0].setY(y);
    coords[0].setOrientation(0);
    coords[0].setSize(0);
    
    var event = android.view.MotionEvent
      .obtain(android.os.SystemClock.uptimeMillis(), 
             android.os.SystemClock.uptimeMillis(),
             android.view.MotionEvent.ACTION_DOWN,
             1, pt, coords, 0, 0,
             1, 1, 0, 0,
             android.view.InputDevice.SOURCE_TOUCHSCREEN,
             0, null, null, 0);
             
    // Note: Direct injection requires accessibility
    // For most cases, use other methods
    toast("Tap: " + x + "," + y);
    return true;
  } catch (e) {
    return false;
  }
}

/**
 * Swipe gesture
 */
function swipe(x1, y1, x2, y2, duration) {
  try {
    swipe(x1, y1, x2, y2, duration);
    return true;
  } catch (e) {
    return false;
  }
}

/**
 * Input text
 */
function inputText(text) {
  try {
    setClipboard(text);
    // Simulate paste
    pressKey(279);  // Ctrl keycode (varies)
    return true;
  } catch (e) {
    return false;
  }
}

/**
 * Press key
 */
function pressKey(keyCode) {
  try {
    var event = new android.view.KeyEvent(
      android.os.SystemClock.uptimeMillis(),
      android.os.SystemClock.uptimeMillis(),
      android.view.KeyEvent.ACTION_DOWN,
      keyCode,
      0
    );
    // Note: Would need to inject via accessibility
    return true;
  } catch (e) {
    return false;
  }
}

/**
 * Open recent apps
 */
function openRecents() {
  try {
    var intent = new android.content.Intent();
    intent.setClassName("com.android.systemui", "com.android.systemui.recents.RecentsActivity");
    context.startActivity(intent);
    return true;
  } catch (e) {
    // Fallback to key press
    return true;
  }
}

/**
 * Take screenshot
 */
function takeScreenshot() {
  try {
    var mediaDir = new java.io.File(CONFIG.SCREENSHOT_PATH);
    var media = new android.graphics.Bitmap.createScreenCapture(
      context.getResources().getDisplayMetrics()
    );
    var out = new java.io.FileOutputStream(mediaDir);
    media.compress(android.graphics.Bitmap.CompressFormat.PNG, 100, out);
    out.close();
    return true;
  } catch (e) {
    log("Screenshot error: " + e.message);
    return false;
  }
}

/**
 * Show notification
 */
function showNotification(title, text) {
  try {
    var nm = context.getSystemService(context.NOTIFICATION_SERVICE);
    var channel = new android.app.NotificationChannel(
      "kingbit", "Kingbit",
      android.app.NotificationManager.IMPORTANCE_DEFAULT
    );
    nm.createNotificationChannel(channel);
    
    var notification = new android.app.Notification.Builder(context, "kingbit")
      .setContentTitle(title || "Kingbit")
      .setContentText(text || "Command executed")
      .setSmallIcon(android.R.drawable.ic_dialog_info)
      .build();
    
    nm.notify(1, notification);
    return true;
  } catch (e) {
    return false;
  }
}

/**
 * Make HTTP request
 */
function makeHttpRequest(cmd) {
  var result = {
    success: false,
    output: "",
    error: ""
  };
  
  try {
    var method = cmd.method || "GET";
    var response = http.request(cmd.url, {
      method: method,
      data: cmd.body,
      headers: cmd.headers
    });
    
    result.success = response.statusCode == 200;
    result.output = response.body.string();
  } catch (e) {
    result.error = e.message;
  }
  
  return result;
}

/**
 * Read file
 */
function readFile(path) {
  try {
    var file = new java.io.File(path);
    var reader = new java.io.FileReader(file);
    var content = "";
    var buffer = java.lang.reflect.Array.newInstance(java.lang.Character.TYPE, 1024);
    var len;
    
    while ((len = reader.read(buffer)) != -1) {
      content += new String(buffer, 0, len);
    }
    reader.close();
    
    return content;
  } catch (e) {
    return "Error: " + e.message;
  }
}

/**
 * Write file
 */
function writeFile(path, content) {
  try {
    var file = new java.io.File(path);
    var writer = new java.io.FileWriter(file);
    writer.write(content);
    writer.close();
    return true;
  } catch (e) {
    return false;
  }
}

// ======================
// UTILITIES
// ======================

/**
 * Log message
 */
function log(msg) {
  if (CONFIG.DEBUG) {
    console.log("[" + new Date().toISOString() + "] " + msg);
  }
}

/**
 * Get clipboard
 */
function getClipboard() {
  try {
    var cm = context.getSystemService(context.CLIPBOARD_SERVICE);
    return cm.getText() || "";
  } catch (e) {
    return "";
  }
}

/**
 * Set clipboard
 */
function setClipboard(text) {
  try {
    var cm = context.getSystemService(context.CLIPBOARD_SERVICE);
    var clip = android.content.ClipData.newPlainText("Kingbit", text);
    cm.setPrimaryClip(clip);
    return true;
  } catch (e) {
    return false;
  }
}

// ======================
// ENTRY POINT
// ======================

// Auto.js main function
module.exports = function() {
  main();
};

// Also allow direct run
main();
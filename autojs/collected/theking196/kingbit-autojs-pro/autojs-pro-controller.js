/**
 * Kingbit Auto.js PRO Controller - OpenClaw Skill
 * 
 * Enhanced with AI vision, OCR, and automation rules
 */

var KingbitAutoJSPro = {
  name: 'kingbit-autojs-pro',
  version: '2.0.0',
  
  // Connected devices
  devices: {},
  
  // Command queue
  commandQueue: [],
  
  // Pending commands cache
  pendingCommands: {},
  
  // Configuration
  config: {
    port: 8080,
    apiKey: '',
    visionEnabled: true,
    ocrEnabled: true,
    maxQueue: 50
  },
  
  /**
   * Initialize
   */
  initialize: function() {
    console.log('🤖 Kingbit Auto.js PRO Controller v2.0.0');
    console.log('Features: Vision, OCR, Automation Rules, External API');
    
    return {
      success: true,
      message: 'Use /autojspro start to begin'
    };
  },
  
  /**
   * Start server
   */
  start: function(port) {
    port = port || this.config.port;
    
    return {
      success: true,
      port: port,
      message: 'Server ready on port ' + port,
      endpoints: [
        'POST /api/autojs/poll - Device polls',
        'POST /api/autojs/result - Device reports results',
        'POST /api/queue - External command queue',
        'GET /api/screenshot - Current screenshot',
        'GET /api/devices - Connected devices',
        'POST /api/vision/analyze - AI analyze screen'
      ]
    };
  },
  
  /**
   * Handle poll from device
   */
  onPoll: function(data) {
    var deviceId = data.device_id || 'unknown';
    
    // Update device info
    this.devices[deviceId] = {
      lastSeen: Date.now(),
      status: data.status,
      app: data.current_app,
      screenshot: data.screenshot,
      screenState: data.screen_state || {},
      features: {
        vision: data.vision_enabled,
        ocr: data.ocr_enabled
      }
    };
    
    // Get commands for this device
    var commands = this.getPendingCommands(deviceId);
    
    return {
      success: true,
      commands: commands,
      server: {
        version: this.version,
        timestamp: Date.now(),
        queuedCommands: commands.length,
        connectedDevices: Object.keys(this.devices).length
      }
    };
  },
  
  /**
   * Handle result from device
   */
  onResult: function(result) {
    console.log('Device result:', result.action, result.success ? '✓' : '✗');
    
    // Can trigger follow-up based on result
    if (!result.success && result.retry) {
      // Re-queue for retry
      this.queueCommand({
        action: result.action,
        retry: result.retry
      });
    }
    
    return { success: true };
  },
  
  /**
   * Queue command (from AI or external)
   */
  queueCommand: function(cmd) {
    cmd.id = Date.now().toString(36) + Math.random().toString(36).substr(2, 5);
    cmd.timestamp = Date.now();
    
    this.commandQueue.push(cmd);
    
    if (this.commandQueue.length > this.config.maxQueue) {
      this.commandQueue.shift();
    }
    
    return { success: true, command: cmd };
  },
  
  /**
   * Get pending commands for device
   */
  getPendingCommands: function(deviceId) {
    // Return up to 5 commands
    var commands = this.commandQueue.slice(0, 5);
    this.commandQueue = this.commandQueue.slice(5);
    return commands;
  },
  
  /**
   * External API - queue command
   */
  queueFromExternal: function(data) {
    return this.queueCommand({
      action: data.action,
      app: data.app,
      x: data.x,
      y: data.y,
      text: data.text,
      element: data.element,
      source: 'external'
    });
  },
  
  /**
   * Get device info
   */
  getDeviceInfo: function(deviceId) {
    return this.devices[deviceId] || null;
  },
  
  /**
   * Get all devices
   */
  getAllDevices: function() {
    return {
      devices: this.devices,
      count: Object.keys(this.devices).length
    };
  },
  
  /**
   * Get screenshot
   */
  getScreenshot: function(deviceId) {
    var device = this.devices[deviceId];
    if (device && device.screenshot) {
      return { success: true, screenshot: device.screenshot };
    }
    return { success: false, error: 'No screenshot' };
  },
  
  /**
   * AI Vision - describe screen
   */
  analyzeScreen: function(deviceId) {
    var device = this.devices[deviceId];
    if (!device) {
      return { success: false, error: 'Device not connected' };
    }
    
    var screenshot = device.screenshot;
    var screenState = device.screenState || {};
    
    // In a full implementation, this would:
    // 1. Decode screenshot
    // 2. Send to vision AI
    // 3. Return description
    
    return {
      success: true,
      deviceId: deviceId,
      app: screenState.app,
      // Mock AI description
      aiDescription: "Screen shows app with header, content area, and action button at bottom",
      screenshot: screenshot ? 'available' : 'not available',
      timestamp: Date.now()
    };
  },
  
  /**
   * AI natural command processing
   */
  processNaturalCommand: function(text) {
    text = text.toLowerCase();
    
    // Parse natural language
    if (text.includes('open') || text.includes('launch')) {
      var app = extractAppName(text);
      return this.queueCommand({ action: 'launch', app: app });
    }
    
    if (text.includes('click') || text.includes('tap')) {
      var element = extractElementName(text);
      return this.queueCommand({ action: 'tap', element: element });
    }
    
    if (text.includes('type') || text.includes('input') || text.includes('write')) {
      var content = extractTextContent(text);
      return this.queueCommand({ action: 'input', text: content });
    }
    
    if (text.includes('screenshot') || text.includes('capture')) {
      return this.queueCommand({ action: 'screenshot' });
    }
    
    if (text.includes('describe') || text.includes("what's on")) {
      // This would trigger vision analysis
      return this.queueCommand({ action: 'vision_analyze' });
    }
    
    return { success: false, error: 'Could not understand command' };
  },
  
  // ======================
  // COMMAND HANDLERS
  // ======================
  
  /**
   * Handle /autojspro commands
   */
  onCommand: function(cmd, args) {
    var fullArgs = args.join(' ');
    
    switch (cmd) {
      case 'start':
        return this.start(args[0] ? parseInt(args[0]) : null);
        
      case 'stop':
        return this.queueCommand({ action: 'stop' });
        
      case 'devices':
      case 'status':
        return this.getAllDevices();
        
      case 'launch':
        return this.queueCommand({ action: 'launch', app: args[0] });
        
      case 'tap':
        if (args[0] && args[1]) {
          return this.queueCommand({ action: 'tap', x: parseInt(args[0]), y: parseInt(args[1]) });
        } else if (args[0]) {
          return this.queueCommand({ action: 'tap', element: args[0] });
        }
        return { success: false, error: 'Usage: /autojspro tap <x> <y> or <element>' };
        
      case 'text':
      case 'input':
        var textIdx = args.indexOf('--text');
        if (textIdx >= 0) {
          var text = args.slice(textIdx + 1).join(' ');
          return this.queueCommand({ action: 'input', text: text });
        }
        return { success: false, error: 'Usage: /autojspro input --text <message>' };
        
      case 'screenshot':
        return this.queueCommand({ action: 'screenshot' });
        
      case 'ocr':
        return this.queueCommand({ action: 'ocr' });
        
      case 'elements':
        return this.queueCommand({ action: 'elements' });
        
      case 'home':
        return this.queueCommand({ action: 'home' });
        
      case 'back':
        return this.queueCommand({ action: 'back' });
        
      case 'rule':
        if (args[0] === 'add' && fullArgs.includes('|')) {
          var parts = fullArgs.substring(4).split('|');
          return this.queueCommand({
            action: 'rule_add',
            condition: parts[0].trim(),
            action_action: parts[1].trim()
          });
        }
        return { success: false, error: 'Usage: /autojspro rule add "condition|action"' };
        
      case 'queue':
        // External queue
        return { success: true, message: 'Use POST /api/queue to queue commands' };
        
      default:
        return this.getHelp();
    }
  },
  
  /**
   * Get help
   */
  getHelp: function() {
    return `
🤖 Kingbit Auto.js PRO v2.0.0 Commands:

🚀 START
/autojspro start [port]   Start server
/autojspro stop           Stop client

📱 STATUS
/autojspro devices        Connected devices
/autojspro status        Server status

🎯 ACTIONS
/autojspro launch <app>   Launch app
/autojspro tap <x> <y>   Tap coordinates
/autojspro tap <text>    Tap element with text
/autojspro input --text <msg>  Input text
/autojspro screenshot    Take screenshot
/autojspro ocr           Extract text (OCR)

🧠 AI COMMANDS (natural)
/autojspro open WhatsApp
/autojspro click the login button
/autojspro type hello in the chat
/autojspro what's on screen?

🔧 AUTOMATION
/autojspro rule add "app:whatsapp|tap:send"

🌐 EXTERNAL API
POST /api/queue with {"action": "launch", "app": "whatsapp"}
`;
  }
};

// ======================
// HELPERS
// ======================

function extractAppName(text) {
  // Extract app name from "open WhatsApp"
  var words = text.split(' ');
  for (var i = 0; i < words.length; i++) {
    if (['open', 'launch', 'start'].indexOf(words[i]) >= 0 && words[i + 1]) {
      return words[i + 1];
    }
  }
  return text;
}

function extractElementName(text) {
  // Extract element from "click the send button"
  var match = text.match(/the\s+(.+?)\s+button/);
  if (match) return match[1];
  return text.replace(/click|tap|the|button/g, '').trim();
}

function extractTextContent(text) {
  // Extract text to type
  var match = text.match(/(?:type|input|write)\s+(.+)/);
  if (match) return match[1];
  return text;
}

module.exports = KingbitAutoJSPro;
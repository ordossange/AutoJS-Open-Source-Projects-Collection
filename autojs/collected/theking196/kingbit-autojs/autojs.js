/**
 * Kingbit Auto.js Controller - OpenClaw Skill
 * Receives commands from Auto.js client on phone
 */

var KingbitAutoJS = {
  name: 'kingbit-autojs',
  version: '1.0.0',
  
  // Connected devices
  devices: {},
  
  // Command queue
  pendingCommands: [],
  
  // Configuration
  config: {
    port: 8080,
    apiKey: '',
    autoStart: true
  },
  
  /**
   * Initialize
   */
  initialize: function() {
    console.log('🤖 Kingbit Auto.js Controller initialized');
    return { 
      success: true, 
      message: 'Use /autojs start to begin, then configure your phone with the URL' 
    };
  },
  
  /**
   * Start the server
   */
  start: function(port) {
    port = port || this.config.port;
    
    console.log('Starting server on port ' + port);
    console.log('URL: http://YOUR_IP:' + port);
    console.log('');
    console.log('In the Auto.js script, set:');
    console.log('  CONFIG.OPENCLAW_URL = "http://YOUR_IP:' + port + '"');
    
    return {
      success: true,
      message: 'Server ready on port ' + port,
      endpoints: [
        'GET /autojs/poll - Device polls for commands',
        'POST /autojs/result - Device reports results',
        'GET /autojs/status - Connected devices',
        'GET /autojs/paste - Get script to paste'
      ]
    };
  },
  
  /**
   * Handle poll from device
   */
  onPoll: function(data) {
    var deviceId = data.device_id || 'unknown';
    var deviceInfo = data.device_info || {};
    
    // Register/update device
    this.devices[deviceId] = {
      lastSeen: Date.now(),
      status: data.status,
      info: deviceInfo
    };
    
    // Get pending commands for this device
    var commands = this.getPendingCommands(deviceId);
    
    return {
      success: true,
      commands: commands,
      serverInfo: {
        version: this.version,
        timestamp: Date.now(),
        connectedDevices: Object.keys(this.devices).length
      }
    };
  },
  
  /**
   * Handle result from device
   */
  onResult: function(result) {
    console.log('📱 Device result: ' + JSON.stringify(result));
    
    // Process completion - can trigger next action
    return { success: true };
  },
  
  /**
   * Get pending commands for device
   */
  getPendingCommands: function(deviceId) {
    // Return pending commands (can be queued from AI)
    var cmds = this.pendingCommands.slice(0, 5);
    this.pendingCommands = this.pendingCommands.slice(5);
    return cmds;
  },
  
  /**
   * Queue a command for device
   */
  queueCommand: function(action, params) {
    var cmd = {
      id: Date.now().toString(36) + Math.random().toString(36).substr(2, 5),
      action: action,
      ...params,
      timestamp: Date.now()
    };
    
    this.pendingCommands.push(cmd);
    return { success: true, command: cmd };
  },
  
  /**
   * Get connected devices
   */
  getDevices: function() {
    return {
      devices: this.devices,
      count: Object.keys(this.devices).length
    };
  },
  
  /**
   * Get paste URL
   */
  getPasteUrl: function(baseUrl) {
    var script = `
/ KINGBIT AUTO.JS CLIENT CONFIGURATION /

// 1. Set your OpenClaw URL:
const CONFIG = {
  OPENCLAW_URL: "${baseUrl || 'http://YOUR_IP:PORT'}",
  API_KEY: "${this.config.apiKey}",
  POLL_INTERVAL: 2000,
  DEBUG: true,
  SCREENSHOT_PATH: "/sdcard/kingbit_screenshot.png"
};

// 2. Copy the rest of the code from:
//    https://github.com/theking196/kingbit-autojs/autojs-client.js
`;
    return script;
  },
  
  // ======================
  // COMMAND HANDLERS
  // ======================
  
  /**
   * Launch app on phone
   */
  launchApp: function(packageName) {
    return this.queueCommand('launch', { package: packageName });
  },
  
  /**
   * Tap coordinates
   */
  tap: function(x, y) {
    return this.queueCommand('tap', { x: parseInt(x), y: parseInt(y) });
  },
  
  /**
   * Input text
   */
  inputText: function(text) {
    return this.queueCommand('text', { text: text });
  },
  
  /**
   * Take screenshot
   */
  screenshot: function() {
    return this.queueCommand('screenshot', {});
  },
  
  /**
   * Go home
   */
  home: function() {
    return this.queueCommand('home', {});
  },
  
  /**
   * Go back
   */
  back: function() {
    return this.queueCommand('back', {});
  },
  
  // ======================
  // AI COMMANDS
  // ======================
  
  /**
   * Handle AI command (called from chat)
   */
  onCommand: function(cmd, args) {
    switch (cmd) {
      case 'start':
        return this.start(args[0] ? parseInt(args[0]) : null);
        
      case 'stop':
        return this.queueCommand('stop_client', {});
        
      case 'devices':
      case 'status':
        return this.getDevices();
        
      case 'launch':
        return this.launchApp(args[0]);
        
      case 'tap':
        return this.tap(args[0], args[1]);
        
      case 'text':
        return this.inputText(args.join(' '));
        
      case 'screenshot':
        return this.screenshot();
        
      case 'home':
        return this.home();
        
      case 'back':
        return this.back();
        
      case 'help':
      default:
        return this.getHelp();
    }
  },
  
  /**
   * Get help
   */
  getHelp: function() {
    return `
🤖 Kingbit Auto.js Commands:

🚀 START
/autojs start [port]    Start server (default 8080)
/autojs stop            Stop client on phone

📱 STATUS
/autojs devices         Show connected devices
/autojs status         Device status

📲 ACTIONS
/autojs launch <app>    Launch app by package
/autojs tap <x> <y>    Tap coordinates
/autojs text <msg>    Input text
/autojs screenshot    Take screenshot
/autojs home         Go home
/autojs back         Press back

⚡ FROM AI CHAT:
Just tell me naturally:
- "Open WhatsApp"
- "Take a screenshot"
- "Go back"
- "Click the send button"

🔗 CONFIG:
Set in Auto.js: CONFIG.OPENCLAW_URL = "http://YOUR_IP:PORT"
`;
  }
};

module.exports = KingbitAutoJS;
/**
 * Kingbit Auto.js - Skill Index
 */

var KingbitAutoJS = {
  name: 'kingbit-autojs',
  fullName: 'Kingbit Auto.js Controller',
  description: 'Control Android phone via Auto.js - paste client on phone, control from OpenClaw AI',
  version: '1.0.0',
  author: 'Kingbit',
  category: 'automation',
  tags: ['auto.js', 'android', 'phone', 'control', 'automation'],
  
  // Load controller
  controller: require('./autojs.js'),
  
  // Initialize
  onLoad: function() {
    console.log('🤖 Kingbit Auto.js Controller loaded');
    return this.controller.initialize();
  },
  
  // Handle messages
  onMessage: function(message, context) {
    var parts = message.split(' ');
    var command = parts[0];
    var args = parts.slice(1);
    
    return this.controller.onCommand(command, args);
  },
  
  // Get info
  getInfo: function() {
    return {
      name: this.name,
      version: this.version,
      description: this.description,
      commands: [
        '/autojs start [port] - Start server',
        '/autojs devices - Show connected phones',
        '/autojs launch <app> - Launch app on phone',
        '/autojs screenshot - Take screenshot',
        '/autojs help - Show all commands'
      ]
    };
  },
  
  // Uninstall
  onUnload: function() {
    return { success: true, message: 'Auto.js Controller unloaded' };
  }
};

module.exports = KingbitAutoJS;
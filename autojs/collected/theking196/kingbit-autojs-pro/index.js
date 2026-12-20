/**
 * Kingbit Auto.js PRO - Skill Index
 */

var KingbitAutoJSPro = {
  name: 'kingbit-autojs-pro',
  fullName: 'Kingbit Auto.js PRO',
  description: 'Enhanced phone control with AI vision, OCR, automation rules',
  version: '2.0.0',
  author: 'Kingbit',
  category: 'automation',
  tags: ['auto.js', 'phone', 'ai', 'vision', 'automation'],
  requires: ['http'],
  
  controller: require('./autojs-pro-controller.js'),
  
  onLoad: function() {
    console.log('🤖 Kingbit Auto.js PRO loaded');
    return this.controller.initialize();
  },
  
  onMessage: function(message, context) {
    var parts = message.split(' ');
    var command = parts[0];
    var args = parts.slice(1);
    
    return this.controller.onCommand(command, args);
  },
  
  getInfo: function() {
    return {
      name: this.name,
      version: this.version,
      commands: [
        '/autojspro start - Start server',
        '/autojspro devices - Show devices',
        '/autojspro launch <app> - Launch app',
        '/autojspro screenshot - Capture screen',
        '/autojspro tap <text> - Tap element',
        '/autojspro help - Show help'
      ]
    };
  },
  
  onUnload: function() {
    return { success: true };
  }
};

module.exports = KingbitAutoJSPro;
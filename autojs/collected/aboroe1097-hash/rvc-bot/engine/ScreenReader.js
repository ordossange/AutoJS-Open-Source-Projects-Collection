const { Logger } = require('../lib/Logger');

const ScreenReader = {
  capture() {
    try {
      return captureScreen();
    } catch (e) {
      Logger.error('Screen capture failed: ' + e.message, 'Screen');
      return null;
    }
  },

  findText(label) {
    return text(label).findOnce();
  },

  findAllText(label) {
    return text(label).find();
  },

  findTextContains(label) {
    return textContains(label).findOnce();
  },

  findDesc(label) {
    return desc(label).findOnce();
  },

  findDescContains(label) {
    return descContains(label).findOnce();
  },

  findId(id) {
    return id(id).findOnce();
  },

  findButtonWithText(text) {
    return text(text).filter(c => c.clickable()).findOnce();
  },

  findAllClickable() {
    return className('android.widget.Button').find();
  },

  findAllTexts() {
    return className('android.widget.TextView').find();
  },

  getScreenBounds() {
    return { width: device.width, height: device.height };
  },

  readText(img) {
    try {
      if (typeof ocr === 'undefined') return null;
      const result = ocr.recognize(img || this.capture());
      if (result && result.text) return result.text.trim();
      return null;
    } catch (e) {
      Logger.warn('OCR failed: ' + e.message, 'Screen');
      return null;
    }
  },

  readTextRegion(x, y, w, h) {
    const full = this.capture();
    if (!full) return null;
    const region = images.clip(full, x, y, w, h);
    return this.readText(region);
  },

  detectGameState() {
    const state = {
      screen: null,
      resources: null,
      troops: null,
      hasMail: false,
      hasAllianceHelp: false,
      marchCount: 0
    };

    if (text('World').findOnce() || desc('World').findOnce()) state.screen = 'world';
    else if (text('City').findOnce() || desc('City').findOnce()) state.screen = 'city';
    else if (textContains('March').findOnce()) state.screen = 'gathering';
    else if (text('Research').findOnce() || text('Academy').findOnce()) state.screen = 'academy';
    else if (text('Alliance').findOnce()) state.screen = 'alliance';
    else if (text('Mail').findOnce()) state.screen = 'mail';
    else state.screen = 'unknown';

    if (descContains('Mail').findOnce()) state.hasMail = true;

    return state;
  },

  readResources() {
    const screen = this.capture();
    if (!screen) return null;

    const possible = this.findAllTexts();
    const rss = { food: 0, wood: 0, stone: 0, gold: 0 };

    for (const el of possible) {
      const txt = el.text();
      if (!txt) continue;
      const lower = txt.toLowerCase();
      const num = parseInt(txt.replace(/[^0-9]/g, ''));
      if (isNaN(num)) continue;

      if (lower.includes('food') || lower.includes('k')) rss.food = Math.max(rss.food, num);
      else if (lower.includes('wood')) rss.wood = Math.max(rss.wood, num);
      else if (lower.includes('stone')) rss.stone = Math.max(rss.stone, num);
      else if (lower.includes('gold')) rss.gold = Math.max(rss.gold, num);
    }

    return rss;
  },

  findImage(templatePath, threshold = 0.8) {
    const screen = this.capture();
    if (!screen) return null;
    try {
      const template = images.read(templatePath);
      if (!template) return null;
      const match = images.findImage(screen, template, { threshold });
      template.recycle();
      return match;
    } catch (e) {
      Logger.warn(`findImage failed: ${templatePath}`, 'Screen');
      return null;
    }
  },

  waitForText(label, timeoutMs = 5000) {
    const start = Date.now();
    while (Date.now() - start < timeoutMs) {
      const el = this.findText(label);
      if (el) return el;
      sleep(300);
    }
    return null;
  },

  waitForTextContains(label, timeoutMs = 5000) {
    const start = Date.now();
    while (Date.now() - start < timeoutMs) {
      const el = this.findTextContains(label);
      if (el) return el;
      sleep(300);
    }
    return null;
  }
};

module.exports = { ScreenReader };

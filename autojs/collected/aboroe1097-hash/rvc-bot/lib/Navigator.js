const { ActionExecutor } = require('../engine/ActionExecutor');
const { Logger } = require('./Logger');

const Navigator = {
  _currentScreen: null,

  detectScreen() {
    if (text('World').findOnce()) return 'world';
    if (text('City').findOnce()) return 'city';
    if (text('Map').findOnce()) return 'map';
    if (text('Inventory').findOnce()) return 'inventory';
    if (text('Alliance').findOnce()) return 'alliance';
    if (text('Research').findOnce()) return 'research';
    if (text('Academy').findOnce()) return 'academy';
    if (textContains('March').findOnce()) return 'gathering';
    if (text('Mail').findOnce()) return 'mail';
    if (text('Store').findOnce()) return 'store';
    if (text('Settings').findOnce()) return 'settings';
    if (text('Rankings').findOnce()) return 'rankings';
    return null;
  },

  goTo(screenName, timeoutMs = 15000) {
    Logger.info(`Navigating to: ${screenName}`, 'Navigator');
    const current = this.detectScreen();
    if (current === screenName) return true;

    const start = Date.now();
    while (Date.now() - start < timeoutMs) {
      const now = this.detectScreen();
      if (now === screenName) return true;
      if (!now) {
        sleep(500);
        continue;
      }

      if (screenName === 'city') {
        if (this._tapButton('City')) return true;
        if (this._tapDesc('Back')) return true;
      } else if (screenName === 'world') {
        if (this._tapButton('World')) return true;
      } else if (screenName === 'academy') {
        if (this._findAndTapBuilding('Academy')) return true;
      } else if (screenName === 'alliance') {
        if (this._tapButton('Alliance')) return true;
      } else if (screenName === 'mail') {
        if (this._tapDescContains('Mail')) return true;
      }

      sleep(1000);
    }
    Logger.warn(`Navigation timeout: could not reach ${screenName}`, 'Navigator');
    return false;
  },

  goHome() {
    return this.goTo('city', 10000);
  },

  _tapButton(name) {
    const btn = text(name).findOnce();
    if (btn) { ActionExecutor.tap(btn); return true; }
    return false;
  },

  _tapDesc(name) {
    const el = desc(name).findOnce();
    if (el) { ActionExecutor.tap(el); return true; }
    return false;
  },

  _tapDescContains(str) {
    const el = descContains(str).findOnce();
    if (el) { ActionExecutor.tap(el); return true; }
    return false;
  },

  _findAndTapBuilding(name) {
    const el = text(name).findOnce();
    if (el) { ActionExecutor.tap(el); return true; }
    const img = images.findImage(captureScreen(), `assets/templates/${name}.png`, { threshold: 0.8 });
    if (img) { ActionExecutor.tapPoint(img.x + img.w/2, img.y + img.h/2); return true; }
    return false;
  }
};

module.exports = { Navigator };

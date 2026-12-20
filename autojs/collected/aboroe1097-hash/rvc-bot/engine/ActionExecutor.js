const { Logger } = require('../lib/Logger');

const ActionExecutor = {
  _speed: 1.0,

  setSpeed(speed) { this._speed = speed; },

  tap(el) {
    if (!el) { Logger.warn('tap: null element', 'Action'); return false; }
    try {
      const bounds = el.bounds();
      const x = bounds.left + bounds.width() / 2;
      const y = bounds.top + bounds.height() / 2;
      click(x, y);
      Logger.debug(`tap (${Math.round(x)},${Math.round(y)})`, 'Action');
      return true;
    } catch (e) {
      Logger.error('tap failed: ' + e.message, 'Action');
      return false;
    }
  },

  tapPoint(x, y) {
    click(x, y);
    Logger.debug(`tapPoint (${Math.round(x)},${Math.round(y)})`, 'Action');
  },

  longPress(el, durationMs = 1000) {
    if (!el) return false;
    const bounds = el.bounds();
    const x = bounds.left + bounds.width() / 2;
    const y = bounds.top + bounds.height() / 2;
    press(x, y, durationMs);
    return true;
  },

  swipe(startX, startY, endX, endY, durationMs = 300) {
    swipe(startX, startY, endX, endY, durationMs);
  },

  swipeUp(el = null, distance = 300) {
    if (el) {
      const bounds = el.bounds();
      const cx = bounds.left + bounds.width() / 2;
      const cy = bounds.top + bounds.height() / 2;
      this.swipe(cx, cy + distance/2, cx, cy - distance/2);
    } else {
      const w = device.width;
      const h = device.height;
      this.swipe(w/2, h * 0.7, w/2, h * 0.3);
    }
  },

  swipeDown(el = null, distance = 300) {
    if (el) {
      const bounds = el.bounds();
      const cx = bounds.left + bounds.width() / 2;
      const cy = bounds.top + bounds.height() / 2;
      this.swipe(cx, cy - distance/2, cx, cy + distance/2);
    } else {
      const w = device.width;
      const h = device.height;
      this.swipe(w/2, h * 0.3, w/2, h * 0.7);
    }
  },

  typeText(text) {
    if (typeof text === 'string') {
      for (const ch of text) {
        paste(ch);
        sleep(50);
      }
    }
  },

  wait(ms) {
    sleep(Math.round(ms * this._speed));
  },

  waitForText(label, timeoutMs = 5000) {
    const start = Date.now();
    while (Date.now() - start < timeoutMs) {
      if (text(label).findOnce()) return true;
      sleep(300);
    }
    return false;
  },

  waitForTextContains(label, timeoutMs = 5000) {
    const start = Date.now();
    while (Date.now() - start < timeoutMs) {
      if (textContains(label).findOnce()) return true;
      sleep(300);
    }
    return false;
  },

  waitForDesc(label, timeoutMs = 5000) {
    const start = Date.now();
    while (Date.now() - start < timeoutMs) {
      if (desc(label).findOnce()) return true;
      sleep(300);
    }
    return false;
  }
};

module.exports = { ActionExecutor };

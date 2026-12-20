const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');
const { Config } = require('../lib/Config');

class GatherResources extends BaseTask {
  async execute() {
    const gatherCfg = this.account.gathering || {};
    const marches = gatherCfg.marches || Config.get('gathering.marches') || [];
    if (marches.length === 0) return this.skip('no gathering config');

    const state = ScreenReader.detectGameState();
    if (state.screen === 'gathering') {
      const idle = Config.get('gathering.idleMode');
      if (!idle) return this.skip('marches already active');
    }

    const worldBtn = ScreenReader.findText('World') || ScreenReader.findDesc('World');
    if (!worldBtn) {
      return this.skip('world map not accessible');
    }

    ActionExecutor.tap(worldBtn);
    ActionExecutor.wait(3000);

    let sent = 0;
    for (const march of marches) {
      if (this._stopped) break;
      if (march.enabled === false) continue;

      const tile = this._findTile(march.rss, march.minLevel);
      if (!tile) {
        this.log(`No ${march.rss} tile level ${march.minLevel}+ found`);
        continue;
      }

      ActionExecutor.tap(tile);
      ActionExecutor.wait(2000);

      const gatherBtn = ScreenReader.findButtonWithText('Gather')
        || ScreenReader.findDescContains('Gather');
      if (!gatherBtn) {
        back();
        ActionExecutor.wait(500);
        continue;
      }

      ActionExecutor.tap(gatherBtn);
      ActionExecutor.wait(2000);

      if (march.maxDistance) {
        const distSlider = ScreenReader.findDescContains('Distance');
        if (distSlider) {
          this._adjustDistance(march.maxDistance);
          ActionExecutor.wait(500);
        }
      }

      const marchBtn = ScreenReader.findButtonWithText('March')
        || ScreenReader.findDescContains('March')
        || ScreenReader.findTextContains('Send');
      if (marchBtn) {
        ActionExecutor.tap(marchBtn);
        ActionExecutor.wait(2000);
        sent++;
        this.log(`Sent march to ${march.rss}`);
      } else {
        back();
        ActionExecutor.wait(500);
      }
    }

    const cityBtn = ScreenReader.findText('City');
    if (cityBtn) ActionExecutor.tap(cityBtn);

    if (sent === 0) return this.skip('no tiles available');
    return this.success(`sent ${sent} march(es)`);
  }

  _findTile(rss, minLevel) {
    const candidates = [];
    const tiles = className('android.view.View').find();
    for (const tile of tiles) {
      const txt = tile.text() || '';
      if (!txt.toLowerCase().includes(rss.toLowerCase())) continue;
      const lvl = parseInt(txt.match(/Lv\.?(\d+)/i)?.[1] || '0');
      if (lvl >= (minLevel || 1)) {
        candidates.push({ el: tile, level: lvl, text: txt });
      }
    }

    if (candidates.length === 0) return null;

    candidates.sort((a, b) => b.level - a.level);
    return candidates[0].el;
  }

  _adjustDistance(maxDist) {
    const slider = descContains('Distance').findOnce();
    if (!slider) return;

    const bounds = slider.bounds();
    const cx = bounds.left + bounds.width() / 2;
    const cy = bounds.top + bounds.height() / 2;
    const ratio = Math.min(maxDist / 30, 1);
    const x = bounds.left + bounds.width() * ratio;
    ActionExecutor.tapPoint(x, cy);
  }
}

taskRegistry.register(GatherResources);
module.exports = { GatherResources };

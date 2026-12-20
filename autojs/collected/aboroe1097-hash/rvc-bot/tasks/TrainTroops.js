const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');
const { Config } = require('../lib/Config');

class TrainTroops extends BaseTask {
  async execute() {
    const trainingCfg = this.account.training || Config.get('training');
    if (!trainingCfg || !trainingCfg.troops || trainingCfg.troops.length === 0) {
      return this.skip('no training config');
    }

    if (trainingCfg.stopOnRssLow) {
      const rss = ScreenReader.readResources();
      if (rss && rss.food < (trainingCfg.rssThreshold || 100000)) {
        return this.skip('resources too low for training');
      }
    }

    const barracks = ScreenReader.findTextContains('Barracks');
    if (!barracks) {
      return this.skip('barracks not found');
    }

    ActionExecutor.tap(barracks);
    ActionExecutor.wait(3000);

    let trained = 0;
    for (const troop of trainingCfg.troops) {
      if (this._stopped) break;
      if (!troop.enabled && troop.enabled !== undefined) continue;

      const troopTab = ScreenReader.findTextContains(troop.type);
      if (troopTab) {
        ActionExecutor.tap(troopTab);
        ActionExecutor.wait(1000);
      }

      const trainBtn = ScreenReader.findButtonWithText('Train');
      if (trainBtn) {
        ActionExecutor.tap(trainBtn);
        ActionExecutor.wait(500);
      }

      const maxBtn = ScreenReader.findDescContains('Max')
        || ScreenReader.findText('Max');
      if (maxBtn) {
        ActionExecutor.tap(maxBtn);
        ActionExecutor.wait(500);
      }

      const confirmBtn = ScreenReader.findButtonWithText('Train')
        || ScreenReader.findDescContains('Confirm');
      if (confirmBtn) {
        ActionExecutor.tap(confirmBtn);
        ActionExecutor.wait(2000);
        trained += troop.count;
        this.log(`Training ${troop.type}: ${troop.count}`);
      }
    }

    back();

    if (trained === 0) return this.skip('no troops trained');
    return this.success(`trained ${trained} troops`);
  }
}

taskRegistry.register(TrainTroops);
module.exports = { TrainTroops };

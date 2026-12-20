const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');
const { Config } = require('../lib/Config');

class UpgradeBuilding extends BaseTask {
  async execute() {
    const priority = this.account.buildingPriority || Config.get('buildingPriority') || [];
    if (priority.length === 0) return this.skip('no building priority configured');

    const upgradeCfg = this.account.upgrade || Config.get('upgrade') || {};
    const maxLvl = upgradeCfg.maxLevel || 25;

    for (const building of priority) {
      if (this._stopped) break;

      const el = ScreenReader.findTextContains(building);
      if (!el) {
        this.log(`${building}: not found on screen`);
        continue;
      }

      ActionExecutor.tap(el);
      ActionExecutor.wait(2000);

      const upgradeBtn = ScreenReader.findButtonWithText('Upgrade')
        || ScreenReader.findDescContains('Upgrade');
      if (!upgradeBtn) {
        this.log(`${building}: cannot upgrade (missing upgrade button)`);
        back();
        ActionExecutor.wait(1000);
        continue;
      }

      ActionExecutor.tap(upgradeBtn);
      ActionExecutor.wait(1500);

      const lvlText = ScreenReader.findTextContains('Level');
      if (lvlText) {
        const match = lvlText.text().match(/Level\s*(\d+)/i);
        if (match && parseInt(match[1]) >= maxLvl) {
          this.log(`${building}: already max level (${match[1]})`);
          back();
          ActionExecutor.wait(1000);
          continue;
        }
      }

      const confirmBtn = ScreenReader.findButtonWithText('Upgrade')
        || ScreenReader.findDescContains('Confirm')
        || ScreenReader.findDescContains('Upgrade');
      if (confirmBtn) {
        ActionExecutor.tap(confirmBtn);
        ActionExecutor.wait(3000);
        this.log(`${building}: upgrade started`);
        back();
        return this.success(`${building} upgrading`);
      }

      back();
      ActionExecutor.wait(1000);
    }

    return this.skip('no buildings eligible');
  }
}

taskRegistry.register(UpgradeBuilding);
module.exports = { UpgradeBuilding };

const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');
const { Config } = require('../lib/Config');

class HealTroops extends BaseTask {
  async execute() {
    const healCfg = this.account.healing || Config.get('healing');
    if (!healCfg || !healCfg.autoHeal) return this.skip('healing disabled');

    const hospital = ScreenReader.findTextContains('Hospital');
    if (!hospital) return this.skip('hospital not found');

    ActionExecutor.tap(hospital);
    ActionExecutor.wait(3000);

    const healBtn = ScreenReader.findButtonWithText('Heal')
      || ScreenReader.findDescContains('Heal')
      || ScreenReader.findTextContains('Heal All');
    if (!healBtn) {
      back();
      return this.skip('nothing to heal');
    }

    ActionExecutor.tap(healBtn);
    ActionExecutor.wait(2000);

    const confirmBtn = ScreenReader.findButtonWithText('Heal')
      || ScreenReader.findDescContains('Confirm');
    if (confirmBtn) {
      ActionExecutor.tap(confirmBtn);
      ActionExecutor.wait(2000);
      this.log('Healing initiated');
    }

    back();
    return this.success('troops healing');
  }
}

taskRegistry.register(HealTroops);
module.exports = { HealTroops };

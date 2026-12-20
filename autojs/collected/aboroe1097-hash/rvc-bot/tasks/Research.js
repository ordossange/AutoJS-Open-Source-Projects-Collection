const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');
const { Config } = require('../lib/Config');

class Research extends BaseTask {
  async execute() {
    const researchCfg = this.account.research || {};
    const priority = Config.get('researchPriority') || {};
    if (Object.keys(priority).length === 0) return this.skip('no research priority');

    const navSuccess = this._navigateToResearch();
    if (!navSuccess) return this.skip('research screen not found');

    let researched = 0;
    for (const [category, techs] of Object.entries(priority)) {
      if (this._stopped) break;
      if (researchCfg[category] === false) {
        this.log(`Skipping ${category} (disabled)`);
        continue;
      }

      const tab = ScreenReader.findTextContains(category)
        || ScreenReader.findDescContains(category);
      if (!tab) {
        this.log(`${category} tab not found`);
        continue;
      }

      ActionExecutor.tap(tab);
      ActionExecutor.wait(1500);

      for (const tech of techs) {
        if (this._stopped) break;

        const node = ScreenReader.findTextContains(tech)
          || ScreenReader.findDescContains(tech);
        if (!node) {
          this.log(`${tech}: not visible`);
          continue;
        }

        ActionExecutor.tap(node);
        ActionExecutor.wait(1000);

        const researchBtn = ScreenReader.findButtonWithText('Research')
          || ScreenReader.findDescContains('Research');
        if (!researchBtn) {
          back();
          ActionExecutor.wait(500);
          continue;
        }

        ActionExecutor.tap(researchBtn);
        ActionExecutor.wait(2000);
        researched++;
        this.log(`Researched: ${tech}`);
      }
    }

    this._goBackToCity();

    if (researched === 0) return this.skip('nothing to research');
    return this.success(`researched ${researched} tech(s)`);
  }

  _navigateToResearch() {
    const academy = ScreenReader.findTextContains('Academy');
    if (academy) {
      ActionExecutor.tap(academy);
      ActionExecutor.wait(3000);
      return true;
    }

    const researchMain = ScreenReader.findText('Research');
    if (researchMain) {
      ActionExecutor.tap(researchMain);
      ActionExecutor.wait(3000);
      return true;
    }

    return false;
  }

  _goBackToCity() {
    for (let i = 0; i < 3; i++) {
      const cityBtn = ScreenReader.findText('City');
      if (cityBtn) { ActionExecutor.tap(cityBtn); return; }
      back();
      ActionExecutor.wait(1000);
    }
  }
}

taskRegistry.register(Research);
module.exports = { Research };

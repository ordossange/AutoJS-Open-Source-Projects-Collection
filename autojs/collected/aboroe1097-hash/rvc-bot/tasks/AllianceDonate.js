const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');

class AllianceDonate extends BaseTask {
  async execute() {
    this.log('Checking alliance donations...');

    const allianceBtn = ScreenReader.findTextContains('Alliance')
      || ScreenReader.findDescContains('Alliance');
    if (!allianceBtn) {
      return this.skip('alliance screen not found');
    }

    ActionExecutor.tap(allianceBtn);
    ActionExecutor.wait(3000);

    const donateBtn = ScreenReader.findTextContains('Donate')
      || ScreenReader.findDescContains('Donate');
    if (!donateBtn) {
      back();
      return this.skip('donate button not found');
    }

    ActionExecutor.tap(donateBtn);
    ActionExecutor.wait(2000);

    let donated = 0;
    for (let i = 0; i < 3; i++) {
      const helpBtn = ScreenReader.findTextContains('Help')
        || ScreenReader.findText('Donate')
        || ScreenReader.findDescContains('Donate');
      if (helpBtn) {
        ActionExecutor.tap(helpBtn);
        ActionExecutor.wait(1500);
        donated++;
      } else {
        break;
      }
    }

    back();
    ActionExecutor.wait(1000);
    back();

    if (donated === 0) return this.skip('no donations available');
    return this.success(`donated ${donated} time(s)`);
  }
}

taskRegistry.register(AllianceDonate);
module.exports = { AllianceDonate };

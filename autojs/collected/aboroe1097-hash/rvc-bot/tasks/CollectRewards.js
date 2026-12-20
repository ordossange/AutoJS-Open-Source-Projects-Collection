const { BaseTask } = require('./Task');
const { taskRegistry } = require('./registry');
const { ActionExecutor } = require('../engine/ActionExecutor');
const { ScreenReader } = require('../engine/ScreenReader');

class CollectRewards extends BaseTask {
  async execute() {
    this.log('Collecting rewards...');

    const collected = [];

    if (ScreenReader.findDescContains('Mail')) {
      ActionExecutor.tap(ScreenReader.findDescContains('Mail'));
      ActionExecutor.wait(2000);

      const collectAll = ScreenReader.findButtonWithText('Collect All')
        || ScreenReader.findDescContains('Collect All');
      if (collectAll) {
        ActionExecutor.tap(collectAll);
        ActionExecutor.wait(1000);
        collected.push('mail');
      }

      back();
      ActionExecutor.wait(1000);
    }

    if (ScreenReader.findTextContains('Quest') || ScreenReader.findDescContains('Quest')) {
      const quest = ScreenReader.findTextContains('Quest') || ScreenReader.findDescContains('Quest');
      ActionExecutor.tap(quest);
      ActionExecutor.wait(2000);

      const collectBtns = ScreenReader.findAllText('Collect');
      if (collectBtns && collectBtns.length > 0) {
        for (const btn of collectBtns) {
          ActionExecutor.tap(btn);
          ActionExecutor.wait(300);
        }
        collected.push('quests');
      }

      back();
      ActionExecutor.wait(1000);
    }

    if (collected.length === 0) {
      return this.skip('nothing to collect');
    }

    return this.success(`collected: ${collected.join(', ')}`);
  }
}

taskRegistry.register(CollectRewards);
module.exports = { CollectRewards };

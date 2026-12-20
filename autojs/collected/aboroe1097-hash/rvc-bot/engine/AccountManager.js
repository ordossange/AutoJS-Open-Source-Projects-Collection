const { Logger } = require('../lib/Logger');
const { Config } = require('../lib/Config');
const { ActionExecutor } = require('./ActionExecutor');
const { ScreenReader } = require('./ScreenReader');

const AccountManager = {
  _currentIndex: -1,

  getCurrentIndex() { return this._currentIndex; },

  async switchToAccount(account, accounts) {
    Logger.info(`Switching to account: ${account.name} (id: ${account.id})`, 'Account');

    if (!account.loginMethod || account.loginMethod === 'manual') {
      Logger.info('Manual account — assuming already logged in', 'Account');
      return true;
    }

    const loggedIn = await this._isLoggedIn(account);
    if (loggedIn) {
      Logger.info(`Already on account: ${account.name}`, 'Account');
      return true;
    }

    if (accounts.length <= 1) {
      Logger.warn('Single account mode — assuming correct account', 'Account');
      return true;
    }

    const success = await this._performLogin(account);
    if (success) {
      Logger.success(`Switched to: ${account.name}`, 'Account');
    } else {
      Logger.error(`Failed to switch to: ${account.name}`, 'Account');
    }
    return success;
  },

  async _isLoggedIn(account) {
    const state = ScreenReader.detectGameState();
    if (state.screen !== 'unknown') return true;

    if (account.loginDetectText) {
      return !!ScreenReader.findTextContains(account.loginDetectText);
    }
    return false;
  },

  async _performLogin(account) {
    Logger.debug(`Attempting login for: ${account.name}`, 'Account');

    const loginBtn = ScreenReader.findButtonWithText('Login') || ScreenReader.findDescContains('Login');
    if (loginBtn) {
      ActionExecutor.tap(loginBtn);
      sleep(3000);
    }

    if (account.email) {
      const emailField = descContains('Email').findOnce() || textContains('Email').findOnce();
      if (emailField) {
        ActionExecutor.tap(emailField);
        sleep(500);
        ActionExecutor.typeText(account.email);
        sleep(500);
      }
    }

    if (account.password) {
      const passField = descContains('Password').findOnce() || textContains('Password').findOnce();
      if (passField) {
        ActionExecutor.tap(passField);
        sleep(500);
        ActionExecutor.typeText(account.password);
        sleep(500);
      }
    }

    const submitBtn = ScreenReader.findButtonWithText('Confirm')
      || ScreenReader.findButtonWithText('Sign in')
      || ScreenReader.findDescContains('Confirm');
    if (submitBtn) {
      ActionExecutor.tap(submitBtn);
      sleep(5000);
    }

    return ScreenReader.waitForTextContains('City', 10000) || ScreenReader.waitForTextContains('World', 10000);
  },

  async returnToAccountList() {
    Logger.info('Returning to account list', 'Account');
    for (let i = 0; i < 5; i++) {
      back();
      sleep(1000);
      if (ScreenReader.findTextContains('Account') || ScreenReader.findTextContains('Login')) {
        return true;
      }
    }
    return false;
  }
};

module.exports = { AccountManager };

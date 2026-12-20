const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');

class LoginPage extends BasePage {
  constructor(page) {
    super(page);

    this.emailInput = page.locator('#email');
    this.passwordInput = page.locator('#password');
    this.signInButton = page.getByRole('button', { name: 'Sign In' });

    this.dashboardTitle = page.getByRole('heading', { name: 'Dashboard' });
    this.logoutButton = page.getByRole('button', { name: 'Logout' });
    this.userInformationTitle = page.getByRole('heading', { name: 'User Information' });
    this.educationTitle = page.getByRole('heading', { name: 'Education' });
  }

  async openLoginPage() {
    await this.goto(env.baseUrl);
  }

  async enterEmail(email) {
    await this.fill(this.emailInput, email);
  }

  async enterPassword(password) {
    await this.fill(this.passwordInput, password);
  }

  async clickLoginButton() {
    await this.click(this.signInButton);
  }

  async loginAs(user) {
    await this.openLoginPage();
    await this.enterEmail(user.email);
    await this.enterPassword(user.password);
    await this.clickLoginButton();
  }

  async verifyDashboardDisplayed() {
    await this.page.waitForLoadState('networkidle');
    await expect(this.dashboardTitle).toBeVisible();
    await expect(this.logoutButton).toBeVisible();
  }

  async verifyLoginErrorContains(message) {
    await expect(this.page.getByText(new RegExp(this.escapeRegExp(message), 'i')).first()).toBeVisible({
      timeout: 10000,
    });
  }

  async verifyLoginSuccessForRole(role) {
    await this.page.waitForLoadState('networkidle');

    if (role === 'student') {
      await expect(this.educationTitle).toBeVisible({ timeout: 10000 });
      await expect(this.page).toHaveURL(/\/student\/home/);
      return;
    }

    await this.verifyDashboardDisplayed();
  }

  escapeRegExp(value) {
    return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
  }
}

module.exports = LoginPage;

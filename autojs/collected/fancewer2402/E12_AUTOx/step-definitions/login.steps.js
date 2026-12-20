const { Given, When, Then } = require('@cucumber/cucumber');
const users = require('../test-data/users.json');

Given('the user opens the E12 login page', async function () {
  await this.loginPage.openLoginPage();
});

When('the user enters valid Admin credentials', async function () {
  await this.loginPage.enterEmail(users.admin.email);
  await this.loginPage.enterPassword(users.admin.password);
});

When('the user clicks the login button', async function () {
  await this.loginPage.clickLoginButton();
});

Then('the system redirects to the dashboard successfully', async function () {
  await this.loginPage.verifyDashboardDisplayed();
});

Given('the admin is logged into the system', async function () {
  await this.loginPage.openLoginPage();
  await this.loginPage.enterUsername(users.admin.username);
  await this.loginPage.enterPassword(users.admin.password);
  await this.loginPage.clickLoginButton();
  await this.loginPage.verifyDashboardDisplayed();
});

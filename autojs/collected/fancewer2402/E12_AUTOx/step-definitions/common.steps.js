const { Given } = require('@cucumber/cucumber');
const users = require('../test-data/users.json');
const UserPage = require('../pages/UserPage');

Given('the admin is logged in', async function () {
  await this.loginPage.openLoginPage();
  await this.loginPage.enterEmail(users.admin.email);
  await this.loginPage.enterPassword(users.admin.password);
  await this.loginPage.clickLoginButton();
  await this.loginPage.verifyDashboardDisplayed();
});

Given('the admin is on the user management page', async function () {
  this.userPage = new UserPage(this.page);
  await this.userPage.goToUserManagementPage();
  await this.userPage.verifyUserManagementPageDisplayed();
});

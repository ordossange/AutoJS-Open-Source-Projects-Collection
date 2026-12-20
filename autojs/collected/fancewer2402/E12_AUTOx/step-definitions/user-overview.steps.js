const { Given, When, Then } = require('@cucumber/cucumber');
const LoginPage = require('../pages/LoginPage');
const userOverviewData = require('../test-data/userOverviewData.json');

Given('the target user account is {string}', { timeout: 30000 }, async function (status) {
  await this.userPage.ensureUserStatus(userOverviewData.targetUser, status);
});

When(
  'the admin opens the {string} confirmation for the target user',
  { timeout: 30000 },
  async function (action) {
    await this.userPage.openUserStatusConfirmation(userOverviewData.targetUser, action);
  }
);

When('the admin confirms the {string} status change', { timeout: 30000 }, async function (action) {
  await this.userPage.confirmUserStatusChange(action);
});

When('the admin cancels the status change', async function () {
  await this.userPage.cancelUserStatusChange();
});

When('the target user attempts to log in', { timeout: 30000 }, async function () {
  this.targetLoginContext = await this.browser.newContext();
  this.targetLoginPageObject = new LoginPage(await this.targetLoginContext.newPage());
  await this.targetLoginPageObject.loginAs(userOverviewData.targetUser);
});

When('the admin searches users with a matching keyword', async function () {
  this.searchKeyword = userOverviewData.search.matchedKeyword;
  await this.userPage.searchUser(this.searchKeyword);
});

When('the admin searches users with a no-match keyword', async function () {
  this.searchKeyword = userOverviewData.search.noMatchKeyword;
  await this.userPage.searchUser(this.searchKeyword);
});

Then('the target user account should be {string}', { timeout: 30000 }, async function (status) {
  await this.userPage.verifyUserStatus(userOverviewData.targetUser, status);
});

Then('the login should be rejected because the account is deactivated', async function () {
  await this.targetLoginPageObject.verifyLoginErrorContains('account has been deactivated');
  await this.targetLoginContext.close();
});

Then('the user list should display users matching the keyword', async function () {
  await this.userPage.verifySearchResultsMatchKeyword(this.searchKeyword);
});

Then('the user list should not display any matching users', async function () {
  await this.userPage.verifyNoSearchResults(this.searchKeyword);
});

Then('the target user should log in successfully', async function () {
  await this.targetLoginPageObject.verifyLoginSuccessForRole(userOverviewData.targetUser.role);
  await this.targetLoginContext.close();
  await this.context.close();
});

const { Given, When, Then } = require('@cucumber/cucumber');
const { resolveDynamicData } = require('../utils/dataGenerator');

Given('the create account email test is skipped', async function () {
  return 'skipped';
});

When('the admin opens the Add Account dialog', async function () {
  await this.userPage.openAddAccountDialog();
  await this.userPage.verifyAddAccountDialogDisplayed();
});

When('the admin enters account information', async function (dataTable) {
  const account = resolveDynamicData(dataTable.hashes()[0]);
  this.createdAccount = account;
  await this.userPage.fillAddAccountForm(account);
});

When('the admin leaves all Add Account fields empty', async function () {
  this.createdAccount = {
    firstName: '',
    middleName: '',
    lastName: '',
    email: '',
    role: '',
    branch: '',
  };
});

When('the admin submits the Add Account form', async function () {
  await this.userPage.submitAddAccountForm();
});

When('the admin confirms creating the account', async function () {
  await this.userPage.confirmCreateAccount();
});

When('the admin cancels the Add Account form', async function () {
  await this.userPage.cancelAddAccountForm();
});

Then('the account should be created successfully', async function () {
  await this.userPage.verifyCreateUserSuccessMessage();
});

Then('the created account should be displayed in the user list', async function () {
  await this.userPage.verifyCreatedAccountDisplayed(this.createdAccount);
});

Then('the Add Account form should show validation messages', async function (dataTable) {
  const messages = dataTable.hashes().map((row) => row.message);
  await this.userPage.verifyValidationMessages(messages);
});

Then('the create account confirmation should not be displayed', async function () {
  await this.userPage.verifyCreateConfirmationNotDisplayed();
});

Then('the system should display a create account error message containing {string}', async function (message) {
  await this.userPage.verifyCreateUserErrorMessageContains(message);
});

Then('the Add Account dialog should be closed', async function () {
  await this.userPage.verifyAddAccountDialogClosed();
});

Then('no account should be created for the entered account', async function () {
  await this.userPage.verifyCreatedAccountNotDisplayed(this.createdAccount);
});

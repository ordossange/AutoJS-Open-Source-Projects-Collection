const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');

class UserPage extends BasePage {
  constructor(page) {
    super(page);

    this.userManagementUrl = `${env.baseUrl}/admin/user`;
    this.accountListHeading = page.getByRole('heading', { name: 'Account list' });
    this.addAccountButton = page.getByRole('button', { name: /^Account$/ });
    this.searchInput = page.getByPlaceholder('Search by name ...');

    this.addAccountHeading = page.getByRole('heading', { name: 'Create New User' });
    this.firstNameInput = page.locator('#firstName');
    this.middleNameInput = page.locator('#middleName');
    this.lastNameInput = page.locator('#lastName');
    this.emailInput = page.locator('#email');
    this.branchSelect = page.locator('select[name="branchCompany"]');
    this.roleSelect = page.locator('select[name="role"]');
    this.addAccountForm = page.locator('form').filter({ has: this.firstNameInput });
    this.submitCreateButton = this.addAccountForm.getByRole('button', { name: 'Create User' });
    this.cancelCreateButton = this.addAccountForm.getByRole('button', { name: 'Cancel' });
    this.confirmCreateButton = page.getByRole('button', { name: 'Confirm' });

    this.createSuccessToast = page.getByText('Create user successfully');
  }

  async goToUserManagementPage() {
    await this.goto(this.userManagementUrl);
  }

  async verifyUserManagementPageDisplayed() {
    await expect(this.accountListHeading).toBeVisible();
  }

  async openAddAccountDialog() {
    await this.click(this.addAccountButton);
  }

  async verifyAddAccountDialogDisplayed() {
    await expect(this.addAccountHeading).toBeVisible();
    await expect(this.firstNameInput).toBeVisible();
  }

  async fillAddAccountForm(account) {
    await this.fill(this.firstNameInput, account.firstName || '');
    await this.fill(this.middleNameInput, account.middleName || '');
    await this.fill(this.lastNameInput, account.lastName || '');
    await this.fill(this.emailInput, account.email || '');
    await this.selectBranch(account.branch);
    await this.selectRole(account.role);
  }

  async submitAddAccountForm() {
    await this.click(this.submitCreateButton);
  }

  async confirmCreateAccount() {
    await this.click(this.confirmCreateButton);
  }

  async cancelAddAccountForm() {
    await this.click(this.cancelCreateButton);
  }

  async verifyCreateUserSuccessMessage() {
    await expect(this.createSuccessToast).toBeVisible({ timeout: 10000 });
  }

  async verifyCreatedAccountDisplayed(account) {
    const fullName = this.getFullName(account);
    await this.searchUser(fullName);
    await expect(this.getUserRowByName(fullName)).toBeVisible({ timeout: 10000 });
  }

  async verifyCreatedAccountNotDisplayed(account) {
    const fullName = this.getFullName(account);
    await this.searchUser(fullName);
    await expect(this.getUserRowByName(fullName)).toHaveCount(0, { timeout: 10000 });
  }

  async verifyValidationMessages(messages) {
    for (const message of messages) {
      await expect(this.page.getByText(message, { exact: true }).first()).toBeVisible();
    }
  }

  async verifyCreateConfirmationNotDisplayed() {
    await expect(this.confirmCreateButton).toBeHidden();
  }

  async verifyCreateUserErrorMessageContains(message) {
    await expect(this.page.getByText(new RegExp(this.escapeRegExp(message), 'i')).first()).toBeVisible({ timeout: 10000 });
  }

  async verifyAddAccountDialogClosed() {
    await expect(this.firstNameInput).toBeHidden();
  }

  async searchUser(keyword) {
    await this.searchInput.waitFor({ state: 'visible' });
    await this.searchInput.fill(keyword);
    await expect(this.searchInput).toHaveValue(keyword);
  }

  async ensureUserStatus(user, expectedStatus) {
    await this.searchUser(user.fullName);
    const currentStatus = await this.getUserStatus(user);

    if (currentStatus === expectedStatus) return;

    const action = expectedStatus === 'Active' ? 'Activate' : 'Deactivate';
    await this.openUserStatusConfirmation(user, action);
    await this.confirmUserStatusChange(action);
    await this.verifyUserStatus(user, expectedStatus);
  }

  async openUserStatusConfirmation(user, action) {
    await this.searchUser(user.fullName);
    const row = this.getUserRowByName(user.fullName);
    await expect(row).toBeVisible({ timeout: 10000 });
    await this.click(row.getByRole('button', { name: action }));
    await expect(this.page.getByRole('heading', { name: `${action} User` })).toBeVisible();
  }

  async confirmUserStatusChange(action) {
    await this.click(this.page.getByRole('button', { name: `${action} User` }));
    await expect(this.page.getByText('User status changed successfully').first()).toBeVisible({
      timeout: 10000,
    });
  }

  async cancelUserStatusChange() {
    await this.click(this.page.getByRole('button', { name: 'Cancel' }));
    await expect(this.page.getByRole('heading', { name: /^(Activate|Deactivate) User$/ })).toBeHidden();
  }

  async verifyUserStatus(user, expectedStatus) {
    await this.searchUser(user.fullName);
    const row = this.getUserRowByName(user.fullName);
    await expect(row).toBeVisible({ timeout: 10000 });
    await expect(this.getUserStatusCell(user)).toHaveText(expectedStatus, { timeout: 10000 });
  }

  async getUserStatus(user) {
    await expect(this.getUserRowByName(user.fullName)).toBeVisible({ timeout: 10000 });
    return (await this.getUserStatusCell(user).innerText()).trim();
  }

  async verifySearchResultsMatchKeyword(keyword) {
    await this.searchUser(keyword);
    await expect
      .poll(async () => {
        const rows = await this.getVisibleDataRowsText();
        return rows.length > 0 && rows.every((rowText) => rowText.toLowerCase().includes(keyword.toLowerCase()));
      }, { timeout: 10000 })
      .toBe(true);
  }

  async verifyNoSearchResults(keyword) {
    await this.searchUser(keyword);
    await expect(this.getDataRows()).toHaveCount(0, { timeout: 10000 });
  }

  getDataRows() {
    return this.page.locator('tbody tr').filter({ has: this.page.getByRole('button') });
  }

  async getVisibleDataRowsText() {
    const rows = this.getDataRows();
    await rows.first().waitFor({ state: 'visible', timeout: 10000 });

    const count = await rows.count();
    const rowTexts = [];

    for (let i = 0; i < count; i += 1) {
      const text = (await rows.nth(i).innerText()).replace(/\s+/g, ' ').trim();
      if (text) rowTexts.push(text);
    }

    return rowTexts;
  }

  getUserStatusCell(user) {
    return this.getUserRowByName(user.fullName).locator('td').nth(2);
  }

  getUserRowByName(fullName) {
    return this.page.getByRole('row', { name: new RegExp(this.escapeRegExp(fullName), 'i') });
  }

  getFullName(account) {
    return [account.firstName, account.middleName, account.lastName]
      .filter((part) => part && part.trim())
      .join(' ');
  }

  async selectBranch(branch) {
    const value = this.branchValue(branch);
    await this.branchSelect.selectOption(value);
  }

  async selectRole(role) {
    const value = this.roleValue(role);
    await this.roleSelect.selectOption(value);
  }

  branchValue(branch) {
    const branchMap = {
      '71 Quang Trung Da Nang': 'QUANG_TRUNG_DA_NANG',
      '7 Phan Chau Trinh Da Nang': 'PHAN_CHAU_TRINH_DA_NANG',
      'Ho Chi Minh': 'HO_CHI_MINH',
      HCM: 'HO_CHI_MINH',
      DN: 'QUANG_TRUNG_DA_NANG',
      blank: '',
      '': '',
    };

    return branchMap[branch] ?? branch;
  }

  roleValue(role) {
    const roleMap = {
      Admin: 'ADMIN',
      Teacher: 'TEACHER',
      Student: 'STUDENT',
      blank: '',
      '': '',
    };

    return roleMap[role] ?? role;
  }

  escapeRegExp(value) {
    return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
  }
}

module.exports = UserPage;

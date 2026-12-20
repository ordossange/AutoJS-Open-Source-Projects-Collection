const { Given, When, Then } = require('@cucumber/cucumber');
const { expect } = require('@playwright/test');
const ArticlePage = require('../pages/ArticlePage');
const LoginPage = require('../pages/LoginPage');
const users = require('../test-data/users.json');
const articleData = require('../test-data/articleData.json');
const { resolveDynamicValue, alphaString } = require('../utils/dataGenerator');

Given('the {string} user is logged in', async function (role) {
  const user = users[role];
  if (!user) {
    throw new Error(`Missing user credentials for role: ${role}`);
  }

  this.currentRole = role;
  await this.loginPage.openLoginPage();
  await this.loginPage.enterEmail(user.email);
  await this.loginPage.enterPassword(user.password);
  await this.loginPage.clickLoginButton();
  await this.page.waitForLoadState('networkidle');
});

Given('the user is on the configured article detail page', async function () {
  this.articlePage = new ArticlePage(this.page);
  await this.articlePage.goToArticleDetail(articleData.targetArticle, this.currentRole);
  await this.articlePage.verifyArticleDetailDisplayed();
});

Given('the comment section is displayed', async function () {
  await this.articlePage.verifyCommentSectionDisplayed();
});

When('the user enters a comment with content {string}', async function (content) {
  this.commentContent = resolveDynamicValue(content);
  await this.articlePage.enterComment(this.commentContent);
});

When('the user enters a comment with {int} characters', async function (length) {
  this.commentContent = alphaString(length);
  await this.articlePage.enterComment(this.commentContent);
});

When('the user enters a whitespace-only comment', async function () {
  this.commentContent = '          ';
  await this.articlePage.enterComment(this.commentContent);
});

When('the user leaves the comment content empty', async function () {
  this.commentContent = '';
  await this.articlePage.clearCommentInput();
});

Given('the user has posted a comment with content {string}', async function (content) {
  this.originalCommentContent = resolveDynamicValue(content);
  await this.articlePage.createComment(this.originalCommentContent);
});

When('the user posts the comment', async function () {
  await this.articlePage.postComment();
});

When('the user edits the comment to {string}', async function (content) {
  this.updatedCommentContent = resolveDynamicValue(content);
  await this.articlePage.editComment(this.originalCommentContent, this.updatedCommentContent);
});

When('the user opens the editor for the posted comment', async function () {
  await this.articlePage.openCommentEditor(this.originalCommentContent);
});

When('the user enters an edited comment with {int} characters', async function (length) {
  this.updatedCommentContent = alphaString(length);
  await this.articlePage.enterEditedComment(this.updatedCommentContent);
});

When('the user clears the edited comment content', async function () {
  this.updatedCommentContent = '';
  await this.articlePage.clearEditedComment();
});

When('the user enters a whitespace-only edited comment', async function () {
  this.updatedCommentContent = '          ';
  await this.articlePage.enterEditedComment(this.updatedCommentContent);
});

When('the user enters edited comment content {string}', async function (content) {
  this.updatedCommentContent = resolveDynamicValue(content);
  await this.articlePage.enterEditedComment(this.updatedCommentContent);
});

When('the user cancels editing the comment', async function () {
  await this.articlePage.cancelCommentEdit();
});

When('the user requests to delete the posted comment', async function () {
  await this.articlePage.openDeleteCommentDialog(this.originalCommentContent);
});

When('the user confirms deleting the comment', async function () {
  await this.articlePage.confirmDeleteComment();
});

When('the user cancels deleting the comment', async function () {
  await this.articlePage.cancelDeleteComment();
});

Given(
  'the following users are ready to comment on the configured article',
  { timeout: 60000 },
  async function (dataTable) {
    const roles = dataTable.hashes().map((row) => row.role);
    this.parallelCommenters = [];

    for (const role of roles) {
      const user = users[role];
      if (!user) {
        throw new Error(`Missing user credentials for role: ${role}`);
      }

      const context = await this.browser.newContext();
      const page = await context.newPage();
      const loginPage = new LoginPage(page);
      const articlePage = new ArticlePage(page);

      await loginPage.openLoginPage();
      await loginPage.enterEmail(user.email);
      await loginPage.enterPassword(user.password);
      await loginPage.clickLoginButton();
      await page.waitForLoadState('networkidle');
      await articlePage.goToArticleDetail(articleData.targetArticle, role);
      await articlePage.verifyArticleDetailDisplayed();

      this.parallelCommenters.push({ role, context, articlePage });
    }
  }
);

When('the users post unique comments in parallel', { timeout: 60000 }, async function () {
  this.parallelComments = this.parallelCommenters.map(({ role }) => ({
    role,
    content: resolveDynamicValue(`Parallel ${role} comment {unique}`),
  }));

  await Promise.all(
    this.parallelCommenters.map(async ({ role, articlePage }) => {
      const comment = this.parallelComments.find((item) => item.role === role);
      await articlePage.createComment(comment.content);
    })
  );
});

Then('the comment should be posted successfully', async function () {
  await this.articlePage.verifyPostedComment(this.commentContent);
});

Then('the comment input should contain {int} characters', async function (expectedLength) {
  await this.articlePage.verifyCommentInputLength(expectedLength);
});

Then('the edited comment input should contain {int} characters', async function (expectedLength) {
  await this.articlePage.verifyEditedCommentInputLength(expectedLength);
});

Then('the comment should be updated successfully', async function () {
  await this.articlePage.verifyCommentUpdated(this.originalCommentContent, this.updatedCommentContent);
});

Then('the Save Comment button should be disabled', async function () {
  await this.articlePage.verifySaveCommentButtonDisabled();
});

Then('the original comment should remain unchanged', async function () {
  await this.articlePage.verifyOriginalCommentRemains(this.originalCommentContent);
});

Then('the unsaved edited comment should not be displayed', async function () {
  await this.articlePage.verifyCommentNotDisplayed(this.updatedCommentContent);
});

Then('the comment should be deleted successfully', async function () {
  await this.articlePage.verifyCommentDeleted(this.originalCommentContent);
});

Then('all parallel comments should be displayed on the article', { timeout: 60000 }, async function () {
  for (const { articlePage } of this.parallelCommenters) {
    await articlePage.reloadArticleDetail();
    for (const comment of this.parallelComments) {
      await articlePage.verifyCommentDisplayed(comment.content);
    }
  }
});

Then('the Post Comment button should be disabled', async function () {
  await this.articlePage.verifyPostCommentButtonDisabled();
});

Then('no comment should be submitted', async function () {
  const value = await this.articlePage.getCommentInputValue();
  expect(value).toBe(this.commentContent);
  await this.articlePage.verifyNoCommentSubmitted(this.commentContent);
});

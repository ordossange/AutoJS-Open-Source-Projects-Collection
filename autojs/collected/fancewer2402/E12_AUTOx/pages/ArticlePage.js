const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');

class ArticlePage extends BasePage {
  constructor(page) {
    super(page);

    this.commentInput = page.getByPlaceholder('Share your thoughts...');
    this.postCommentButton = page.getByRole('button', { name: 'Post Comment' });
    this.commentsCountText = page.getByText(/^Showing \(\d+\) comments$/);
    this.editCommentInput = page.getByPlaceholder('Write your comment...');
  }

  async goToArticleDetail(article, role = 'student') {
    if (!article || !article.id) {
      throw new Error('Missing target article id in test-data/articleData.json');
    }

    const rolePath = this.articleDetailPath(role, article.id);
    await this.goto(`${env.baseUrl}${rolePath}`);
  }

  async verifyArticleDetailDisplayed() {
    await this.page.waitForLoadState('networkidle');
    await expect(this.commentInput).toBeVisible({ timeout: 10000 });
  }

  async reloadArticleDetail() {
    await this.page.reload({ waitUntil: 'networkidle' });
    await this.verifyArticleDetailDisplayed();
  }

  async verifyCommentSectionDisplayed() {
    await expect(this.commentInput).toBeVisible();
    await expect(this.commentsCountText).toBeVisible();
  }

  async enterComment(content) {
    await this.fill(this.commentInput, content);
  }

  async clearCommentInput() {
    await this.commentInput.waitFor({ state: 'visible' });
    await this.commentInput.fill('');
  }

  async postComment() {
    await this.click(this.postCommentButton);
  }

  async createComment(content) {
    await this.enterComment(content);
    await this.postComment();
    await this.verifyPostedComment(content);
  }

  async verifyPostedComment(content) {
    await expect(this.getCommentByText(content)).toBeVisible({ timeout: 10000 });
    await expect(this.commentInput).toHaveValue('');
  }

  async verifyCommentInputLength(expectedLength) {
    await expect(this.commentInput).toHaveValue(new RegExp(`^.{${expectedLength}}$`, 's'));
  }

  async openCommentEditor(content) {
    const commentCard = this.getCommentCardByText(content);
    await expect(commentCard).toBeVisible({ timeout: 10000 });
    await this.click(commentCard.getByRole('button', { name: 'Comment options' }));
    await this.click(this.page.getByRole('button', { name: 'Edit' }));
    await expect(this.editCommentInput).toBeVisible();
  }

  async editComment(originalContent, updatedContent) {
    await this.openCommentEditor(originalContent);
    await this.fill(this.editCommentInput, updatedContent);
    await this.click(this.page.getByRole('button', { name: 'Save' }));
  }

  async enterEditedComment(updatedContent) {
    await this.fill(this.editCommentInput, updatedContent);
  }

  async clearEditedComment() {
    await this.editCommentInput.waitFor({ state: 'visible' });
    await this.editCommentInput.fill('');
  }

  async cancelCommentEdit() {
    await this.click(this.page.getByRole('button', { name: 'Cancel' }));
  }

  async openDeleteCommentDialog(content) {
    const commentCard = this.getCommentCardByText(content);
    await expect(commentCard).toBeVisible({ timeout: 10000 });
    await this.click(commentCard.getByRole('button', { name: 'Comment options' }));
    await this.click(this.page.getByRole('button', { name: 'Delete' }));
    await expect(this.page.getByRole('heading', { name: 'Delete Comment' })).toBeVisible();
  }

  async confirmDeleteComment() {
    await this.click(this.page.getByRole('button', { name: 'Delete' }));
  }

  async cancelDeleteComment() {
    await this.click(this.page.getByRole('button', { name: 'Cancel' }));
    await expect(this.page.getByRole('heading', { name: 'Delete Comment' })).toBeHidden();
  }

  async verifyEditedCommentInputLength(expectedLength) {
    await expect(this.editCommentInput).toHaveValue(new RegExp(`^.{${expectedLength}}$`, 's'));
  }

  async verifyCommentUpdated(originalContent, updatedContent) {
    await expect(this.getCommentByText(updatedContent)).toBeVisible({ timeout: 10000 });
    await expect(this.getCommentByText(originalContent)).toHaveCount(0);
  }

  async verifySaveCommentButtonDisabled() {
    await expect(this.page.getByRole('button', { name: 'Save' })).toBeDisabled();
  }

  async verifyCommentDisplayed(content) {
    await expect(this.getCommentByText(content)).toBeVisible({ timeout: 10000 });
  }

  async verifyOriginalCommentRemains(content) {
    if (await this.editCommentInput.isVisible()) {
      await this.cancelCommentEdit();
    }

    await this.verifyCommentDisplayed(content);
  }

  async verifyCommentNotDisplayed(content) {
    await expect(this.getCommentByText(content)).toHaveCount(0);
  }

  async verifyCommentDeleted(content) {
    await expect(this.getCommentByText(content)).toHaveCount(0, { timeout: 10000 });
  }

  async verifyPostCommentButtonDisabled() {
    await expect(this.postCommentButton).toBeDisabled();
  }

  async verifyNoCommentSubmitted(content) {
    if (content && content.trim()) {
      await expect(this.getCommentByText(content)).toHaveCount(0);
    }
  }

  async getCommentInputValue() {
    return this.commentInput.inputValue();
  }

  getCommentByText(content) {
    return this.page.getByText(content, { exact: true });
  }

  getCommentCardByText(content) {
    return this.page
      .locator('div.bg-white.rounded-lg.border.border-gray-200.shadow-sm')
      .filter({ has: this.getCommentByText(content) })
      .first();
  }

  articleDetailPath(role, articleId) {
    const paths = {
      admin: `/admin/article/${articleId}`,
      teacher: `/teacher/article/${articleId}`,
      student: `/student/article/${articleId}`,
    };

    const path = paths[String(role).toLowerCase()];
    if (!path) {
      throw new Error(`Unsupported article role: ${role}`);
    }

    return path;
  }
}

module.exports = ArticlePage;

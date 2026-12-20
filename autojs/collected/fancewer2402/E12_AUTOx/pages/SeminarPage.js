const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');

class SeminarPage extends BasePage {
  constructor(page) {
    super(page);

    this.teacherSeminarOverviewUrl = `${env.baseUrl}/teacher/seminar`;
    this.teacherSeminarDetailUrl = `${env.baseUrl}/teacher/seminar`;
    this.apiBaseUrl = env.apiBaseUrl || 'http://localhost:8080/api';
    this.seminarListHeading = page.getByText('Seminar list', { exact: true });
    this.searchInput = page.getByPlaceholder("Search by seminar's title ...");
    this.attendeesModalTitle = page.getByText(/^Seminar title:/);
    this.noAttendeesText = page.getByText('No attendees yet.', { exact: true });
  }

  async goToTeacherSeminarOverview() {
    await this.goto(this.teacherSeminarOverviewUrl);
    await this.verifySeminarOverviewDisplayed();
  }

  async verifySeminarOverviewDisplayed() {
    await this.page.waitForLoadState('networkidle');
    await expect(this.seminarListHeading).toBeVisible({ timeout: 10000 });
    await expect(this.searchInput).toBeVisible({ timeout: 10000 });
  }

  async searchSeminar(keyword) {
    await this.searchInput.waitFor({ state: 'visible' });
    await this.searchInput.fill(keyword);
    await expect(this.searchInput).toHaveValue(keyword);
    await this.page.waitForTimeout(700);
  }

  async verifySearchResultsMatchKeyword(keyword) {
    await this.searchSeminar(keyword);
    await expect
      .poll(async () => {
        const rows = await this.getVisibleSeminarRowsText();
        return rows.length > 0 && rows.every((rowText) => rowText.toLowerCase().includes(keyword.toLowerCase()));
      }, { timeout: 10000 })
      .toBe(true);
  }

  async verifyNoSearchResults(keyword) {
    await this.searchSeminar(keyword);
    await expect(this.getSeminarRows()).toHaveCount(0, { timeout: 10000 });
  }

  async openAttendeesForConfiguredSeminar(seminar) {
    const targetSeminar = await this.resolveTargetSeminar(seminar);
    await this.searchSeminar(targetSeminar.title || targetSeminar.keyword);

    const row = this.getTargetSeminarRow(targetSeminar);
    await expect(row).toBeVisible({ timeout: 10000 });

    this.lastOverviewAttendeeCount = await this.getAttendeeCountFromRow(row);
    if (this.lastOverviewAttendeeCount === 0) {
      throw new Error('The configured seminar has 0 attendees, so the attendees modal cannot be opened from the overview.');
    }

    await this.click(this.getAttendeeCountButton(row));
    await expect(this.attendeesModalTitle).toBeVisible({ timeout: 10000 });
  }

  async recordConfiguredSeminarAttendeeCount(seminar) {
    this.lastOverviewAttendeeCount = await this.getConfiguredSeminarAttendeeCount(seminar);
  }

  async createJoinableSeminar(seminarConfig, recipientEmail) {
    const token = await this.page.evaluate(() => localStorage.getItem('authToken'));
    if (!token) {
      throw new Error('Cannot create seminar because teacher auth token was not found in localStorage.');
    }

    const timestamp = Date.now();
    const scheduledTime = new Date(timestamp + 7 * 24 * 60 * 60 * 1000).toISOString();
    const title = `${seminarConfig.titlePrefix} ${timestamp}`;

    const response = await this.page.request.post(`${this.apiBaseUrl}/seminars`, {
      headers: {
        Authorization: `Bearer ${token}`,
      },
      multipart: {
        title,
        description: seminarConfig.description,
        scheduledTime,
        room: seminarConfig.room,
        category: seminarConfig.category,
        recipients: recipientEmail,
      },
    });

    if (!response.ok()) {
      throw new Error(`Failed to create joinable seminar. Status: ${response.status()}. Body: ${await response.text()}`);
    }

    const body = await response.json();
    this.createdJoinableSeminar = {
      ...seminarConfig,
      id: body.result.id,
      title: body.result.title,
      keyword: body.result.title,
    };

    return this.createdJoinableSeminar;
  }

  async getConfiguredSeminarAttendeeCount(seminar) {
    const targetSeminar = await this.resolveTargetSeminar(seminar);
    await this.searchSeminar(targetSeminar.title || targetSeminar.keyword);

    const row = this.getTargetSeminarRow(targetSeminar);
    await expect(row).toBeVisible({ timeout: 10000 });
    return this.getAttendeeCountFromRow(row);
  }

  async refreshSeminarOverview() {
    await this.page.reload({ waitUntil: 'networkidle' });
    await this.verifySeminarOverviewDisplayed();
  }

  async verifyAttendeeCountIncreasedByOne(seminar) {
    const currentCount = await this.getConfiguredSeminarAttendeeCount(seminar);
    expect(currentCount).toBe(this.lastOverviewAttendeeCount + 1);
  }

  async verifyConfiguredSeminarStatus(seminar, expectedStatus) {
    const targetSeminar = await this.resolveTargetSeminar(seminar);
    await this.searchSeminar(targetSeminar.title || targetSeminar.keyword);

    const row = this.getTargetSeminarRow(targetSeminar);
    await expect(row).toBeVisible({ timeout: 10000 });
    await expect(this.getStatusCell(row)).toHaveText(expectedStatus, { timeout: 10000 });
  }

  async resolveTargetSeminar(seminar) {
    if (seminar.title) return seminar;

    if (this.resolvedTargetSeminar?.id === seminar.id) {
      return this.resolvedTargetSeminar;
    }

    if (!seminar.id) {
      return seminar;
    }

    await this.goto(`${this.teacherSeminarDetailUrl}/${seminar.id}`);
    await this.page.waitForLoadState('networkidle');
    const title = (await this.page.locator('h2').first().innerText()).trim();
    await this.goToTeacherSeminarOverview();

    this.resolvedTargetSeminar = {
      ...seminar,
      title,
    };

    return this.resolvedTargetSeminar;
  }

  async verifyAttendeeCountMatchesList() {
    const expectedCount = this.lastOverviewAttendeeCount;
    await expect(this.page.getByText(new RegExp(`Having \\(${expectedCount}\\) attendees`))).toBeVisible({
      timeout: 10000,
    });

    const attendeeItems = this.getAttendeeItems();
    await expect(attendeeItems).toHaveCount(expectedCount, { timeout: 10000 });
  }

  async verifyAttendeeListDisplayed() {
    const attendeeItems = this.getAttendeeItems();
    await expect(attendeeItems.first()).toBeVisible({ timeout: 10000 });

    const count = await attendeeItems.count();
    expect(count).toBeGreaterThan(0);
  }

  async verifyAttendeeListIncludesEmail(email) {
    await expect(this.page.getByText(email, { exact: true })).toBeVisible({ timeout: 10000 });
  }

  async goToStudentSeminarDetail(seminar) {
    if (!seminar.id) {
      throw new Error('Missing seminar id in test-data/seminarOverviewData.json');
    }

    await this.goto(`${env.baseUrl}/student/seminar/${seminar.id}`);
    await this.page.waitForLoadState('networkidle');
    await expect(this.page.locator('h2').first()).toBeVisible({ timeout: 10000 });
  }

  async joinSeminarIfNeeded() {
    const joinedButton = this.page.getByRole('button', { name: 'Joined' });
    if (await joinedButton.isVisible()) {
      return false;
    }

    const joinButton = this.page.getByRole('button', { name: 'Join Seminar' });
    await expect(joinButton).toBeVisible({ timeout: 10000 });
    await this.click(joinButton);
    await expect(this.page.getByRole('button', { name: 'Joined' })).toBeVisible({ timeout: 10000 });
    return true;
  }

  getTargetSeminarRow(seminar) {
    if (seminar.title) {
      return this.getSeminarRows().filter({ hasText: seminar.title }).first();
    }

    return this.getSeminarRows().first();
  }

  getSeminarRows() {
    return this.page.locator('tbody tr').filter({ has: this.page.locator('td:not([colspan])') });
  }

  async getVisibleSeminarRowsText() {
    const rows = this.getSeminarRows();
    await rows.first().waitFor({ state: 'visible', timeout: 10000 });

    const count = await rows.count();
    const rowTexts = [];

    for (let i = 0; i < count; i += 1) {
      const text = (await rows.nth(i).innerText()).replace(/\s+/g, ' ').trim();
      if (text) rowTexts.push(text);
    }

    return rowTexts;
  }

  getAttendeeCountCell(row) {
    return row.locator('td').nth(3);
  }

  getAttendeeCountButton(row) {
    return this.getAttendeeCountCell(row).locator('div').first();
  }

  async getAttendeeCountFromRow(row) {
    const text = (await this.getAttendeeCountCell(row).innerText()).trim();
    const count = Number.parseInt(text, 10);

    if (Number.isNaN(count)) {
      throw new Error(`Unable to read attendee count from seminar row. Cell text: "${text}"`);
    }

    return count;
  }

  getStatusCell(row) {
    return row.locator('td').nth(4);
  }

  getAttendeeItems() {
    return this.page.locator('div.fixed ul li').filter({ hasNotText: 'No attendees yet.' });
  }
}

module.exports = SeminarPage;

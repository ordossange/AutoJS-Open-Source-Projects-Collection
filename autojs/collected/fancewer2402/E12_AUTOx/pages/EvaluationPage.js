const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');
const articleData = require('../test-data/articleData.json');

class EvaluationPage extends BasePage {
  constructor(page) {
    super(page);

    this.studentEvaluationUrl = `${env.baseUrl}/teacher/student`;
    this.apiBaseUrl = env.apiBaseUrl || 'http://localhost:8080/api';

    this.pageTitle = page.getByRole('heading', { name: 'Student list' });
    this.yearInput = page.getByPlaceholder('Enter year...');
    this.nameSearchInput = page.getByPlaceholder('Search by name ...');
  }

  async goToStudentEvaluationList() {
    await this.goto(this.studentEvaluationUrl);
    await this.verifyStudentEvaluationListDisplayed();
  }

  async verifyStudentEvaluationListDisplayed() {
    await this.page.waitForLoadState('networkidle');
    await expect(this.pageTitle).toBeVisible({ timeout: 10000 });
    await expect(this.yearInput).toBeVisible({ timeout: 10000 });
    await expect(this.nameSearchInput).toBeVisible({ timeout: 10000 });
  }

  async setYear(year) {
    await this.yearInput.fill(String(year));
    await expect(this.page.getByText(`Year: ${year}`, { exact: true })).toBeVisible({ timeout: 10000 });
    await this.waitForListToSettle();
  }

  async searchByName(keyword) {
    await this.nameSearchInput.fill(keyword);
    await expect(this.nameSearchInput).toHaveValue(keyword);
    await this.waitForListToSettle();
  }

  async clearNameSearch() {
    await this.searchByName('');
  }

  async waitForListToSettle() {
    await this.page.waitForTimeout(1600);
    await this.page.waitForLoadState('networkidle').catch(() => {});
  }

  getDataRows() {
    return this.page.locator('tbody tr').filter({ has: this.page.locator('td:not([colspan])') });
  }

  getStudentRowByName(fullName) {
    return this.getDataRows().filter({ hasText: fullName }).first();
  }

  getCells(row) {
    return row.locator('td');
  }

  getSeminarCountCell(row) {
    return this.getCells(row).nth(1);
  }

  getRecordingCountCell(row) {
    return this.getCells(row).nth(2);
  }

  getRecordingTimeCell(row) {
    return this.getCells(row).nth(3);
  }

  getScoreCell(row) {
    return this.getCells(row).nth(4);
  }

  async verifyTargetStudentDisplayed(fullName) {
    await expect(this.getStudentRowByName(fullName)).toBeVisible({ timeout: 10000 });
  }

  async verifyStudentsNotDisplayed(students) {
    for (const student of students) {
      await expect(this.getStudentRowByName(student.fullName)).toHaveCount(0, { timeout: 10000 });
    }
  }

  async verifySearchDoesNotUseNonNameColumns(keyword) {
    const overview = await this.fetchStudentOverview({ year: 2026, search: keyword });
    const rows = this.getDataRows();
    await expect
      .poll(async () => rows.count(), { timeout: 10000 })
      .toBe(Math.min(overview.content.length, 10));

    const rowCount = await rows.count();

    for (let index = 0; index < rowCount; index += 1) {
      const fullName = (await this.getCells(rows.nth(index)).nth(0).innerText()).trim().toLowerCase();
      expect(fullName).toContain(keyword.toLowerCase());
    }
  }

  async verifyYearDataMatchesApi(year) {
    const overview = await this.fetchStudentOverview({ year, search: '' });
    const rows = this.getDataRows();

    if (overview.totalElements === 0) {
      await expect(this.page.getByText(new RegExp(`No students found for ${year}`))).toBeVisible({ timeout: 10000 });
      return;
    }

    await expect(rows.first()).toBeVisible({ timeout: 10000 });
    const visibleCount = await rows.count();
    expect(visibleCount).toBe(Math.min(overview.content.length, 10));
  }

  async verifyUiMetricMatchesApi({ fullName, year, metric }) {
    const apiStudent = await this.getStudentOverviewByFullName({ fullName, year });
    await this.searchByName(fullName);

    const row = this.getStudentRowByName(apiStudent.fullName);
    await expect(row).toBeVisible({ timeout: 10000 });

    const uiValue = await this.getMetricFromRow(row, metric);
    const apiValue = this.getMetricFromApiStudent(apiStudent, metric);
    expect(uiValue).toBe(apiValue);
  }

  async recordMetric({ fullName, year, metric }) {
    const apiStudent = await this.getStudentOverviewByFullName({ fullName, year });
    this.recordedStudent = apiStudent;
    this.recordedMetric = metric;
    this.recordedMetricValue = this.getMetricFromApiStudent(apiStudent, metric);
  }

  async verifyMetricIncreasedByOne({ fullName, year, metric }) {
    const current = await this.waitForApiMetricChange({
      fullName,
      year,
      metric,
      predicate: (value) => value === this.recordedMetricValue + 1,
    });

    expect(current).toBe(this.recordedMetricValue + 1);
    await this.searchByName(fullName);
    await expect(this.getStudentRowByName(fullName)).toBeVisible({ timeout: 10000 });
  }

  async verifyMetricDecreasedByOne({ fullName, year, metric }) {
    const current = await this.waitForApiMetricChange({
      fullName,
      year,
      metric,
      predicate: (value) => value === this.recordedMetricValue - 1,
    });

    expect(current).toBe(this.recordedMetricValue - 1);
    await this.searchByName(fullName);
    await expect(this.getStudentRowByName(fullName)).toBeVisible({ timeout: 10000 });
  }

  async verifyTimeIncreased({ fullName, year }) {
    const current = await this.waitForApiMetricChange({
      fullName,
      year,
      metric: 'recordingTime',
      predicate: (value) => this.timeToMinutes(value) > this.timeToMinutes(this.recordedMetricValue),
      timeoutMs: 45000,
    });

    expect(this.timeToMinutes(current)).toBeGreaterThan(this.timeToMinutes(this.recordedMetricValue));
  }

  async verifyTimeDecreased({ fullName, year }) {
    const current = await this.waitForApiMetricChange({
      fullName,
      year,
      metric: 'recordingTime',
      predicate: (value) => this.timeToMinutes(value) < this.timeToMinutes(this.recordedMetricValue),
      timeoutMs: 45000,
    });

    expect(this.timeToMinutes(current)).toBeLessThan(this.timeToMinutes(this.recordedMetricValue));
  }

  async openStudentWithScore(year) {
    const overview = await this.fetchStudentOverview({ year, search: '' });
    const student = overview.content.find((item) => item.score !== null && item.score !== undefined && item.score > 0);
    if (!student) {
      throw new Error(`No student with score was found for year ${year}.`);
    }

    this.scoredStudent = student;
    await this.searchByName(student.fullName);
    await expect(this.getStudentRowByName(student.fullName)).toBeVisible({ timeout: 10000 });
  }

  async verifyScoreDisplayedWithTwoDecimals() {
    const row = this.getStudentRowByName(this.scoredStudent.fullName);
    const scoreText = (await this.getScoreCell(row).innerText()).trim();
    expect(scoreText).toMatch(/^\d+\.\d{2}$/);
  }

  async getTargetStudentUserId({ fullName, year }) {
    const student = await this.getStudentOverviewByFullName({ fullName, year });
    return student.userId;
  }

  async fetchStudentOverview({ year, search = '', page = 0, size = 10 }) {
    const token = await this.getAuthToken();
    const params = new URLSearchParams({
      year: String(year),
      search,
      page: String(page),
      size: String(size),
    });

    const response = await this.page.request.get(`${this.apiBaseUrl}/statistics/overview?${params.toString()}`, {
      headers: { Authorization: `Bearer ${token}` },
    });

    if (!response.ok()) {
      throw new Error(`Failed to fetch student overview. Status: ${response.status()}. Body: ${await response.text()}`);
    }

    const body = await response.json();
    return body.result;
  }

  async getStudentOverviewByFullName({ fullName, year }) {
    const overview = await this.fetchStudentOverview({ year, search: fullName });
    const student = overview.content.find((item) => item.fullName === fullName || item.fullName.includes(fullName));

    if (!student) {
      throw new Error(`Student "${fullName}" was not found in overview data for year ${year}.`);
    }

    return student;
  }

  async waitForApiMetricChange({ fullName, year, metric, predicate, timeoutMs = 30000 }) {
    const startedAt = Date.now();
    let lastValue;

    while (Date.now() - startedAt < timeoutMs) {
      const student = await this.getStudentOverviewByFullName({ fullName, year });
      lastValue = this.getMetricFromApiStudent(student, metric);
      if (predicate(lastValue)) {
        return lastValue;
      }
      await this.page.waitForTimeout(2000);
    }

    throw new Error(`Metric "${metric}" did not reach expected value. Last value: ${lastValue}`);
  }

  async getMetricFromRow(row, metric) {
    if (metric === 'seminarCount') {
      return Number.parseInt((await this.getSeminarCountCell(row).innerText()).trim(), 10);
    }
    if (metric === 'recordingCount') {
      return Number.parseInt((await this.getRecordingCountCell(row).innerText()).trim(), 10);
    }
    if (metric === 'recordingTime') {
      return (await this.getRecordingTimeCell(row).innerText()).trim();
    }

    throw new Error(`Unsupported UI metric: ${metric}`);
  }

  getMetricFromApiStudent(student, metric) {
    if (metric === 'seminarCount') return student.numberOfSeminarAttended;
    if (metric === 'recordingCount') return student.numberOfRecordingRecorded;
    if (metric === 'recordingTime') return student.totalRecordedTime;
    throw new Error(`Unsupported API metric: ${metric}`);
  }

  timeToMinutes(value) {
    const [hours, minutes] = value.split(':').map((part) => Number.parseInt(part, 10));
    return hours * 60 + minutes;
  }

  async getRecordingsForArticleAndUser({ articleId = articleData.targetArticle.id, userId }) {
    const token = await this.getAuthToken();
    const response = await this.page.request.get(`${this.apiBaseUrl}/articles/${articleId}/users/${userId}/recordings`, {
      headers: { Authorization: `Bearer ${token}` },
    });

    if (!response.ok()) {
      throw new Error(`Failed to fetch recordings. Status: ${response.status()}. Body: ${await response.text()}`);
    }

    const body = await response.json();
    return body.result;
  }

  async deleteRecording(recordingId) {
    const token = await this.getAuthToken();
    const response = await this.page.request.delete(`${this.apiBaseUrl}/recordings/${recordingId}`, {
      headers: { Authorization: `Bearer ${token}` },
    });

    if (!response.ok()) {
      throw new Error(`Failed to delete recording ${recordingId}. Status: ${response.status()}. Body: ${await response.text()}`);
    }
  }

  async getAuthToken() {
    const token = await this.page.evaluate(() => localStorage.getItem('authToken'));
    if (!token) {
      throw new Error('Auth token was not found in localStorage.');
    }
    return token;
  }
}

module.exports = EvaluationPage;

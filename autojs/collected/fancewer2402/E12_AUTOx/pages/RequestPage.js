const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');

class RequestPage extends BasePage {
  constructor(page) {
    super(page);

    this.studentOneToOneUrl = `${env.baseUrl}/student/one-to-one`;
    this.teacherOneToOneUrl = `${env.baseUrl}/teacher/one-to-one`;
    this.pageHeading = page.getByRole('heading', { name: 'One to One list' });
    this.teacherPageHeading = page.getByRole('heading', { name: 'One-to-One list' });
    this.openCreateRequestButton = page.getByRole('button', { name: '1:1 Request' });
    this.createRequestHeading = page.getByRole('heading', { name: 'Create New One-to-One Request' });
    this.subjectInput = page.locator('#subject');
    this.teacherDropdown = page.locator('#teacherName');
    this.contentInput = page.locator('#content');
    this.submitButton = page.getByRole('button', { name: 'Submit' });
    this.cancelButton = page.getByRole('button', { name: 'Cancel', exact: true });
  }

  async goToStudentOneToOnePage() {
    await this.goto(this.studentOneToOneUrl);
    await this.verifyStudentOneToOnePageDisplayed();
  }

  async verifyStudentOneToOnePageDisplayed() {
    await this.page.waitForLoadState('networkidle');
    await expect(this.pageHeading).toBeVisible({ timeout: 10000 });
  }

  async goToTeacherOneToOnePage() {
    await this.goto(this.teacherOneToOneUrl);
    await this.verifyTeacherOneToOnePageDisplayed();
  }

  async verifyTeacherOneToOnePageDisplayed() {
    await this.page.waitForLoadState('networkidle');
    await expect(this.teacherPageHeading).toBeVisible({ timeout: 10000 });
  }

  async openCreateRequestForm() {
    await this.click(this.openCreateRequestButton);
    await this.verifyCreateRequestFormDisplayed();
  }

  async verifyCreateRequestFormDisplayed() {
    await expect(this.createRequestHeading).toBeVisible({ timeout: 10000 });
    await expect(this.subjectInput).toBeVisible({ timeout: 10000 });
  }

  async fillValidCreateRequestForm(request, teacher) {
    await this.selectTeacher(teacher.fullName);
    await this.fill(this.subjectInput, request.subject);
    await this.fill(this.contentInput, request.content);
    await this.selectTimeSlot(request.timeSlot);
  }

  async selectTeacher(fullName) {
    await this.click(this.teacherDropdown);
    await this.click(this.page.getByRole('button', { name: fullName }));
  }

  async selectTimeSlot(timeSlot) {
    const slot = this.page.getByRole('button', { name: timeSlot });
    await expect(slot).toBeVisible({ timeout: 10000 });
    await expect(slot).toBeEnabled();
    await this.click(slot);
    await expect(this.page.getByText(new RegExp(`^${this.escapeRegExp(timeSlot)}\\s+`))).toBeVisible();
  }

  async selectConfiguredTimeSlot(timeSlot) {
    await this.selectTimeSlot(timeSlot);
  }

  async verifySelectedTimeSummary(timeSlot) {
    await expect(this.page.getByText('Selected Time', { exact: true })).toBeVisible();
    await expect(this.page.getByText(new RegExp(`^${this.escapeRegExp(timeSlot)}\\s+`))).toBeVisible();
  }

  async submitCreateRequestForm() {
    await this.click(this.submitButton);
  }

  async cancelCreateRequestForm() {
    await this.click(this.cancelButton);
  }

  async verifyCreateRequestFormClosed() {
    await expect(this.createRequestHeading).toBeHidden({ timeout: 10000 });
  }

  async clickCreateRequestModalBackground() {
    await this.page.mouse.click(10, 10);
  }

  async verifyCreateRequestFormOpen() {
    await this.verifyCreateRequestFormDisplayed();
  }

  async verifyCreateRequestSuccess() {
    await expect(this.createRequestHeading).toBeHidden({ timeout: 10000 });
  }

  async verifyRequestDisplayed(request) {
    await expect(this.getRequestRowBySubject(request.subject)).toBeVisible({ timeout: 10000 });
  }

  async verifyRequestNotDisplayed(request) {
    if (!request?.subject) {
      await expect(this.createRequestHeading).toBeVisible();
      return;
    }

    await expect(this.getRequestRowBySubject(request.subject)).toHaveCount(0);
  }

  async verifyRequiredValidationMessages(messages) {
    await expect(this.page.getByText(messages.teacherRequired, { exact: true })).toBeVisible();
    await expect(this.page.getByText(messages.subjectRequired, { exact: true })).toBeVisible();
    await expect(this.page.getByText(messages.startTimeRequired, { exact: true })).toBeVisible();
  }

  async enterSubject(value) {
    await this.fill(this.subjectInput, value);
  }

  async enterContent(value) {
    await this.fill(this.contentInput, value);
  }

  async verifySubjectLength(expectedLength) {
    await expect(this.subjectInput).toHaveValue(new RegExp(`^.{${expectedLength}}$`, 's'));
  }

  async verifyContentLength(expectedLength) {
    await expect(this.contentInput).toHaveValue(new RegExp(`^.{${expectedLength}}$`, 's'));
  }

  async openTeacherDropdown() {
    await this.click(this.teacherDropdown);
  }

  async verifyTeacherOptionDisplayed(fullName) {
    await expect(this.page.getByRole('button', { name: fullName })).toBeVisible({ timeout: 10000 });
  }

  async verifyAvailableTimeSlotsUseAmPmFormat() {
    const slotTexts = await this.getAvailableTimeSlotTexts();
    expect(slotTexts.length).toBeGreaterThan(0);

    for (const slotText of slotTexts) {
      expect(slotText).toMatch(/^(9|10|11):00 AM$|^[1-5]:00 PM$/);
    }
  }

  async verifyInitialSelectedDayIsNearestAvailableFromTomorrow() {
    const expectedDate = this.getNearestAvailableDateFromTomorrow();
    const displayedDate = await this.getSelectedDateInputValue();

    expect(displayedDate).toBe(this.formatDate(expectedDate));
  }

  async verifyCurrentDayUnavailable() {
    const today = new Date();
    today.setHours(0, 0, 0, 0);

    const selectedDate = this.parseDisplayedDate(await this.getSelectedDateInputValue());
    expect(selectedDate.getTime()).toBeGreaterThan(today.getTime());
  }

  async verifyPreviousDayNavigationDisabled() {
    await expect(this.getPreviousDayButton()).toBeDisabled();
  }

  async recordSelectedAvailableDay() {
    this.recordedSelectedDate = this.parseDisplayedDate(await this.getSelectedDateInputValue());
  }

  async goToNextAvailableDay() {
    await this.click(this.getNextDayButton());
  }

  async verifySelectedDayMovedLater() {
    const selectedDate = this.parseDisplayedDate(await this.getSelectedDateInputValue());
    expect(selectedDate.getTime()).toBeGreaterThan(this.recordedSelectedDate.getTime());
    expect([0, 6]).not.toContain(selectedDate.getDay());
  }

  async moveToNextAvailableDayFromCurrent() {
    this.previousAvailableDate = this.parseDisplayedDate(await this.getSelectedDateInputValue());
    await this.goToNextAvailableDay();
    const selectedDate = this.parseDisplayedDate(await this.getSelectedDateInputValue());
    expect(selectedDate.getTime()).toBeGreaterThan(this.previousAvailableDate.getTime());
  }

  async goToPreviousAvailableDay() {
    await expect(this.getPreviousDayButton()).toBeEnabled();
    await this.click(this.getPreviousDayButton());
  }

  async verifySelectedDayReturnedToPreviousAvailableDay() {
    const selectedDate = this.parseDisplayedDate(await this.getSelectedDateInputValue());
    expect(selectedDate.getTime()).toBe(this.previousAvailableDate.getTime());
  }

  async createRequestedRequest(request, teacher) {
    await this.fillValidCreateRequestForm(request, teacher);
    await this.submitCreateRequestForm();
    await this.verifyCreateRequestSuccess();
    await this.verifyRequestDisplayed(request);
  }

  async createRequestedRequestForSlot(baseRequest, teacher, timeSlot) {
    const request = {
      ...baseRequest,
      timeSlot,
    };

    await this.createRequestedRequest(request, teacher);
    return request;
  }

  async createRequestedRequestForNextAvailableSlot(request, teacher, timeSlot) {
    await this.selectTeacher(teacher.fullName);
    await this.fill(this.subjectInput, request.subject);
    await this.fill(this.contentInput, request.content);
    await this.selectTimeSlotOnNextAvailableDate(timeSlot);
    await this.submitCreateRequestForm();
    await this.verifyCreateRequestSuccess();
    await this.verifyRequestDisplayed(request);
  }

  async selectTimeSlotOnNextAvailableDate(timeSlot, maxNextDays = 10) {
    for (let i = 0; i <= maxNextDays; i += 1) {
      const slot = this.page.getByRole('button', { name: timeSlot });
      if ((await slot.count()) > 0 && (await slot.first().isEnabled())) {
        this.availabilityDateValue = await this.getSelectedDateInputValue();
        await this.click(slot.first());
        await expect(this.page.getByText(new RegExp(`^${this.escapeRegExp(timeSlot)}\\s+`))).toBeVisible();
        return;
      }

      await this.goToNextAvailableDay();
    }

    throw new Error(`Unable to find available time slot "${timeSlot}" within ${maxNextDays} available days.`);
  }

  async openNewCreateRequestFormForTeacher(teacher) {
    await this.openCreateRequestForm();
    await this.selectTeacher(teacher.fullName);
    await this.moveToStoredAvailabilityDate();
  }

  async verifyTimeSlotAvailable(timeSlot) {
    const slot = this.page.getByRole('button', { name: timeSlot });
    await expect(slot).toBeVisible({ timeout: 10000 });
    await expect(slot).toBeEnabled();
  }

  async verifyTimeSlotUnavailable(timeSlot) {
    await expect(this.page.getByRole('button', { name: timeSlot })).toHaveCount(0, { timeout: 10000 });
  }

  async moveToStoredAvailabilityDate(maxNextDays = 10) {
    if (!this.availabilityDateValue) return;

    for (let i = 0; i <= maxNextDays; i += 1) {
      const currentDate = await this.getSelectedDateInputValue();
      if (currentDate === this.availabilityDateValue) return;

      await this.goToNextAvailableDay();
    }

    throw new Error(`Unable to return to availability date ${this.availabilityDateValue}`);
  }

  async openTeacherRequestDetail(request) {
    await this.click(this.getRequestRowBySubject(request.subject));
    await expect(this.page.getByRole('heading', { name: 'Request Detail' })).toBeVisible({ timeout: 10000 });
  }

  async acceptTeacherRequest() {
    await this.click(this.page.getByRole('button', { name: 'Accept' }));
    await expect(this.page.getByRole('heading', { name: 'Request Detail' })).toBeHidden({ timeout: 10000 });
  }

  async rejectTeacherRequest() {
    await this.click(this.page.getByRole('button', { name: 'Reject' }));
    await expect(this.page.getByRole('heading', { name: 'Request Detail' })).toBeHidden({ timeout: 10000 });
  }

  async openCreatedRequest(request) {
    await this.click(this.getRequestRowBySubject(request.subject));
    await expect(this.page.getByRole('heading', { name: 'Update One-to-One Request' })).toBeVisible({
      timeout: 10000,
    });
  }

  async openDeleteRequestConfirmation() {
    await this.click(this.page.getByRole('button', { name: 'Delete Request' }));
    await expect(this.page.getByRole('heading', { name: 'Delete Request' })).toBeVisible({
      timeout: 10000,
    });
  }

  async confirmDeleteRequest() {
    await this.click(this.page.getByRole('button', { name: 'Delete', exact: true }));
    await expect(this.page.getByRole('heading', { name: 'Delete Request' })).toBeHidden({ timeout: 10000 });
    await expect(this.page.getByRole('heading', { name: 'Update One-to-One Request' })).toBeHidden({
      timeout: 10000,
    });
  }

  async cancelDeleteRequest() {
    await this.click(this.page.getByRole('button', { name: 'Cancel', exact: true }).first());
  }

  async verifyDeleteRequestConfirmationClosed() {
    await expect(this.page.getByRole('heading', { name: 'Delete Request' })).toBeHidden({ timeout: 10000 });
    await this.cancelCreateRequestForm();
    await this.verifyCreateRequestFormClosed();
  }

  async getAvailableTimeSlotTexts() {
    const slots = this.page
      .locator('button')
      .filter({ hasText: /^(9|10|11):00 AM$|^[1-5]:00 PM$/ });

    await expect(slots.first()).toBeVisible({ timeout: 10000 });
    const count = await slots.count();
    const values = [];

    for (let i = 0; i < count; i += 1) {
      values.push((await slots.nth(i).innerText()).trim());
    }

    return values;
  }

  async getSelectedDateInputValue() {
    return this.page.locator('input[readonly]').inputValue();
  }

  getPreviousDayButton() {
    return this.page.locator('button').filter({ has: this.page.locator('svg.lucide-chevron-left') }).first();
  }

  getNextDayButton() {
    return this.page.locator('button').filter({ has: this.page.locator('svg.lucide-chevron-right') }).first();
  }

  getNearestAvailableDateFromTomorrow() {
    const date = new Date();
    date.setDate(date.getDate() + 1);
    date.setHours(0, 0, 0, 0);

    while (date.getDay() === 0 || date.getDay() === 6) {
      date.setDate(date.getDate() + 1);
    }

    return date;
  }

  formatDate(date) {
    return [
      String(date.getDate()).padStart(2, '0'),
      String(date.getMonth() + 1).padStart(2, '0'),
      date.getFullYear(),
    ].join('/');
  }

  parseDisplayedDate(value) {
    const [day, month, year] = value.split('/').map(Number);
    return new Date(year, month - 1, day);
  }

  getRequestRowBySubject(subject) {
    return this.page.getByRole('row', { name: new RegExp(this.escapeRegExp(subject), 'i') });
  }

  escapeRegExp(value) {
    return value.replace(/[.*+?^${}()|[\]\\]/g, '\\$&');
  }
}

module.exports = RequestPage;

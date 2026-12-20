const { Given, When, Then } = require('@cucumber/cucumber');
const RequestPage = require('../pages/RequestPage');
const LoginPage = require('../pages/LoginPage');
const users = require('../test-data/users.json');
const requestData = require('../test-data/requestData.json');
const { alphaString, resolveDynamicData } = require('../utils/dataGenerator');

Given('the student is logged in', async function () {
  await this.loginPage.openLoginPage();
  await this.loginPage.enterEmail(users.student.email);
  await this.loginPage.enterPassword(users.student.password);
  await this.loginPage.clickLoginButton();
  await this.loginPage.verifyLoginSuccessForRole('student');
});

Given('the student is on the one to one request page', async function () {
  this.requestPage = new RequestPage(this.page);
  await this.requestPage.goToStudentOneToOnePage();
});

Given('the student opens the Create 1 to 1 Request form', async function () {
  await this.requestPage.openCreateRequestForm();
});

When('the student fills valid 1 to 1 request information', async function () {
  this.createdRequest = resolveDynamicData(requestData.validRequest);
  await this.requestPage.fillValidCreateRequestForm(this.createdRequest, requestData.teacher);
});

When('the student submits the 1 to 1 request form', async function () {
  await this.requestPage.submitCreateRequestForm();
});

When('the student enters a subject with {int} characters', async function (length) {
  await this.requestPage.enterSubject(alphaString(length));
});

When('the student enters content with {int} characters', async function (length) {
  await this.requestPage.enterContent(alphaString(length));
});

When('the student opens the Teacher dropdown', async function () {
  await this.requestPage.openTeacherDropdown();
});

When('the student cancels the 1 to 1 request form', async function () {
  await this.requestPage.cancelCreateRequestForm();
});

When('the student clicks the Create 1 to 1 Request modal background', async function () {
  await this.requestPage.clickCreateRequestModalBackground();
});

Given('the currently selected available day is recorded', async function () {
  await this.requestPage.recordSelectedAvailableDay();
});

Given('the student has moved to the next available day', async function () {
  await this.requestPage.moveToNextAvailableDayFromCurrent();
});

Given('the student has created a requested 1 to 1 request', { timeout: 60000 }, async function () {
  this.createdRequest = resolveDynamicData(requestData.validRequest);
  await this.requestPage.createRequestedRequest(this.createdRequest, requestData.teacher);
});

Given(
  'the student has created a requested 1 to 1 request for the requested availability slot',
  { timeout: 60000 },
  async function () {
    await createRequestForAvailabilitySlot.call(this, requestData.statusAvailability.requestedSlot);
  }
);

Given(
  'the student has created a requested 1 to 1 request for the rejected availability slot',
  { timeout: 60000 },
  async function () {
    await createRequestForAvailabilitySlot.call(this, requestData.statusAvailability.rejectedSlot);
  }
);

Given(
  'the student has created a requested 1 to 1 request for the accepted availability slot',
  { timeout: 60000 },
  async function () {
    await createRequestForAvailabilitySlot.call(this, requestData.statusAvailability.acceptedSlot);
  }
);

Given(
  'the student has created a requested 1 to 1 request for the accepted then rejected availability slot',
  { timeout: 60000 },
  async function () {
    await createRequestForAvailabilitySlot.call(this, requestData.statusAvailability.acceptedThenRejectedSlot);
  }
);

Given(
  'the student has created a requested 1 to 1 request for the deleted availability slot',
  { timeout: 60000 },
  async function () {
    await createRequestForAvailabilitySlot.call(this, requestData.statusAvailability.deletedSlot);
  }
);

Given('the teacher rejects the created 1 to 1 request', { timeout: 60000 }, async function () {
  await updateRequestAsTeacher.call(this, 'reject');
});

Given('the teacher accepts the created 1 to 1 request', { timeout: 60000 }, async function () {
  await updateRequestAsTeacher.call(this, 'accept');
});

Given('the teacher accepts then rejects the created 1 to 1 request', { timeout: 120000 }, async function () {
  await updateRequestAsTeacher.call(this, 'accept');
  await updateRequestAsTeacher.call(this, 'reject');
});

When('the student selects the configured available time slot', async function () {
  await this.requestPage.selectConfiguredTimeSlot(requestData.validRequest.timeSlot);
});

When('the student goes to the next available day', async function () {
  await this.requestPage.goToNextAvailableDay();
});

When('the student goes back to the previous available day', async function () {
  await this.requestPage.goToPreviousAvailableDay();
});

When('the student opens the created requested 1 to 1 request', async function () {
  await this.requestPage.openCreatedRequest(this.createdRequest);
});

When('the student opens the delete request confirmation', async function () {
  await this.requestPage.openDeleteRequestConfirmation();
});

When('the student confirms deleting the request', async function () {
  await this.requestPage.confirmDeleteRequest();
});

When('the student cancels deleting the request', async function () {
  await this.requestPage.cancelDeleteRequest();
});

When('the student opens a new Create 1 to 1 Request form for the same teacher', async function () {
  await this.requestPage.openNewCreateRequestFormForTeacher(requestData.teacher);
});

Then('the 1 to 1 request should be created successfully', async function () {
  await this.requestPage.verifyCreateRequestSuccess();
});

Then('the created 1 to 1 request should be displayed in the request list', async function () {
  await this.requestPage.verifyRequestDisplayed(this.createdRequest);
});

Then('the created 1 to 1 request should not be displayed in the request list', async function () {
  await this.requestPage.verifyRequestNotDisplayed(this.createdRequest);
});

Then('required validation messages should be displayed for the 1 to 1 request form', async function () {
  await this.requestPage.verifyRequiredValidationMessages(requestData.validationMessages);
});

Then('the 1 to 1 request should not be created', async function () {
  await this.requestPage.verifyRequestNotDisplayed(this.createdRequest);
});

Then('the subject input should contain {int} characters', async function (expectedLength) {
  await this.requestPage.verifySubjectLength(expectedLength);
});

Then('the content input should contain {int} characters', async function (expectedLength) {
  await this.requestPage.verifyContentLength(expectedLength);
});

Then('the Teacher dropdown should display the configured teacher', async function () {
  await this.requestPage.verifyTeacherOptionDisplayed(requestData.teacher.fullName);
});

Then('the Create 1 to 1 Request form should be closed', async function () {
  await this.requestPage.verifyCreateRequestFormClosed();
});

Then('the Create 1 to 1 Request form should remain open', async function () {
  await this.requestPage.verifyCreateRequestFormOpen();
});

Then('the available start time slots should use AM or PM format', async function () {
  await this.requestPage.verifyAvailableTimeSlotsUseAmPmFormat();
});

Then('the initial selected day should be the nearest available day from tomorrow', async function () {
  await this.requestPage.verifyInitialSelectedDayIsNearestAvailableFromTomorrow();
});

Then('the selected time summary should display the configured time slot', async function () {
  await this.requestPage.verifySelectedTimeSummary(requestData.validRequest.timeSlot);
});

Then('the current day should be unavailable in the start time selector', async function () {
  await this.requestPage.verifyCurrentDayUnavailable();
});

Then('the previous day navigation should be disabled', async function () {
  await this.requestPage.verifyPreviousDayNavigationDisabled();
});

Then('the selected day should move to a later available day', async function () {
  await this.requestPage.verifySelectedDayMovedLater();
});

Then('the selected day should return to the previously available day', async function () {
  await this.requestPage.verifySelectedDayReturnedToPreviousAvailableDay();
});

Then('the delete request confirmation should be closed', async function () {
  await this.requestPage.verifyDeleteRequestConfirmationClosed();
});

Then('the requested availability slot should still be available', async function () {
  await this.requestPage.verifyTimeSlotAvailable(requestData.statusAvailability.requestedSlot);
});

Then('the rejected availability slot should still be available', async function () {
  await this.requestPage.verifyTimeSlotAvailable(requestData.statusAvailability.rejectedSlot);
});

Then('the accepted availability slot should be unavailable', async function () {
  await this.requestPage.verifyTimeSlotUnavailable(requestData.statusAvailability.acceptedSlot);
});

Then('the accepted then rejected availability slot should be available', async function () {
  await this.requestPage.verifyTimeSlotAvailable(requestData.statusAvailability.acceptedThenRejectedSlot);
});

Then('the deleted availability slot should be available', async function () {
  await this.requestPage.verifyTimeSlotAvailable(requestData.statusAvailability.deletedSlot);
});

async function createRequestForAvailabilitySlot(timeSlot) {
  this.createdRequest = resolveDynamicData({
    ...requestData.validRequest,
    timeSlot,
  });

  await this.requestPage.createRequestedRequestForNextAvailableSlot(
    this.createdRequest,
    requestData.teacher,
    timeSlot
  );
}

async function updateRequestAsTeacher(action) {
  const context = await this.browser.newContext();
  const page = await context.newPage();
  const loginPage = new LoginPage(page);
  const requestPage = new RequestPage(page);

  try {
    await loginPage.loginAs(users.teacher);
    await page.waitForLoadState('networkidle');
    await requestPage.goToTeacherOneToOnePage();
    await requestPage.openTeacherRequestDetail(this.createdRequest);

    if (action === 'accept') {
      await requestPage.acceptTeacherRequest();
    } else {
      await requestPage.rejectTeacherRequest();
    }
  } finally {
    await context.close();
  }
}

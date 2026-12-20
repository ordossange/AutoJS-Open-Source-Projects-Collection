const { Given, When, Then } = require('@cucumber/cucumber');
const SeminarPage = require('../pages/SeminarPage');
const LoginPage = require('../pages/LoginPage');
const users = require('../test-data/users.json');
const seminarOverviewData = require('../test-data/seminarOverviewData.json');

Given('the teacher is logged in', async function () {
  await this.loginPage.openLoginPage();
  await this.loginPage.enterEmail(users.teacher.email);
  await this.loginPage.enterPassword(users.teacher.password);
  await this.loginPage.clickLoginButton();
  await this.loginPage.verifyDashboardDisplayed();
});

Given('the teacher is on the seminar overview page', async function () {
  this.seminarPage = new SeminarPage(this.page);
  await this.seminarPage.goToTeacherSeminarOverview();
});

When('the teacher searches seminars with a matching keyword', async function () {
  this.searchKeyword = seminarOverviewData.search.matchedKeyword;
  await this.seminarPage.searchSeminar(this.searchKeyword);
});

When('the teacher searches seminars with a no-match keyword', async function () {
  this.searchKeyword = seminarOverviewData.search.noMatchKeyword;
  await this.seminarPage.searchSeminar(this.searchKeyword);
});

When('the teacher opens attendees for the configured seminar', async function () {
  await this.seminarPage.openAttendeesForConfiguredSeminar(seminarOverviewData.targetSeminar);
});

Given('the current attendee count for the configured seminar is recorded', async function () {
  await this.seminarPage.recordConfiguredSeminarAttendeeCount(seminarOverviewData.targetSeminar);
});

Given('a new joinable seminar exists for the configured student', { timeout: 30000 }, async function () {
  this.joinableSeminar = await this.seminarPage.createJoinableSeminar(
    seminarOverviewData.joinableSeminar,
    users.student.email
  );
});

Given('the current attendee count for the joinable seminar is recorded', async function () {
  await this.seminarPage.recordConfiguredSeminarAttendeeCount(this.joinableSeminar);
});

Given('the configured student has joined the seminar', { timeout: 60000 }, async function () {
  await joinConfiguredStudent.call(this, { allowAlreadyJoined: true });
  await this.seminarPage.refreshSeminarOverview();
});

Given('the seminar unjoin flow is not available in the current FE', function () {
  this.unjoinBlockedReason = 'The current FE only provides Join Seminar and Joined states; no unjoin action is available.';
});

When('the configured student joins the seminar', { timeout: 60000 }, async function () {
  const joinedNow = await joinConfiguredStudent.call(this, { allowAlreadyJoined: false });
  if (!joinedNow) {
    throw new Error('The configured student has already joined this seminar, so attendee count cannot increase by 1.');
  }
});

When('the configured student joins the joinable seminar', { timeout: 60000 }, async function () {
  const joinedNow = await joinConfiguredStudent.call(this, {
    seminar: this.joinableSeminar,
    allowAlreadyJoined: false,
  });
  if (!joinedNow) {
    throw new Error('The configured student has already joined the joinable seminar, so attendee count cannot increase by 1.');
  }
});

When('the teacher refreshes the seminar overview', async function () {
  await this.seminarPage.refreshSeminarOverview();
});

Then('the seminar list should display seminars matching the keyword', async function () {
  await this.seminarPage.verifySearchResultsMatchKeyword(this.searchKeyword);
});

Then('the seminar list should not display any matching seminars', async function () {
  await this.seminarPage.verifyNoSearchResults(this.searchKeyword);
});

Then('the displayed attendee count should match the attendee list', async function () {
  await this.seminarPage.verifyAttendeeCountMatchesList();
});

Then('the attendee list for the configured seminar should be displayed', async function () {
  await this.seminarPage.verifyAttendeeListDisplayed();
  await this.seminarPage.verifyAttendeeCountMatchesList();
});

Then('the attendee count should increase by 1', async function () {
  await this.seminarPage.verifyAttendeeCountIncreasedByOne(seminarOverviewData.targetSeminar);
});

Then('the joinable seminar attendee count should increase by 1', async function () {
  await this.seminarPage.verifyAttendeeCountIncreasedByOne(this.joinableSeminar);
});

Then('the attendee list should include the configured student', async function () {
  await this.seminarPage.verifyAttendeeListIncludesEmail(users.student.email);
  await this.seminarPage.verifyAttendeeCountMatchesList();
});

Then('the configured seminar status should be {string}', async function (status) {
  await this.seminarPage.verifyConfiguredSeminarStatus(seminarOverviewData.targetSeminar, status);
});

Then('the configured done seminar status should be {string}', async function (status) {
  await this.seminarPage.verifyConfiguredSeminarStatus(seminarOverviewData.doneSeminar, status);
});

Then('the Seminar Overview unjoin automation should remain blocked', function () {
  throw new Error(this.unjoinBlockedReason);
});

async function joinConfiguredStudent({ seminar = seminarOverviewData.targetSeminar, allowAlreadyJoined }) {
  const context = await this.browser.newContext();
  const page = await context.newPage();
  const loginPage = new LoginPage(page);
  const seminarPage = new SeminarPage(page);

  try {
    await loginPage.loginAs(users.student);
    await page.waitForLoadState('networkidle');
    await seminarPage.goToStudentSeminarDetail(seminar);
    const joinedNow = await seminarPage.joinSeminarIfNeeded();

    if (!joinedNow && !allowAlreadyJoined) {
      return false;
    }

    return joinedNow;
  } finally {
    await context.close();
  }
}

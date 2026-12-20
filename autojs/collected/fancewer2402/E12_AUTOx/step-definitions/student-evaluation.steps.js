const { Given, When, Then } = require('@cucumber/cucumber');
const EvaluationPage = require('../pages/EvaluationPage');
const SeminarPage = require('../pages/SeminarPage');
const RecordingPage = require('../pages/RecordingPage');
const LoginPage = require('../pages/LoginPage');
const users = require('../test-data/users.json');
const evaluationData = require('../test-data/evaluationData.json');
const seminarOverviewData = require('../test-data/seminarOverviewData.json');

Given('the teacher is logged in for student evaluation', async function () {
  await this.loginPage.openLoginPage();
  await this.loginPage.enterEmail(users.teacher.email);
  await this.loginPage.enterPassword(users.teacher.password);
  await this.loginPage.clickLoginButton();
  await this.loginPage.verifyDashboardDisplayed();
});

Given('the teacher is on the student evaluation list page', async function () {
  this.evaluationPage = new EvaluationPage(this.page);
  await this.evaluationPage.goToStudentEvaluationList();
});

Given('the student evaluation year is set to {int}', async function (year) {
  await this.evaluationPage.setYear(year);
});

Given('the current seminar count for the target student is recorded', async function () {
  await this.evaluationPage.recordMetric({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'seminarCount',
  });
});

Given('the current recording count for the target student is recorded', async function () {
  await this.evaluationPage.recordMetric({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'recordingCount',
  });
});

Given('the current recording time for the target student is recorded', async function () {
  await this.evaluationPage.recordMetric({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'recordingTime',
  });
});

Given('the configured student has a newly uploaded recording for student evaluation', { timeout: 90000 }, async function () {
  this.uploadedRecordingId = await uploadRecordingAsConfiguredStudent.call(this);
});

When('the teacher searches student evaluation by a non-name value', async function () {
  this.nonNameKeyword = evaluationData.nonNameSearchKeyword;
  await this.evaluationPage.searchByName(this.nonNameKeyword);
});

When('the teacher filters student evaluation list by year {int}', async function (year) {
  this.selectedEvaluationYear = year;
  await this.evaluationPage.setYear(year);
});

When('the teacher searches student evaluation by the target student name', async function () {
  await this.evaluationPage.searchByName(evaluationData.targetStudent.fullName);
});

When('the configured student joins a new seminar for student evaluation', { timeout: 60000 }, async function () {
  const seminarPage = new SeminarPage(this.page);
  const joinableSeminar = await seminarPage.createJoinableSeminar(
    seminarOverviewData.joinableSeminar,
    users.student.email
  );

  await joinSeminarAsConfiguredStudent.call(this, joinableSeminar);
});

When('the configured student uploads a recording for student evaluation', { timeout: 90000 }, async function () {
  this.uploadedRecordingId = await uploadRecordingAsConfiguredStudent.call(this);
});

When('the configured student deletes the newly uploaded recording', { timeout: 30000 }, async function () {
  if (!this.uploadedRecordingId) {
    throw new Error('No uploaded recording id is available for deletion.');
  }

  await deleteRecordingAsConfiguredStudent.call(this, this.uploadedRecordingId);
});

When('the teacher refreshes the student evaluation list', async function () {
  await this.page.reload({ waitUntil: 'networkidle' });
  await this.evaluationPage.verifyStudentEvaluationListDisplayed();
  await this.evaluationPage.setYear(evaluationData.defaultYear);
});

When('the teacher opens a student evaluation row with a score', async function () {
  await this.evaluationPage.openStudentWithScore(evaluationData.defaultYear);
});

Then('the student evaluation list should not be filtered by non-full-name columns', async function () {
  await this.evaluationPage.verifySearchDoesNotUseNonNameColumns(this.nonNameKeyword);
});

Then('the student evaluation list should show data for year {int}', async function (year) {
  await this.evaluationPage.verifyYearDataMatchesApi(year);
});

Then('the target student should be displayed in the student evaluation list', async function () {
  await this.evaluationPage.verifyTargetStudentDisplayed(evaluationData.targetStudent.fullName);
});

Then('the students created after year 2025 should not be displayed', async function () {
  await this.evaluationPage.verifyStudentsNotDisplayed(evaluationData.studentsCreatedAfterPastYear);
});

Then("the target student's seminar count should match the student overview data", async function () {
  await this.evaluationPage.verifyUiMetricMatchesApi({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'seminarCount',
  });
});

Then("the target student's seminar count should increase by 1", async function () {
  await this.evaluationPage.verifyMetricIncreasedByOne({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'seminarCount',
  });
});

Then("the target student's recording count should match the student overview data", async function () {
  await this.evaluationPage.verifyUiMetricMatchesApi({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'recordingCount',
  });
});

Then("the target student's recording count should increase by 1", async function () {
  await this.evaluationPage.verifyMetricIncreasedByOne({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'recordingCount',
  });
});

Then("the target student's recording count should decrease by 1", async function () {
  await this.evaluationPage.verifyMetricDecreasedByOne({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'recordingCount',
  });
});

Then("the target student's recording time should match the student overview data", async function () {
  await this.evaluationPage.verifyUiMetricMatchesApi({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
    metric: 'recordingTime',
  });
});

Then("the target student's recording time should increase", async function () {
  await this.evaluationPage.verifyTimeIncreased({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
  });
});

Then("the target student's recording time should decrease", async function () {
  await this.evaluationPage.verifyTimeDecreased({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
  });
});

Then('the score should be displayed with two decimal places', async function () {
  await this.evaluationPage.verifyScoreDisplayedWithTwoDecimals();
});

async function joinSeminarAsConfiguredStudent(seminar) {
  const context = await this.browser.newContext();
  const page = await context.newPage();
  const loginPage = new LoginPage(page);
  const seminarPage = new SeminarPage(page);

  try {
    await loginPage.loginAs(users.student);
    await page.waitForLoadState('networkidle');
    await seminarPage.goToStudentSeminarDetail(seminar);
    const joinedNow = await seminarPage.joinSeminarIfNeeded();
    if (!joinedNow) {
      throw new Error('The configured student already joined the new seminar.');
    }
  } finally {
    await context.close();
  }
}

async function uploadRecordingAsConfiguredStudent() {
  const userId = await this.evaluationPage.getTargetStudentUserId({
    fullName: evaluationData.targetStudent.fullName,
    year: evaluationData.defaultYear,
  });

  const context = await this.browser.newContext();
  const page = await context.newPage();
  const loginPage = new LoginPage(page);
  const recordingPage = new RecordingPage(page);
  const studentEvaluationPage = new EvaluationPage(page);

  try {
    await recordingPage.installMicrophoneMock('granted');
    await loginPage.loginAs(users.student);
    await page.waitForLoadState('networkidle');

    const beforeRecordings = await studentEvaluationPage.getRecordingsForArticleAndUser({ userId });
    const beforeIds = new Set(beforeRecordings.map((recording) => recording.id));

    await recordingPage.goToConfiguredArticleDetail();
    await recordingPage.recordDraftAudio();
    await recordingPage.publishDraftRecording();
    await recordingPage.verifyDraftRecordingPublished();

    const uploadedRecording = await waitForNewRecording(studentEvaluationPage, userId, beforeIds);
    return uploadedRecording.id;
  } finally {
    await context.close();
  }
}

async function waitForNewRecording(evaluationPage, userId, beforeIds) {
  const startedAt = Date.now();
  let latestRecordings = [];

  while (Date.now() - startedAt < 30000) {
    latestRecordings = await evaluationPage.getRecordingsForArticleAndUser({ userId });
    const newRecording = latestRecordings.find((recording) => !beforeIds.has(recording.id));
    if (newRecording) {
      return newRecording;
    }
    await evaluationPage.page.waitForTimeout(2000);
  }

  throw new Error(`No newly uploaded recording was found. Latest recordings count: ${latestRecordings.length}`);
}

async function deleteRecordingAsConfiguredStudent(recordingId) {
  const context = await this.browser.newContext();
  const page = await context.newPage();
  const loginPage = new LoginPage(page);
  const studentEvaluationPage = new EvaluationPage(page);

  try {
    await loginPage.loginAs(users.student);
    await page.waitForLoadState('networkidle');
    await studentEvaluationPage.deleteRecording(recordingId);
  } finally {
    await context.close();
  }
}

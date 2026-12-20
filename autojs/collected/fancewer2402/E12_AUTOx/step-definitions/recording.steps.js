const { Given, When, Then } = require('@cucumber/cucumber');
const RecordingPage = require('../pages/RecordingPage');
const users = require('../test-data/users.json');

Given('the recording test uses allowed microphone permission', async function () {
  this.recordingPage = new RecordingPage(this.page);
  await this.recordingPage.installMicrophoneMock('granted');
});

Given('the recording test uses denied microphone permission', async function () {
  this.recordingPage = new RecordingPage(this.page);
  await this.recordingPage.installMicrophoneMock('denied');
});

Given('the {string} recording user is logged in', async function (role) {
  const user = users[role];
  if (!user) {
    throw new Error(`Missing user credentials for role: ${role}`);
  }

  await this.loginPage.openLoginPage();
  await this.loginPage.enterEmail(user.email);
  await this.loginPage.enterPassword(user.password);
  await this.loginPage.clickLoginButton();
  await this.page.waitForLoadState('networkidle');
});

Given(
  'the student is on the configured article detail page for recording',
  { timeout: 60000 },
  async function () {
    this.recordingPage = this.recordingPage || new RecordingPage(this.page);
    await this.recordingPage.goToConfiguredArticleDetail();
  }
);

Given(
  'the student reloads the configured article detail page for recording',
  { timeout: 60000 },
  async function () {
    await this.recordingPage.reloadConfiguredArticleDetail();
  }
);

When('the student starts recording', async function () {
  await this.recordingPage.startRecording();
});

When('the student records a draft audio', async function () {
  await this.recordingPage.recordDraftAudio();
});

When('the student pauses the recording', async function () {
  await this.recordingPage.pauseRecording();
});

When('the student resumes the recording', async function () {
  await this.recordingPage.resumeRecording();
});

When('the student requests to delete the draft recording', async function () {
  await this.recordingPage.openDeleteDraftRecordingDialog();
});

When('the student confirms deleting the draft recording', async function () {
  await this.recordingPage.confirmDeleteDraftRecording();
});

When('the student cancels deleting the draft recording', async function () {
  await this.recordingPage.cancelDeleteDraftRecording();
});

When('the student confirms re-recording', async function () {
  await this.recordingPage.confirmReRecording();
});

When('the student plays back the draft recording', async function () {
  await this.recordingPage.playDraftRecording();
});

When('the student pauses draft recording playback', async function () {
  await this.recordingPage.pauseDraftPlayback();
});

When('the student seeks the draft recording playback', async function () {
  await this.recordingPage.seekDraftPlayback();
});

When('the student publishes the draft recording', async function () {
  await this.recordingPage.publishDraftRecording();
});

When('the student downloads the draft recording', async function () {
  await this.recordingPage.downloadDraftRecording();
});

When('the student records until the maximum recording duration is reached', async function () {
  await this.recordingPage.recordUntilMaximumDuration();
});

When('the student attempts to leave the article while recording', async function () {
  await this.recordingPage.attemptToLeaveArticleWhileRecording();
});

When('the student confirms leaving the recording page', async function () {
  await this.recordingPage.confirmLeavingRecordingPage();
});

Then('the recording state should be displayed', async function () {
  await this.recordingPage.verifyRecordingStateDisplayed();
});

Then('the recording state should not be displayed', async function () {
  await this.recordingPage.verifyRecordingStateNotDisplayed();
});

Then('the microphone permission error should be displayed', async function () {
  await this.recordingPage.verifyMicrophonePermissionErrorDisplayed();
});

Then('the recording should be paused', async function () {
  await this.recordingPage.verifyRecordingPaused();
});

Then('the recording should be resumed', async function () {
  await this.recordingPage.verifyRecordingResumed();
});

Then('the draft recording should be deleted', async function () {
  await this.recordingPage.verifyDraftAudioDeleted();
});

Then('the draft recording should remain available', async function () {
  await this.recordingPage.verifyDraftAudioRemainsAvailable();
});

Then('the draft recording playback should be active', async function () {
  await this.recordingPage.verifyDraftPlaybackActive();
});

Then('the draft recording playback should be paused', async function () {
  await this.recordingPage.verifyDraftPlaybackPaused();
});

Then('the draft recording playback position should be changed', async function () {
  await this.recordingPage.verifyDraftPlaybackPositionChanged();
});

Then('the draft recording should be published successfully', { timeout: 60000 }, async function () {
  await this.recordingPage.verifyDraftRecordingPublished();
});

Then('the recording file should be downloaded', async function () {
  await this.recordingPage.verifyRecordingFileDownloaded();
});

Then('the leave recording confirmation should be displayed', async function () {
  await this.recordingPage.verifyLeaveRecordingConfirmationDisplayed();
});

Then('the student should leave the article detail page', async function () {
  await this.recordingPage.verifyLeftArticleDetailPage();
});

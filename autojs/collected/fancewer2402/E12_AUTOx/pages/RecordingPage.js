const { expect } = require('@playwright/test');
const BasePage = require('./BasePage');
const env = require('../test-data/env.json');
const articleData = require('../test-data/articleData.json');

class RecordingPage extends BasePage {
  constructor(page) {
    super(page);

    this.recorder = page.getByTestId('audio_recorder');
    this.startRecordingButton = page.getByRole('button', { name: 'Start Recording' });
    this.pauseResumeButton = page.getByTestId('ar_pause');
    this.stopRecordingButton = page.locator('[data-testid="ar_mic"][title="Stop recording"]');
    this.recordingTitle = this.recorder.getByRole('heading', { name: 'Recording' });
    this.pauseRecordingButton = page.locator('[data-testid="ar_pause"][title="Pause recording"]');
    this.resumeRecordingButton = page.locator('[data-testid="ar_pause"][title="Resume recording"]');
    this.microphonePermissionError = page.getByText('Please allow microphone access to record audio!');
    this.draftAudioCard = page.locator('div.bg-gradient-to-br.from-blue-50.to-blue-100').first();
    this.reRecordButton = page.getByRole('button', { name: 'Re-Record' });
    this.deleteAudioTitle = page.getByText('Delete Audio');
    this.reRecordAudioTitle = page.getByText('Re-Record Audio');
    this.publishSuccessMessage = page.getByText('Your reading has been published successfully!');
    this.leaveRecordingTitle = page.getByText('Leave Recording?');
    this.backButton = page.getByRole('button', { name: 'Back' });
    this.articleTabButton = page.getByRole('button', { name: 'Article' });
  }

  async installMicrophoneMock(permission = 'granted') {
    await this.page.addInitScript((permissionState) => {
      const originalPermissions = navigator.permissions;

      Object.defineProperty(window.navigator, 'permissions', {
        configurable: true,
        value: {
          query: async (descriptor) => {
            if (descriptor && descriptor.name === 'microphone') {
              return {
                state: permissionState,
                onchange: null,
                addEventListener: () => {},
                removeEventListener: () => {},
              };
            }

            if (originalPermissions && originalPermissions.query) {
              return originalPermissions.query(descriptor);
            }

            return { state: 'prompt' };
          },
        },
      });

      Object.defineProperty(window.navigator, 'mediaDevices', {
        configurable: true,
        value: {
          getUserMedia: async () => {
            if (permissionState === 'denied') {
              throw new DOMException('Permission denied', 'NotAllowedError');
            }

            const AudioContextClass = window.AudioContext || window.webkitAudioContext;
            const audioContext = new AudioContextClass();
            const oscillator = audioContext.createOscillator();
            const destination = audioContext.createMediaStreamDestination();

            oscillator.connect(destination);
            oscillator.start();

            const stream = destination.stream;
            const originalGetTracks = stream.getTracks.bind(stream);
            stream.getTracks = () =>
              originalGetTracks().map((track) => {
                const originalStop = track.stop.bind(track);
                track.stop = () => {
                  originalStop();
                  oscillator.stop();
                  audioContext.close();
                };
                return track;
              });

            return stream;
          },
        },
      });

      class MockMediaRecorder extends EventTarget {
        constructor(stream) {
          super();
          this.stream = stream;
          this.state = 'inactive';
        }

        start() {
          this.state = 'recording';
          setTimeout(() => this.dispatchEvent(new Event('start')), 0);
        }

        stop() {
          this.state = 'inactive';
          setTimeout(() => {
            this.dispatchEvent(new Event('stop'));
            const event = new Event('dataavailable');
            event.data = new Blob(['mock recording'], { type: 'audio/webm' });
            this.dispatchEvent(event);
          }, 0);
        }

        pause() {
          this.state = 'paused';
          setTimeout(() => this.dispatchEvent(new Event('pause')), 0);
        }

        resume() {
          this.state = 'recording';
          setTimeout(() => this.dispatchEvent(new Event('resume')), 0);
        }
      }

      if (!window.MediaRecorder) {
        Object.defineProperty(window, 'MediaRecorder', {
          configurable: true,
          writable: true,
          value: MockMediaRecorder,
        });

        globalThis.MediaRecorder = MockMediaRecorder;
      }

      const mediaElementState = new WeakMap();
      const getMediaElementState = (element) => {
        if (!mediaElementState.has(element)) {
          mediaElementState.set(element, {
            currentTime: 0,
            duration: 12,
            paused: true,
            src: '',
          });
        }

        return mediaElementState.get(element);
      };

      Object.defineProperty(HTMLMediaElement.prototype, 'src', {
        configurable: true,
        get() {
          return getMediaElementState(this).src;
        },
        set(value) {
          const state = getMediaElementState(this);
          state.src = value;
          setTimeout(() => {
            this.dispatchEvent(new Event('loadedmetadata'));
            this.dispatchEvent(new Event('durationchange'));
          }, 0);
        },
      });

      Object.defineProperty(HTMLMediaElement.prototype, 'duration', {
        configurable: true,
        get() {
          return getMediaElementState(this).duration;
        },
      });

      Object.defineProperty(HTMLMediaElement.prototype, 'currentTime', {
        configurable: true,
        get() {
          return getMediaElementState(this).currentTime;
        },
        set(value) {
          const state = getMediaElementState(this);
          state.currentTime = value;
          setTimeout(() => this.dispatchEvent(new Event('timeupdate')), 0);
        },
      });

      Object.defineProperty(HTMLMediaElement.prototype, 'paused', {
        configurable: true,
        get() {
          return getMediaElementState(this).paused;
        },
      });

      HTMLMediaElement.prototype.play = function () {
        getMediaElementState(this).paused = false;
        setTimeout(() => this.dispatchEvent(new Event('play')), 0);
        return Promise.resolve();
      };

      HTMLMediaElement.prototype.pause = function () {
        getMediaElementState(this).paused = true;
        setTimeout(() => this.dispatchEvent(new Event('pause')), 0);
      };
    }, permission);
  }

  async goToConfiguredArticleDetail() {
    const articleId = articleData.targetArticle?.id;
    if (!articleId) {
      throw new Error('Missing target article id in test-data/articleData.json');
    }

    await this.goto(`${env.baseUrl}/student/article/${articleId}`);
    await this.page.waitForLoadState('networkidle');
    await this.ensureArticleTabSelected();
    await this.verifyRecorderVisible();
  }

  async reloadConfiguredArticleDetail() {
    await this.page.reload({ waitUntil: 'networkidle' });
    await this.ensureArticleTabSelected();
    await this.verifyRecorderVisible();
  }

  async ensureArticleTabSelected() {
    try {
      if (await this.articleTabButton.isVisible({ timeout: 10000 })) {
        await this.articleTabButton.click();
        await this.page.waitForLoadState('networkidle').catch(() => {});
      }
    } catch (error) {
      // The article tab is absent while the detail page is still loading or when navigation failed.
      // verifyRecorderVisible will surface a focused diagnostic if the recorder never appears.
    }
  }

  async verifyRecorderVisible() {
    try {
      await expect(this.recorder).toBeVisible({ timeout: 30000 });
    } catch (error) {
      const diagnostics = await this.getArticleDetailDiagnostics();
      throw new Error(`${error.message}\nArticle detail diagnostics: ${JSON.stringify(diagnostics, null, 2)}`);
    }
  }

  async getArticleDetailDiagnostics() {
    return this.page.evaluate(() => ({
      url: window.location.href,
      title: document.title,
      bodyText: document.body.innerText.slice(0, 1500),
      recorderCount: document.querySelectorAll('[data-testid="audio_recorder"]').length,
      articleTabCount: [...document.querySelectorAll('button')].filter((button) =>
        button.textContent.trim() === 'Article'
      ).length,
      recordingsTabCount: [...document.querySelectorAll('button')].filter((button) =>
        button.textContent.trim() === 'Recordings'
      ).length,
    }));
  }

  async startRecording() {
    await this.click(this.startRecordingButton);
  }

  async stopRecording() {
    await this.click(this.stopRecordingButton);
  }

  async recordDraftAudio() {
    await this.startRecording();
    await this.verifyRecordingStateDisplayed();
    await this.stopRecording();
    await this.verifyDraftAudioDisplayed();
  }

  async pauseRecording() {
    await this.click(this.pauseRecordingButton);
  }

  async resumeRecording() {
    await this.click(this.resumeRecordingButton);
  }

  async verifyRecordingStateDisplayed() {
    await expect(this.recordingTitle).toBeVisible({ timeout: 10000 });
    await expect(this.stopRecordingButton).toBeVisible();
    await expect(this.pauseResumeButton).toBeVisible();
    await expect(this.recorder.getByText('/ 5:00')).toBeVisible();
  }

  async verifyRecordingStateNotDisplayed() {
    await expect(this.stopRecordingButton).toHaveCount(0);
    await expect(this.startRecordingButton).toBeVisible();
  }

  async verifyMicrophonePermissionErrorDisplayed() {
    await expect(this.microphonePermissionError).toBeVisible({ timeout: 10000 });
  }

  async verifyRecordingPaused() {
    await expect(this.resumeRecordingButton).toBeVisible({ timeout: 10000 });
  }

  async verifyRecordingResumed() {
    await expect(this.pauseRecordingButton).toBeVisible({ timeout: 10000 });
  }

  async verifyDraftAudioDisplayed() {
    await expect(this.draftAudioCard).toBeVisible({ timeout: 10000 });
    await expect(this.draftAudioCard.getByText('Recording')).toBeVisible();
    await expect(this.reRecordButton).toBeVisible();
  }

  async openDeleteDraftRecordingDialog() {
    await this.click(this.draftAudioCard.locator('button[title="Delete"]'));
    await expect(this.deleteAudioTitle).toBeVisible();
  }

  async confirmDeleteDraftRecording() {
    await this.click(this.page.getByRole('button', { name: 'Delete' }).last());
  }

  async cancelDeleteDraftRecording() {
    await this.click(this.page.getByRole('button', { name: 'Cancel' }));
    await expect(this.deleteAudioTitle).toBeHidden();
  }

  async verifyDraftAudioDeleted() {
    await expect(this.draftAudioCard).toHaveCount(0, { timeout: 10000 });
    await expect(this.startRecordingButton).toBeVisible();
  }

  async verifyDraftAudioRemainsAvailable() {
    await this.verifyDraftAudioDisplayed();
  }

  async publishDraftRecording() {
    await this.click(this.draftAudioCard.locator('button').nth(2));
  }

  async verifyDraftRecordingPublished() {
    await expect(this.publishSuccessMessage).toBeVisible({ timeout: 30000 });
    await expect(this.draftAudioCard).toHaveCount(0, { timeout: 10000 });
  }

  async downloadDraftRecording() {
    const [download] = await Promise.all([
      this.page.waitForEvent('download'),
      this.draftAudioCard.locator('button').nth(1).click(),
    ]);

    this.download = download;
  }

  async verifyRecordingFileDownloaded() {
    expect(this.download).toBeTruthy();
    expect(this.download.suggestedFilename()).toBe('audio.webm');
  }

  async recordUntilMaximumDuration() {
    await this.page.clock.install();
    await this.startRecording();
    await this.verifyRecordingStateDisplayed();
    await this.page.clock.fastForward(301000);
    await this.verifyDraftAudioDisplayed();
  }

  async attemptToLeaveArticleWhileRecording() {
    await this.verifyRecordingStateDisplayed();
    await this.click(this.backButton);
  }

  async verifyLeaveRecordingConfirmationDisplayed() {
    await expect(this.leaveRecordingTitle).toBeVisible({ timeout: 10000 });
  }

  async confirmLeavingRecordingPage() {
    await this.click(this.page.getByRole('button', { name: 'Confirm' }));
  }

  async verifyLeftArticleDetailPage() {
    await expect(this.page).not.toHaveURL(/\/student\/article\/\d+/, { timeout: 10000 });
  }

  async confirmReRecording() {
    await this.click(this.reRecordButton);
    await expect(this.reRecordAudioTitle).toBeVisible();
    await this.click(this.page.getByRole('button', { name: 'Re-Record' }).last());
  }

  async playDraftRecording() {
    await this.click(this.draftAudioCard.locator('button').first());
  }

  async pauseDraftPlayback() {
    await this.click(this.draftAudioCard.locator('button').first());
  }

  async seekDraftPlayback() {
    const progressBar = this.draftAudioCard.locator('.cursor-pointer').first();
    await progressBar.waitFor({ state: 'visible' });
    const box = await progressBar.boundingBox();
    if (!box) {
      throw new Error('Draft recording progress bar is not available');
    }

    await progressBar.click({
      position: {
        x: Math.floor(box.width * 0.6),
        y: Math.floor(box.height / 2),
      },
    });
  }

  async verifyDraftPlaybackActive() {
    await expect
      .poll(async () => this.isDraftAudioPaused(), { timeout: 10000 })
      .toBe(false);
  }

  async verifyDraftPlaybackPaused() {
    await expect
      .poll(async () => this.isDraftAudioPaused(), { timeout: 10000 })
      .toBe(true);
  }

  async verifyDraftPlaybackPositionChanged() {
    await expect
      .poll(async () => this.getDraftAudioCurrentTime(), { timeout: 10000 })
      .toBeGreaterThan(0);
  }

  async isDraftAudioPaused() {
    return this.draftAudioCard.locator('audio').evaluate((audio) => audio.paused);
  }

  async getDraftAudioCurrentTime() {
    return this.draftAudioCard.locator('audio').evaluate((audio) => audio.currentTime);
  }
}

module.exports = RecordingPage;

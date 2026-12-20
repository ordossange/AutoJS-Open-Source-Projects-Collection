@recording @regression
Feature: Recording

  Background:
    Given the recording test uses allowed microphone permission
    And the "student" recording user is logged in
    And the student is on the configured article detail page for recording

  @REC_TC01 @positive
  Scenario: student can start recording using the microphone
    When the student starts recording
    Then the recording state should be displayed

  @REC_TC02 @negative
  Scenario: student cannot record when microphone permission is denied
    Given the recording test uses denied microphone permission
    And the student reloads the configured article detail page for recording
    When the student starts recording
    Then the microphone permission error should be displayed
    And the recording state should not be displayed

  @REC_TC03 @positive
  Scenario: student can pause and resume during recording progress
    When the student starts recording
    And the student pauses the recording
    Then the recording should be paused
    When the student resumes the recording
    Then the recording should be resumed

  @REC_TC04 @positive
  Scenario: student can delete recorded file
    When the student records a draft audio
    And the student requests to delete the draft recording
    And the student confirms deleting the draft recording
    Then the draft recording should be deleted

  @REC_TC05 @negative
  Scenario: student can cancel delete recorded file
    When the student records a draft audio
    And the student requests to delete the draft recording
    And the student cancels deleting the draft recording
    Then the draft recording should remain available

  @REC_TC14 @positive
  Scenario: student can re-record
    When the student records a draft audio
    And the student confirms re-recording
    Then the recording state should be displayed

  @REC_TC07 @positive
  Scenario: student can playback the recording
    When the student records a draft audio
    And the student plays back the draft recording
    Then the draft recording playback should be active

  @REC_TC08 @positive
  Scenario: student can pause recording during playback
    When the student records a draft audio
    And the student plays back the draft recording
    And the student pauses draft recording playback
    Then the draft recording playback should be paused

  @REC_TC09 @positive
  Scenario: student can seek during playback
    When the student records a draft audio
    And the student plays back the draft recording
    And the student seeks the draft recording playback
    Then the draft recording playback position should be changed

  @REC_TC10 @positive
  Scenario: student can delete recorded file during playback
    When the student records a draft audio
    And the student plays back the draft recording
    And the student requests to delete the draft recording
    And the student confirms deleting the draft recording
    Then the draft recording should be deleted

  @REC_TC11 @negative
  Scenario: student can cancel delete recorded file during playback
    When the student records a draft audio
    And the student plays back the draft recording
    And the student requests to delete the draft recording
    And the student cancels deleting the draft recording
    Then the draft recording should remain available

  @REC_TC12 @positive
  Scenario: student can publish recorded file
    When the student records a draft audio
    And the student publishes the draft recording
    Then the draft recording should be published successfully

  @REC_TC13 @positive
  Scenario: student can download the recorded file
    When the student records a draft audio
    And the student downloads the draft recording
    Then the recording file should be downloaded

  @REC_TC06 @positive
  Scenario: recording automatically stops after 5 minutes
    When the student records until the maximum recording duration is reached
    Then the draft recording should remain available

  @REC_TC15 @positive
  Scenario: student is warned when leaving during recording
    When the student starts recording
    And the student attempts to leave the article while recording
    Then the leave recording confirmation should be displayed
    When the student confirms leaving the recording page
    Then the student should leave the article detail page

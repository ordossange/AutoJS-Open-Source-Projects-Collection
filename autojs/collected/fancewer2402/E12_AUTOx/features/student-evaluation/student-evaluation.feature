@student-evaluation @regression
Feature: Student Evaluation list

  Background:
    Given the teacher is logged in for student evaluation
    And the teacher is on the student evaluation list page
    And the student evaluation year is set to 2026

  @SE_CL05
  Scenario: teacher cannot search student evaluation list by non-full-name columns
    When the teacher searches student evaluation by a non-name value
    Then the student evaluation list should not be filtered by non-full-name columns

  @SE_CL07
  Scenario: teacher can filter student evaluation list with a valid year
    When the teacher filters student evaluation list by year 2026
    Then the student evaluation list should show data for year 2026

  @SE_CL08
  Scenario: student is displayed when joined company in or before selected year
    When the teacher searches student evaluation by the target student name
    Then the target student should be displayed in the student evaluation list

  @SE_CL09
  Scenario: student is not displayed when joined company after selected year
    When the teacher filters student evaluation list by year 2025
    Then the students created after year 2025 should not be displayed

  @SE_CL11
  Scenario: seminar attended count is correct
    When the teacher searches student evaluation by the target student name
    Then the target student's seminar count should match the student overview data

  @SE_CL12
  Scenario: seminar attended count increases when student joins a seminar
    Given the current seminar count for the target student is recorded
    When the configured student joins a new seminar for student evaluation
    And the teacher refreshes the student evaluation list
    Then the target student's seminar count should increase by 1

  @SE_CL13
  Scenario: recording uploaded count is correct
    When the teacher searches student evaluation by the target student name
    Then the target student's recording count should match the student overview data

  @SE_CL14
  Scenario: recording uploaded count increases when student uploads a recording
    Given the current recording count for the target student is recorded
    When the configured student uploads a recording for student evaluation
    And the teacher refreshes the student evaluation list
    Then the target student's recording count should increase by 1

  @SE_CL15
  Scenario: recording uploaded count decreases when student deletes a recording
    Given the configured student has a newly uploaded recording for student evaluation
    And the current recording count for the target student is recorded
    When the configured student deletes the newly uploaded recording
    And the teacher refreshes the student evaluation list
    Then the target student's recording count should decrease by 1

  @SE_CL16
  Scenario: recording uploaded time is correct
    When the teacher searches student evaluation by the target student name
    Then the target student's recording time should match the student overview data

  @SE_CL17
  Scenario: recording uploaded time increases when student uploads a recording
    Given the current recording time for the target student is recorded
    When the configured student uploads a recording for student evaluation
    And the teacher refreshes the student evaluation list
    Then the target student's recording time should increase

  @SE_CL18
  Scenario: recording uploaded time decreases when student deletes a recording
    Given the configured student has a newly uploaded recording for student evaluation
    And the current recording time for the target student is recorded
    When the configured student deletes the newly uploaded recording
    And the teacher refreshes the student evaluation list
    Then the target student's recording time should decrease

  @SE_CL19
  Scenario: score is displayed with two decimal places
    When the teacher opens a student evaluation row with a score
    Then the score should be displayed with two decimal places

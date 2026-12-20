@create-1to1-request @regression
Feature: Create 1 to 1 Request

  Background:
    Given the student is logged in
    And the student is on the one to one request page
    And the student opens the Create 1 to 1 Request form

  @C1R_CL01 @smoke @positive
  Scenario: student can create request with valid input fields
    When the student fills valid 1 to 1 request information
    And the student submits the 1 to 1 request form
    Then the 1 to 1 request should be created successfully
    And the created 1 to 1 request should be displayed in the request list

  @C1R_CL02 @negative
  Scenario: student cannot create request when all fields are empty
    When the student submits the 1 to 1 request form
    Then required validation messages should be displayed for the 1 to 1 request form
    And the 1 to 1 request should not be created

  @C1R_CL03
  Scenario: subject input blocks typing over 200 characters
    When the student enters a subject with 201 characters
    Then the subject input should contain 200 characters

  @C1R_CL04
  Scenario: content input blocks typing over 500 characters
    When the student enters content with 501 characters
    Then the content input should contain 500 characters

  @C1R_CL05 @positive
  Scenario: teacher dropdown displays the teacher list
    When the student opens the Teacher dropdown
    Then the Teacher dropdown should display the configured teacher

  @C1R_CL07 @negative
  Scenario: request is not created when Cancel is clicked
    When the student fills valid 1 to 1 request information
    And the student cancels the 1 to 1 request form
    Then the Create 1 to 1 Request form should be closed
    And the created 1 to 1 request should not be displayed in the request list

  @C1R_CL08
  Scenario: create form does not close when clicking the background
    When the student clicks the Create 1 to 1 Request modal background
    Then the Create 1 to 1 Request form should remain open

  @C1R_CL11
  Scenario: start time slots use the correct format
    Then the available start time slots should use AM or PM format

  @C1R_CL12
  Scenario: initial day is the nearest available day from tomorrow
    Then the initial selected day should be the nearest available day from tomorrow

  @C1R_CL13
  Scenario: student can select future time from tomorrow
    When the student selects the configured available time slot
    Then the selected time summary should display the configured time slot

  @C1R_CL14 @negative
  Scenario: student cannot select the current day or past time
    Then the current day should be unavailable in the start time selector
    And the previous day navigation should be disabled

  @C1R_CL15
  Scenario: student can go to next available day
    Given the currently selected available day is recorded
    When the student goes to the next available day
    Then the selected day should move to a later available day

  @C1R_CL16
  Scenario: student can go back to the available day before the selected day
    Given the student has moved to the next available day
    When the student goes back to the previous available day
    Then the selected day should return to the previously available day

  @C1R_CL09
  Scenario: student can delete request at Requested status
    Given the student has created a requested 1 to 1 request
    When the student opens the created requested 1 to 1 request
    And the student opens the delete request confirmation
    And the student confirms deleting the request
    Then the created 1 to 1 request should not be displayed in the request list

  @C1R_CL10 @negative
  Scenario: student does not delete request when Cancel is clicked at Requested status
    Given the student has created a requested 1 to 1 request
    When the student opens the created requested 1 to 1 request
    And the student opens the delete request confirmation
    And the student cancels deleting the request
    Then the delete request confirmation should be closed
    And the created 1 to 1 request should be displayed in the request list

  @C1R_CL17
  Scenario: time slot is still available when a request is in Requested status
    Given the student has created a requested 1 to 1 request for the requested availability slot
    When the student opens a new Create 1 to 1 Request form for the same teacher
    Then the requested availability slot should still be available

  @C1R_CL18
  Scenario: time slot is still available when teacher rejects a request
    Given the student has created a requested 1 to 1 request for the rejected availability slot
    And the teacher rejects the created 1 to 1 request
    When the student opens a new Create 1 to 1 Request form for the same teacher
    Then the rejected availability slot should still be available

  @C1R_CL19
  Scenario: time slot becomes unavailable when teacher accepts a request
    Given the student has created a requested 1 to 1 request for the accepted availability slot
    And the teacher accepts the created 1 to 1 request
    When the student opens a new Create 1 to 1 Request form for the same teacher
    Then the accepted availability slot should be unavailable

  @C1R_CL20
  Scenario: time slot becomes available when teacher rejects an accepted request
    Given the student has created a requested 1 to 1 request for the accepted then rejected availability slot
    And the teacher accepts then rejects the created 1 to 1 request
    When the student opens a new Create 1 to 1 Request form for the same teacher
    Then the accepted then rejected availability slot should be available

  @C1R_CL21
  Scenario: time slot becomes available when student deletes a request
    Given the student has created a requested 1 to 1 request for the deleted availability slot
    When the student opens the created requested 1 to 1 request
    And the student opens the delete request confirmation
    And the student confirms deleting the request
    And the student opens a new Create 1 to 1 Request form for the same teacher
    Then the deleted availability slot should be available

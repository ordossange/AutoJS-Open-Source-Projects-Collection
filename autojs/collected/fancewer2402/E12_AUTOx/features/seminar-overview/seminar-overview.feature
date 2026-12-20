@seminar-overview @regression
Feature: Seminar Overview

  Background:
    Given the teacher is logged in
    And the teacher is on the seminar overview page

  @SO_TC04 @positive
  Scenario: correct seminar list is displayed with keyword
    When the teacher searches seminars with a matching keyword
    Then the seminar list should display seminars matching the keyword

  @SO_TC05 @negative
  Scenario: no seminar is shown when no seminar matches keyword
    When the teacher searches seminars with a no-match keyword
    Then the seminar list should not display any matching seminars

  @SO_TC07
  Scenario: total number of joined students is correct
    When the teacher opens attendees for the configured seminar
    Then the displayed attendee count should match the attendee list

  @SO_TC06
  Scenario: joined student list is correct
    When the teacher opens attendees for the configured seminar
    Then the attendee list for the configured seminar should be displayed

  @SO_TC02
  Scenario: number of responses increases when student joins seminar
    Given a new joinable seminar exists for the configured student
    And the current attendee count for the joinable seminar is recorded
    When the configured student joins the joinable seminar
    And the teacher refreshes the seminar overview
    Then the joinable seminar attendee count should increase by 1

  @SO_TC08
  Scenario: attendee total and student information are updated when a new student joins
    Given the configured student has joined the seminar
    When the teacher opens attendees for the configured seminar
    Then the attendee list should include the configured student

  @SO_TC01
  Scenario: seminar status changes to Done when the seminar has ended
    When the teacher refreshes the seminar overview
    Then the configured done seminar status should be "Done"

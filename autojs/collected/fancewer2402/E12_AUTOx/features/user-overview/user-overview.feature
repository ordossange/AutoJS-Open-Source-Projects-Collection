@user-overview @regression
Feature: User Overview

  Background:
    Given the admin is logged in
    And the admin is on the user management page

  @UO_TC01
  Scenario: user account can be deactivated
    Given the target user account is "Active"
    When the admin opens the "Deactivate" confirmation for the target user
    And the admin confirms the "Deactivate" status change
    Then the target user account should be "Inactive"

  @UO_TC02 @negative
  Scenario: deactivated user cannot log in
    Given the target user account is "Inactive"
    When the target user attempts to log in
    Then the login should be rejected because the account is deactivated

  @UO_TC03 @negative
  Scenario: user account cannot be deactivated when cancel is clicked
    Given the target user account is "Active"
    When the admin opens the "Deactivate" confirmation for the target user
    And the admin cancels the status change
    Then the target user account should be "Active"

  @UO_TC04 @positive
  Scenario: correct user list is displayed with keyword
    When the admin searches users with a matching keyword
    Then the user list should display users matching the keyword

  @UO_TC05 @negative
  Scenario: no user is shown when no user matches keyword
    When the admin searches users with a no-match keyword
    Then the user list should not display any matching users

  @UO_TC06
  Scenario: user account can be activated
    Given the target user account is "Inactive"
    When the admin opens the "Activate" confirmation for the target user
    And the admin confirms the "Activate" status change
    Then the target user account should be "Active"

  @UO_TC07
  Scenario: activated user can log in
    Given the target user account is "Active"
    When the target user attempts to log in
    Then the target user should log in successfully

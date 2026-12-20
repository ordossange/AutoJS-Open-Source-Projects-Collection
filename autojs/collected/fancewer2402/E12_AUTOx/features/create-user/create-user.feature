@create-user @regression
Feature: Create User

  Background:
    Given the admin is logged in
    And the admin is on the user management page

  @CU_TC01 @smoke @positive
  Scenario: can create an account with valid input fields
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName        | lastName | email                               | role    | branch      |
      | John      | Auto{alphaUnique} | Smith    | john.smith.qa+{unique}@mgm-test.com | Student | Ho Chi Minh |
    And the admin submits the Add Account form
    And the admin confirms creating the account
    Then the account should be created successfully
    And the created account should be displayed in the user list

  @CU_TC02 @skip
  Scenario: user can receive create account email
    Given the create account email test is skipped

  @CU_TC03 @negative
  Scenario: fails to create account with all fields invalid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email         | role  | branch |
      | {alpha51} | {alpha101} | {alpha51} | invalid_email | blank | blank  |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message                                           |
      | First name must be at most 50 characters           |
      | Middle name must be at most 100 characters         |
      | Last name must be at most 50 characters            |
      | Invalid email format                              |
      | Please select a branch company                     |
      | Please select a role                               |
    And the create account confirmation should not be displayed

  @CU_TC04 @negative
  Scenario: fails to create account when all fields are empty
    When the admin opens the Add Account dialog
    And the admin leaves all Add Account fields empty
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message                       |
      | First name cannot be empty    |
      | Last name cannot be empty     |
      | Email cannot be empty         |
      | Please select a branch company|
      | Please select a role          |
    And the create account confirmation should not be displayed

  @CU_TC05 @negative
  Scenario: fails to create account with First Name invalid and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email                              | role    | branch      |
      | {alpha51} | Michael    | Smith    | john.smith.qa+{unique}@mgm-test.com | Student | Ho Chi Minh |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message                                  |
      | First name must be at most 50 characters |
    And the create account confirmation should not be displayed

  @CU_TC06 @negative
  Scenario: fails to create account with Middle Name invalid and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email                               | role    | branch      |
      | John      | {alpha101} | Smith    | john.smith.qa+{unique}@mgm-test.com | Student | Ho Chi Minh |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message                                    |
      | Middle name must be at most 100 characters |
    And the create account confirmation should not be displayed

  @CU_TC07 @negative
  Scenario: fails to create account with Last Name invalid and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName  | email                               | role    | branch      |
      | John      | Michael    | {alpha51} | john.smith.qa+{unique}@mgm-test.com | Student | Ho Chi Minh |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message                                 |
      | Last name must be at most 50 characters |
    And the create account confirmation should not be displayed

  @CU_TC08 @negative
  Scenario: fails to create account with Email invalid and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email      | role    | branch      |
      | John      | Michael    | Smith    | john.smith | Student | Ho Chi Minh |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message              |
      | Invalid email format |
    And the create account confirmation should not be displayed

  @CU_TC09 @negative
  Scenario: fails to create account with Branch empty and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email                              | role    | branch |
      | John      | Michael    | Smith    | john.smith.qa+{unique}@mgm-test.com | Student | blank  |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message                        |
      | Please select a branch company |
    And the create account confirmation should not be displayed

  @CU_TC10 @negative
  Scenario: fails to create account with Role empty and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email                               | role  | branch      |
      | John      | Michael    | Smith    | john.smith.qa+{unique}@mgm-test.com | blank | Ho Chi Minh |
    And the admin submits the Add Account form
    Then the Add Account form should show validation messages
      | message              |
      | Please select a role |
    And the create account confirmation should not be displayed

  @CU_TC11 @negative
  Scenario: fails to create account with duplicate Email and the remaining fields valid
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email                        | role    | branch      |
      | Duplicate | Email      | Check    | seulreneserenity23@gmail.com | Student | Ho Chi Minh |
    And the admin submits the Add Account form
    And the admin confirms creating the account
    Then the system should display a create account error message containing "Email is used"

  @CU_TC12 @negative
  Scenario: does not create account when Cancel is clicked
    When the admin opens the Add Account dialog
    And the admin enters account information
      | firstName | middleName | lastName | email                               | role    | branch      |
      | Cancel    | Michael    | Smith    | john.smith.qa+{unique}@mgm-test.com | Student | Ho Chi Minh |
    And the admin cancels the Add Account form
    Then the Add Account dialog should be closed
    And no account should be created for the entered account

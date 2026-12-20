@comment-article @regression
Feature: Comment on Article

  Background:
    Given the "student" user is logged in
    And the user is on the configured article detail page
    And the comment section is displayed

  @CA_TC01 @smoke @positive
  Scenario: user can post a comment
    When the user enters a comment with content "This article is very useful for my speaking practice. {unique}"
    And the user posts the comment
    Then the comment should be posted successfully

  @CA_TC02
  Scenario: comment content is limited to 1000 characters when posting
    When the user enters a comment with 1001 characters
    Then the comment input should contain 1000 characters

  @CA_TC03 @negative
  Scenario: user cannot post a comment with empty content
    When the user leaves the comment content empty
    Then the Post Comment button should be disabled
    And no comment should be submitted

  @CA_TC04 @negative
  Scenario: user cannot post a comment with full white space content
    When the user enters a whitespace-only comment
    Then the Post Comment button should be disabled
    And no comment should be submitted

  @CA_TC05
  Scenario: user can edit comment
    Given the user has posted a comment with content "Original comment for edit verification {unique}"
    When the user edits the comment to "Edited comment content for verification {unique}"
    Then the comment should be updated successfully

  @CA_TC06 @negative
  Scenario: user cannot update over 1000 characters in the comment field
    Given the user has posted a comment with content "Original comment for over limit edit {unique}"
    When the user opens the editor for the posted comment
    And the user enters an edited comment with 1001 characters
    Then the edited comment input should contain 1000 characters

  @CA_TC07 @negative
  Scenario: user cannot edit comment with empty content
    Given the user has posted a comment with content "Original comment for empty edit {unique}"
    When the user opens the editor for the posted comment
    And the user clears the edited comment content
    Then the Save Comment button should be disabled
    And the original comment should remain unchanged

  @CA_TC08 @negative
  Scenario: user cannot update a comment with full white space content
    Given the user has posted a comment with content "Original comment for whitespace edit {unique}"
    When the user opens the editor for the posted comment
    And the user enters a whitespace-only edited comment
    Then the Save Comment button should be disabled
    And the original comment should remain unchanged

  @CA_TC09 @negative
  Scenario: user can cancel edit comment
    Given the user has posted a comment with content "Original comment before cancel edit {unique}"
    When the user opens the editor for the posted comment
    And the user enters edited comment content "Unsaved edited comment {unique}"
    And the user cancels editing the comment
    Then the original comment should remain unchanged
    And the unsaved edited comment should not be displayed

  @CA_TC10
  Scenario: user can delete comment
    Given the user has posted a comment with content "Comment to delete {unique}"
    When the user requests to delete the posted comment
    And the user confirms deleting the comment
    Then the comment should be deleted successfully

  @CA_TC11 @negative
  Scenario: user can cancel delete comment
    Given the user has posted a comment with content "Comment to keep after cancel delete {unique}"
    When the user requests to delete the posted comment
    And the user cancels deleting the comment
    Then the original comment should remain unchanged

  @CA_TC12 @positive @partial
  Scenario: many users can post comments in parallel
    Given the following users are ready to comment on the configured article
      | role    |
      | student |
      | teacher |
      | admin   |
    When the users post unique comments in parallel
    Then all parallel comments should be displayed on the article

Feature: Login

  Scenario: Admin logs into the system successfully
    Given the user opens the E12 login page
    When the user enters valid Admin credentials
    And the user clicks the login button
    Then the system redirects to the dashboard successfully


    
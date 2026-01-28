# Author:Luis Retana
@BOFA
Feature: Prevent Users from signing in with invalid or empty credentials
  As a customer
  I should not be able to sign in 
  So that the system maintains accurate user records and prevents unauthorized access

  Background:
    Given the user is on the home page

  Scenario Outline: User cannot log in with invalid credentials
    When the user enters invalid credentials "<Username>" and "<Password>"
    And the user clicks the Log In button
    Then the SignInPage is displayed
    And the error message contains "<ErrorMessage>"

    Examples:
      | Username       | Password       | ErrorMessage              |
      | NotUser12345   | NotPass1234    | Wrong user ID or password |
      | InvalidUser123 | InvalidPass123 | Wrong user ID or password |

  Scenario Outline: User cannot log in with empty credentials
    When the user enters empty credentials "<Username>" and "<Password>"
    And the user clicks the Log In button
    Then the SignInPage is displayed
    And the error message contains "<ErrorMessage>"

    Examples:
      | Username | Password | ErrorMessage                   |
      |          |          | 2 item(s) need your attention. |

# Author: Luis Retana
@BOFA
Feature: Search for users nearest branch

  Background:
    Given User is on the home page
    And User scrolls to the bottom and clicks Find a Location

  Scenario Outline: Verify the ability to open nearest branch details
    When User enters a valid "<ZipCode>" and clicks search
    Then User sees a list of nearby branches and ATMs
    When the user clicks the first result
    Then the financial center details display

    Examples:
      | ZipCode |
      | 07055   |
      | 10001   |

  Scenario: Verify the ability to check Financial Center Services dropdown
    When User enters a valid "07032" and clicks search
    Then User sees a list of nearby branches and ATMs
    When the user clicks the Financial Center Services dropdown
    And Selects "Open Sundays" under Center
    Then the user sees an empty list of branches

# Author:Luis Retana
@BOFA
Feature: View varying credit cards page

  Background:
    Given User navigates to home page
    When he hovers over each toolbar item
    And User selects "Credit Cards" from the toolbar

  Scenario: Verify ability to view all credit cards
    When a menu appears
    And User clicks on "Shop all credit cards" button
    Then User is redirected to the "https://www.bankofamerica.com/credit-cards/" page

  Scenario Outline: Verify ability to view cards by filter
    When a menu appears
    And User clicks on "Shop all credit cards" button
    Then User is redirected to the "https://www.bankofamerica.com/credit-cards/" page
    When User selects Filter Cards button
    And the user selects "<CardType>"
    And the user clicks View Cards button
    Then User sees the updated "<filter>"

    Examples:
      | CardType   | filter              |
      | Visa       | Filter: Visa®       |
      | Mastercard | Filter: Mastercard® |

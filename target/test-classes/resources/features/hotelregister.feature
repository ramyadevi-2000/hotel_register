Feature: Customer Register Functionality

  Scenario: Valid Register

    Given User opens application
    When User clicks login
    And User clicks customer login
    And User clicks register
    And User enters valid details
    Then Account created


  Scenario: Invalid Register

    Given User opens application
    When User clicks login
    And User clicks customer login
    And User clicks register
    And User enters invalid details
    Then Error displayed


  Scenario: Empty Fields

    Given User opens application
    When User clicks login
    And User clicks customer login
    And User clicks register
    And User leaves fields empty
    Then Validation displayed
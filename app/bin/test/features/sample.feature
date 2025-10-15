Feature: Mobile App Testing
  As a mobile app user
  I want to verify the app functionality
  So that I can ensure the app works correctly

  @smoke @regression
  Scenario: Launch app and verify home screen
    Given the app is launched
    Then the home screen is displayed

  @regression
  Scenario: Verify app title
    Given the app is launched
    Then the app title should be "Home"

  @smoke
  Scenario: Basic app navigation
    Given the app is launched
    When I wait for the app to load
    Then the home screen is displayed
    And the app should be responsive

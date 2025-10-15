Feature: WDIO app smoke

  Scenario: App launches to home screen
    Given the app is launched
    When I wait for the app to load
    Then the home screen is displayed
    And the app title should be "WEBDRIVER"

  Scenario: Successful login
    Given the app is launched
    When I navigate to the Login screen
    And I login with username "tom" and password "pwd"
    Then I should see a success message "logged in"

  Scenario: Fill and submit a form
    Given the app is launched
    When I navigate to the Forms screen
    And I enter "John Doe" into the input field
    And I toggle the switch on
    And I submit the form
    Then I should see a confirmation "submitted"

  Scenario: List item selection
    Given the app is launched
    When I navigate to the Swipe or List screen
    And I select list item "Chevy Malibu"
    Then I should see details for "Chevy Malibu"

  Scenario: Drag and drop interaction
    Given the app is launched
    When I navigate to the Drag screen
    And I drag the circle onto the target
    Then the drag-and-drop result should be "Dropped"



Feature: User send messages to recruiters

  Background:
    Given user is on login page

  Scenario: Successful login with valid credentials
    When user enters username "people8@yopmail.com" and password "Automation@123"
    And user clicks on login button
    And user navigates to career path
    And user visits different career path
    Then verify recently viewed list of careers


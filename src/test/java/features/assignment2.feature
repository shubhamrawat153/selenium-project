Feature: User validate jobs visited

  Background:
    Given user is on login page

  Scenario: User Successful validates the recently visited jobs
    When user enters username "people14@yopmail.com" and password "Automation@123"
    And user clicks on login button
    And user navigates to career path
    And user visits different career path
    Then verify recently viewed list of careers


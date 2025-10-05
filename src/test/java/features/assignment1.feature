Feature: User send messages to recruiters

  Background:
    Given user is on login page

  Scenario: Successful send message to recruiters and validates jobs
    When user enters username "people14@yopmail.com" and password "Automation@123"
    And user clicks on login button
    And user send message to recruiter
    Then verify typed message
    And Go back using browser back button
    Then verify title of job number "1"
    Then verify list of recruiters of job "1"
    Then verify title of job number "2"
    Then verify list of recruiters of job "2"

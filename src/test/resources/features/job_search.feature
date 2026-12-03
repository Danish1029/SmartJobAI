@smoke

Feature: SmartJob AI browser foundation

  As a job seeker
  I want to validate browser automation
  So that the browser foundation is ready for job portal workflows

  Scenario: Open the configured start page

    Given the browser is launched

    When I open the configured start page

    Then the page title should not be empty


  Scenario: Validate configured start page title

    Given the browser is launched

    When I open the configured start page

    Then the page title should not be empty
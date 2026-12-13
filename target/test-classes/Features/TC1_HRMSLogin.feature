Feature: Verifying HRMS login page
@smoke
  Scenario Outline: Verifying user login with valid credential
    Given User is on HRMS webpage
    When User enter "<username>" and "<password>"
    And User click login button
    Then User verify login success message "<message>"

    Examples: 
      | username | password | message          |
      | sureshit | sureshit | Welcome sureshit |
@regression
  Scenario Outline: Verifying user login with valid credential by ENTER key
    Given User is on HRMS webpage
    When User enter "<username>" and "<password>"
    And User click Enter key
    Then User verify login success message "<message>"

    Examples: 
      | username | password | message          |
      | sureshit | sureshit | Welcome sureshit |

  Scenario Outline: Verifying user login with invalid credential
    Given User is on HRMS webpage
    When User enter "<username>" and "<password>"
    And User click login button
    Then User verify login success unmessage "<errormessage>"

    Examples: 
      | username | password | errormessage  |
      | kavi     | kavi123  | Invalid Login |

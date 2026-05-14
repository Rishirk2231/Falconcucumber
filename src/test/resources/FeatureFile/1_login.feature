Feature: Login Functionality for falcon

Scenario Outline: Login with users
  Given user is on login page
  When user enters username "<username>"
  And user enters password "<password>"
  Then user clicks submit button
  And user clicks submit button and status is "<status>"

Examples:
  | username   | password  | status  |
  | 7639975100 | @Ruban01  | Active  |

Feature: Login functionality

  Scenario: Successful login
    Given the user is on the Sauce Demo login page
    When the user enters username "standard_user" and password "secret_sauce"
    And clicks the login button
    Then the user should be redirected to the inventory page

  Scenario: Invalid login
    Given the user is on the Sauce Demo login page
    When the user enters username "wrong_user" and password "wrong_pass"
    And clicks the login button
    Then an error message "Epic sadface: Username and password do not match any user in this service" should be displayed

Feature: Login

  @Sanity @TC001 @Login
  Scenario Outline: Valid login credentials
    When user enters credentials "<Username>" and "<Password>"
    Then click on the eye icon
    Then Verify the password is visible
    And login button should be enabled for valid credentials
    And user clicks on the login button
    Then user successfully logged in.


    Examples:
      | Username             | Password   |
      | superadmin@gmail.com | Admin@1234 |


  @Sanity @TC002 @Login
  Scenario Outline: InValid username and valid password credentials
    When user enters credentials "<Username>" and "<Password>"
    Then click on the eye icon
    Then Verify the password is visible
    And Login button should be disabled and not clickable
    Then user will get invalid username error message and login fails.

    Examples:
      | Username | Password   |
      | a        | Admin@1234 |


  @Sanity @TC003 @Login
  Scenario Outline: Valid username and invalid password credentials
    When user enters credentials "<Username>" and "<Password>"
    Then click on the eye icon
    Then Verify the password is visible
    And Login button should be disabled and not clickable
    Then user will get invalid password error message and login fails.

    Examples:
      | Username             | Password |
      | superadmin@gmail.com | admin@1  |


  @Sanity @TC004 @Login
  Scenario Outline: InValid username and invalid password credentials
    When user enters credentials "<Username>" and "<Password>"
    Then click on the eye icon
    Then Verify the password is visible
    And Login button should be disabled and not clickable

    Then user will get invalid username and invalid password error message.

    Examples:
      | Username | Password |
      | cr       | admin@12 |











Feature: Forgot

    
     @Sanity @Forgotpassword @TC001
    Scenario: User should be taken to forgot password page
    When user clicks on forgot password
    Then User should be taken to forgot password page
    
    @tag
    Scenario Outline: Valid registered email id
    When user clicks on forgot password
    When user enters valid emailid "<Emailid>"
    And click verify button
    And verify user is in forgot password page
    Then User should get reset link sent to ur mail id success message.
    
        Examples:
          | Emailid                  |
          | abi@mailinator.com       |
          
       @tag
    Scenario Outline: Valid registered email id
    When user clicks on forgot password
    When user enters valid emailid "<Emailid>"
    And click verify button
    And Open mailinator and enter valid mailid "<MailID>"
    And Open the received mail and click on the reset password
    Then User should get reset link sent to ur mail id success message.
    
        Examples:
          | Emailid                  |MailID|
          | abi@mailinator.com       |abi   |
               
    
    @tag
    Scenario: User try to reset password through rest password link
    Given user navigates to gmail
    When User clicks on rest password link "<Inboxmail>"
    And User is navigated to reset password page.
    
    
    @tag
    Scenario: Reset password Page
    Given user is on the reset password page
    When user enters valid old password as newpassword"<oldpassword>" and confirm new password "<oldpassword>"
    And click on change password button
    And User gets 
      
      @tag
    Scenario Outline: Reset Password Page
    Given user is on the reset password page
    When user enters valid new password "<Newpassword>" and confirm new password"<Confirmnewpassword>"
    And click on change password button
    And Gets changed password successfull message
    
     Examples:
      | Newpassword  |            | Confirmnewpassword  |
      |              |            |                     |
      
      
      
Feature: Whatsapptemplate
   
       @Sanity @Whatsapptemplate
    Scenario Outline: User creates a new template and submit for Approval to Approver with just text.
    When user login to application as Admin and navigates to settings page
    And Selects Rules setup and clicks on "<Level>" setup and updates the changes.
    Then logs out
    When user enters credentials "<Username>" and "<Password>"
    And user clicks on the login button
    Then user successfully logged in.
    And clicks on create new template "<New Template>", and taken template creation page.
    And User selects "<Template category>", "<Template Type>", "<Message Language>"
    And Users types "<Message Body>".
    Then User clicks on Submit for Approval button.
    Then User selects "<Approver>" and "<Priority Type>" and clicks on submit button.
    Then Validate whether created template is submitted for Approval Successfully.
    Then Validate whether "<Status>" of submitted for Approval template is showing pending.
    


    Examples:
      | Level   | Username                      | Password    | New Template   | Template category| Template Type| Message Language   |upload from librabry| Message Body                                                                                                                                              | Approver                    |  Priority Type| Status|
      | Level 1 |creator@mailinator.com         | Admin@1234  | template_      | Authentication   | Interactive  | English            |image.jpg           | Hi+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Track your order here:+We hope you love your gear!  | approver@mailinator.com |  Medium       | pending|                                                    
  
    @Sanity @Whatsapptemplate 
    Scenario Outline: User creates a new template and submit for Approval to Approver with Image.

    When user enters credentials "<Username>" and "<Password>"
    And user clicks on the login button
    Then user successfully logged in.
    And clicks on create new template "<New Template>", and taken template creation page.
     And User selects "<Template category>", "<Template Type>", "<Message Language>"
     And User selects header option "<Header>"
    And user cliks on "<upload from librabry>" and uploads an image.
    And Users types "<Message Body>".
    Then User clicks on Submit for Approval button.
    Then User selects "<Approver>" and "<Priority Type>" and clicks on submit button.
    Then Validate whether created template is submitted for Approval Successfully.
    Then Validate whether "<Status>" of submitted for Approval template is showing pending.
    


    Examples:
      | Level   | Username                      | Password    | New Template   | Template category| Template Type| Message Language  | Header  |upload from librabry| Message Body                                                                                                                                                                      | Approver                    |  Priority Type| Status|
      | Level 1 |creator@mailinator.com         | Admin@1234  | template_      | Authentication   | Interactive  | English           |  Image  |image2.jpg           | Hi+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Estimated delivery:+Track your order here:+We hope you love your gear!  | approver@mailinator.com     |  Medium       | pending|                                     
      
      Scenario Outline: User saves a new template and checks its draft status
    When user enters credentials "<Username>" and "<Password>"
    And user clicks on the login button
    Then user successfully logged in.
    And clicks on create new template "<New Template>", and taken template creation page.
    And User selects "<Template category>", "<Template Type>", "<Message Language>"
     And User selects header option "<Header>" 
     And user cliks on "<upload from librabry>" and uploads an image.
    And Users types "<Message Body>".
    Then clicks on Save button and check the validation message.
    And User navigates to Folder section
    Then Validate whether saved template is showing in folder section and click on that template open view.
    Then Validate whether "<Status>" of saved template is showing Draft status.
    
    Examples:
      | Username                      | Password    | New Template   | Template category| Template Type| Message Language  | Header  | upload from librabry | Message Body                                                                                                                                                                       | Status|
      |creator@mailinator.com         | Admin@1234  | template_      | Authentication   | Interactive  | English           |  Image   |cover.jpg            |Hi+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Estimated delivery:+Track your order here:+We hope you love your gear!  | draft  |             
    
  
  @Sanity @Whatsapptemplate @imp
    Scenario Outline: User creates a new template and submit for Approval with just (text) to Reviewer and Approver.
    When user login to application as Admin and navigates to settings page
    And Selects Rules setup and clicks on "<Level>" setup and updates the changes.
    Then logs out
    When user enters credentials "<Username>" and "<Password>"
    And user clicks on the login button
    Then user successfully logged in.
    And clicks on create new template "<New Template>", and taken template creation page.
    And User selects "<Template category>", "<Template Type>", "<Message Language>"
    And Users types "<Message Body>".
    Then User clicks on Submit for Approval button.
    Then User selects "<Reviewer>" dropdown.
    Then User selects "<Approver>" and "<Priority Type>" and clicks on submit button.
    Then Validate whether created template is submitted for Approval Successfully.
    Then Validate whether "<Status>" of submitted for Approval template is showing pending.
    


    Examples:
      | Level       | Username                      | Password    | New Template   | Template category| Template Type| Message Language   |upload from librabry| Message Body                                                                                                                                                                   |             Reviewer               | Approver                    |  Priority Type| Status|
      | Level 1 & 2 |creator@mailinator.com         | Admin@1234  | template_      | Authentication   | Interactive  | German            |image.jpg           | Hi+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Estimated delivery:+Track your order here:+We hope you love your gear!|     reviewer@mailinator.com        | approver@mailinator.com           |  Medium       | pending|                                              
    
  #  Scenario Outline: User edits a saved template and validates the updates
#  When user enters credentials "<Username>" and "<Password>"
 #   And user clicks on the login button
 #   Then user successfully logged in.
 #   And clicks on create new template "<New Template>", and taken template creation page.
 #   And User selects "<Template category>", "<Template Type>", "<Message Language>", "<Header>"
 #   And Users types "<Message Body>".
 #   Then clicks on Save button and check the validation message.
  #  And User navigates to Folder section
 #   Then Validate whether saved template is showing in folder section and click on that template open view.
 #   Then Validate whether "<Status>" of saved template is showing Draft status.
 #   And User clicks on three dot and selects edit button on that saved template.
  #  And User changes "<Update Template category>", "<Update Template Type>", "<Update Message Language>", "<Update Header>" and "<Update Message Body>"
 #   Then clicks on Save button and check the validation message.
 #   And User navigates to Folder section
 #   Then Validate whether saved template is showing in folder section and click on that template open view.
 #   And User clicks on three dot and selects edit button on that saved template.
 #   Then Validates whether the updated changes are showing correctly.
    
    
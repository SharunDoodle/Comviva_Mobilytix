Feature: WhatsappApprover

@Sanity @Whatsapptemplate
    Scenario Outline: User creates a new template and submit for Approval with just (text) and Approver approves it.
      When user login to application as Admin and navigates to settings page
      And Selects Rules setup and clicks on "<Level>" setup and updates the changes.
      Then logs out
      When user enters credentials "<Username>" and "<Password>"
      And user clicks on the login button

      And clicks on create new template "<New Template>", and taken to template creation page.
      And User selects "<Template category>", "<Template Type>", "<Message Language>"
            
      And Users types "<Message Body>".
      Then User clicks on Submit for Approval button.
      Then User selects "<Approver>" and "<Priority Type>" and clicks on submit button.
      Then Validate whether "<Status>" of submitted for Approval template is showing pending.
      And logs out
      And logs in as approver "<ApproverUsername>" with "<ApproverPassword>"
      And clicks on notification icon
      And selects the newly received template
      Then adds comment "<Approval Comment>" and approves the template
      And logs out
      When user enters credentials "<Username>" and "<Password>"
      And user clicks on the login button
      Then user successfully logged in.
      And user finds the approved template which was approved by the Approver "<Status>" and validates template name and the status
      And Clicks on open view button to view that template.
    
    
    


    Examples:
     | Level    | Username                      | Password    | New Template   | Template category| Template Type| Message Language    | Header  | Message Body                                                                                                                                                                        | Approver                    |  Priority Type  | Status   | ApproverUsername        | ApproverPassword | Approval Comment                          |Status|
      | Level 1 | creator@mailinator.com         | Admin@1234  | template_      | Utility          | Pre-Approved  | English           |  Text   | Hiiiii+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Estimated delivery:+Track your order here:+We hope you love your gear$$$$$$$!  | approver@mailinator.com     |  High         | pending|   approver@mailinator.com | Admin@1234       |  Template meets all guidelines. Approved. |approved|  
      
      
      @Sanity @Whatsapptemplate @Runthis
    Scenario Outline: User creates a new template and submit for Approval with (Image) and Approver approves it.
      When user login to application as Admin and navigates to settings page
      And Selects Rules setup and clicks on "<Level>" setup and updates the changes.
      Then logs out
      When user enters credentials "<Username>" and "<Password>"
      And user clicks on the login button

      And clicks on create new template "<New Template>", and taken to template creation page.
      And User selects "<Template category>", "<Template Type>", "<Message Language>"
      And User selects header option "<Header>"
      And user cliks on "<upload from librabry>" and uploads an image.      
      And Users types "<Message Body>".
      Then User clicks on Submit for Approval button.
      Then User selects "<Approver>" and "<Priority Type>" and clicks on submit button.
      Then Validate whether "<Status>" of submitted for Approval template is showing pending.
      And logs out
      And logs in as approver "<ApproverUsername>" with "<ApproverPassword>"
      And clicks on notification icon
      And selects the newly received template
      Then adds comment "<Approval Comment>" and approves the template
      And logs out
      When user enters credentials "<Username>" and "<Password>"
      And user clicks on the login button
      Then user successfully logged in.
      And user finds the approved template which was approved by the Approver "<Status>" and validates template name and the status
      And Clicks on open view button to view that template.
    
    
    


    Examples:
     | Level    | Username                      | Password    | New Template   | Template category| Template Type| Message Language    | Header  |upload from librabry | Message Body                                                                                                                                                                                 | Approver                    |  Priority Type  | Status   | ApproverUsername        | ApproverPassword | Approval Comment                          |Status|
      | Level 1 | creator@mailinator.com         | Admin@1234  | template_      | Utility          | Pre-Approved  | English           |  Image   | image2.jpg         | Hiiiii+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Estimated delivery:+Track your order here:+We hope you love your gear! IMAGE  | approver@mailinator.com     |  High         | pending|   approver@mailinator.com   | Admin@1234       |  Template meets all guidelines. Approved. |approved|  
      
      
      
      @Sanity @Whatsapptemplate
    Scenario Outline: User creates a new template and submit for Approval with just (text) to Reviewer and Approver.
      When user login to application as Admin and navigates to settings page
      And Selects Rules setup and clicks on "<Level>" setup and updates the changes.
      Then logs out
      When user enters credentials "<Username>" and "<Password>"
      And user clicks on the login button

      And clicks on create new template "<New Template>", and taken to template creation page.
      And User selects "<Template category>", "<Template Type>", "<Message Language>"
            
      And Users types "<Message Body>".
      Then User clicks on Submit for Approval button.
       Then User selects "<Reviewer>" dropdown.
      Then User selects "<Approver>" and "<Priority Type>" and clicks on submit button.
      Then Validate whether "<Status>" of submitted for Approval template is showing pending.
      And logs out
      And logs in as Reviewer "<ReviewerUsername>" with "<ReviewerPassword>"
      And clicks on notification icon
      
      And logs in as approver "<ApproverUsername>" with "<ApproverPassword>"
      And clicks on notification icon
      And selects the newly received template
      Then adds comment "<Approval Comment>" and approves the template
      And logs out
      When user enters credentials "<Username>" and "<Password>"
      And user clicks on the login button
      Then user successfully logged in.
      And user finds the approved template which was approved by the Approver "<Status>" and validates template name and the status
      And Clicks on open view button to view that template.
    
    
    


    Examples:
      | Level       | Username                      | Password    | New Template   | Template category| Template Type| Message Language    | Header  | Message Body                                                                                                                                                                        | Approver                    |  Priority Type  | Status   | ApproverUsername        | ApproverPassword | Approval Comment                          |Status|
      | Level 1 & 2 | creator@mailinator.com         | Admin@1234  | template_      | Utility          | Pre-Approved  | English           |  Text   | Hiiiii+Thank you for your purchase with Nike!+Your order+has been confirmed.+We’re preparing it for shipment.+Estimated delivery:+Track your order here:+We hope you love your gear$$$$$$$!  | approver@mailinator.com     |  High         | pending|   approver@mailinator.com | Admin@1234       |  Template meets all guidelines. Approved. |approved|  
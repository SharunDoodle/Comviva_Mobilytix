Feature: Admin
   
       @Sanity @Admin @Role1
    Scenario Outline: User creates a new Role
    When Admin login in to Application and navigates to settings page
    And clicks on "<Role>", and add new role
    And Admin enters "<RoleName>" and "<RoleDescribtion>"
    Then Admin clicks on save button.
    Then Validate whether new role"<RoleName>" is created Successfully.


    Examples:
      | Role      | | RoleName       |  |RoleDescribtion     |
      | Roles     | | Creator8       |  |I am the Creator8 |
        
        @Sanity @Admin @Test @Role
  Scenario Outline: Admin uses role filter to sort by today date and validate the list

    When Admin login in to Application and navigates to settings page
    And clicks on role filter icon
    And Admin enters Creation At calendar field
    Then Admin clicks on Apply button.
    Then Validate the roles list is showing only todays date users list .
    
 
       @Sanity @Admin @Test @User
  Scenario Outline: User creates a New User

    When Admin login in to Application and navigates to settings page
    And clicks on "<users>", and clicks on Add new user
    And Admin enters "<First Name>", "<Last Name>", "<Emplyee ID>", and "<Email>"
    And Admin selects permission
    Then Admin clicks on save button1.
    Then Validate whether New user is successfully created.


    Examples:
     | users   | | First Name      | Last Name | |Emplyee ID|  |Email                | 
     | Users   | |Creator four    | Comviva   | | 46       |  |Creator4@mailinator.com | 
      
      @Sanity @Admin @Test @User
  Scenario: Admin uses user filter to sort by today date and validate the list

    When Admin login in to Application and navigates to settings page
    And clicks on user filter icon
    And Admin enters Added From calendar field
    Then Admin clicks on Apply button.
    Then Validate the roles list is showing only todays date users list.
    
   
      
      
      
      
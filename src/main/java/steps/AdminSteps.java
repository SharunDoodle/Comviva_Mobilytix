package steps;


import org.openqa.selenium.By;

import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdminPage;


public class AdminSteps {

	
	AdminPage admin = new AdminPage();

	
	@When("Admin login in to Application and navigates to settings page")
	public void admin_login_in_to_application_and_navigates_to_settings_page() throws InterruptedException {
	    admin.Loginsuccess();
	    admin.Settings();
	     
	}

	@When("clicks on {string}, and add new role")
	public void clicks_on_and_add_new_role(String string) throws InterruptedException {
		Thread.sleep(2000);
		admin.tablist(string);
		Thread.sleep(2000);
		admin.newrole();
		Thread.sleep(2000);
		
	}
	
	@When("Admin enters {string} and {string}")
	public void admin_enters_and(String string, String string2) throws InterruptedException {
	    admin.rolename(string);
	    Thread.sleep(2000);
	    admin.roledescrip(string2);
	    Thread.sleep(2000);
	    
	}
	
	@When("clicks on {string}, and clicks on Add new user")
	public void clicks_on_and_clicks_on_Add_new_user(String string) throws InterruptedException {
		Thread.sleep(2000);
		admin.tablist(string);
		Thread.sleep(2000);
		Thread.sleep(2000);
		admin.Newuser();
		Thread.sleep(2000);
	}

	@When("clicks on role filter icon")
	public void clicks_on_role_filter_icon() {
	    
	}

	@When("Admin enters Creation At calendar field")
	public void admin_enters_creation_at_calendar_field() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Admin clicks on Apply button.")
	public void admin_clicks_on_apply_button() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Validate the roles list is showing only todays date users list .")
	public void validate_the_roles_list_is_showing_only_todays_date_users_list() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("clicks on user filter icon")
	public void clicks_on_user_filter_icon() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@When("Admin enters Added From calendar field")
	public void admin_enters_added_from_calendar_field() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}




	@Then("Admin clicks on save button.")
	public void admin_clicks_on_save_button() throws InterruptedException {
		admin.Save();
	    Thread.sleep(2000);
	    admin.closee();
		Thread.sleep(3000);
	}

	@Then("Validate whether New Role is created Successfully.")
	public void validate_whether_new_role_is_created_successfully() throws InterruptedException {
		Thread.sleep(2000);
		admin.newroleadded();
	    Thread.sleep(2000);
	    
	}


	
	@When("Admin enters {string}, {string}, {string}, and {string}")
	public void admin_enters_and(String string, String string2, String string3, String string4) throws InterruptedException {
		Thread.sleep(2000);
		admin.firstName(string);
		Thread.sleep(2000);
	    admin.lastName(string2);
	    Thread.sleep(2000);
	    admin.employeeid(string3);
	    
	    admin.emailid(string4);
	    Thread.sleep(3000);
	    admin.role();
	    Thread.sleep(3000);
	    admin.rolelist();
	    Thread.sleep(2000);
	}

	@When("Admin selects permission")
	public void admin_selects_permission() throws InterruptedException {
		 Thread.sleep(3000);
		 admin.scroll();
		admin.whatsapp();
		
	}

	@Then("Admin clicks on save button1.")
	public void admin_clicks_on_save_button1() throws InterruptedException {
		 Thread.sleep(3000);
		 admin.Save();
		 Thread.sleep(3000);
		 
	}
	
	@Then("Validate whether new role{string} is created Successfully.")
	public void validate_whether_new_role_is_created_successfully(String string8) throws InterruptedException {
		Thread.sleep(3000);
		admin.Rolenamecolumn(string8);
		Thread.sleep(3000);
	}

	@Then("Validate whether New user is successfully created.")
	public void validate_whether_new_user_is_successfully_created() {
	   
	}


	/*@Then("Validate whether New user is successfully created.")
	public void validate_whether_new_user_is_successfully_created() {
	    
	}
	*/
	


}


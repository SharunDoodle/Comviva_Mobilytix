package steps;

import org.testng.Assert;

import common.RandomGenerator;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.AdminPage;
import pages.WhatsapptemplatePage;



public class WhatsapptemplateSteps {

	
	WhatsapptemplatePage what = new WhatsapptemplatePage();
	
	AdminPage admin = new AdminPage();
	
	@When("user login to application as Admin and navigates to settings page")
	public void user_login_to_application_as_admin_and_navigates_to_settings_page() throws InterruptedException {
		admin.Loginsuccess();
	    admin.Settings();
	    Thread.sleep(3000);
	   
	    
	}

	@When("Selects Rules setup and clicks on {string} setup and updates the changes.")
	public void selects_rules_setup_and_clicks_on_setup_and_updates_the_changes(String string) throws InterruptedException{
		what.rulessetup();
		what.chooselevel(string).click();
		Thread.sleep(3000);
		what.scrollRuleSetup();
		Thread.sleep(3000);
		what.updatebutton.click();
		Thread.sleep(3000);
		
	}
	
	
	@When("clicks on create new template {string}, and taken template creation page.")
	public void clicks_on_create_new_template_and_taken_template_creation_page(String templateName) throws InterruptedException {
		Thread.sleep(3000);
		what.Createnewtemplate();
	    Thread.sleep(3000);
	    templateName = templateName + RandomGenerator.generateRandomString(3);
	    what.entertemplatename(templateName);    

	    Thread.sleep(3000);
		what.createtemplbutton();
		Thread.sleep(3000);
		
   
	}

	@When("User selects {string}, {string}, {string}")
	public void user_selects_and(String string, String string2, String string3) throws InterruptedException {
		Thread.sleep(3000);
		what.templatecategodroplist(string);
		Thread.sleep(4000);
		what.templatetypedropdown(string2);
		Thread.sleep(3000);
		what.messagelanguagedropdown(string3);
		Thread.sleep(3000);
		
	}
	
	@When("User selects header option {string}")
	public void User_selects_header_option(String string) throws InterruptedException {
	what.headerdrop.click();
	Thread.sleep(3000);
	what.headerdropdownlist(string);
	Thread.sleep(3000);
	}
	
	@Then("user cliks on {string} and uploads an image.")
	public void user_cliks_on_and_uploads_an_image(String string) throws InterruptedException{
		Thread.sleep(5000);
		what.uploadImage(string);
	}
	
	
	@Then("Users types {string}.")
	public void users_types(String string) throws InterruptedException {
		what.scroll();
		Thread.sleep(3000);	
	   what.messagebody(string);	
	    Thread.sleep(9000);
	   
	}

	@Then("User clicks on Submit for Approval button.")
	public void user_clicks_on_submit_for_approval_button() throws InterruptedException {
		Thread.sleep(3000);
		what.scrollmore();
		Thread.sleep(3000);
		what.savebutton();
		Thread.sleep(3000);
		what.submitforapproval();
		
	}

	@Then("User selects {string} and {string} and clicks on submit button.")
	public void user_selects_and_and_clicks_on_submit_button(String string, String string2) throws InterruptedException {
		Thread.sleep(3000);
		what.getPriorityByText(string2).click();
		Thread.sleep(2000);
		what.selectapproverdropdown(string);
		Thread.sleep(3000);
		what.submitbutton();
		Thread.sleep(3000);
	}
	
	@Then("User selects {string} dropdown.")
	public void User_selects_dropdown(String string) throws InterruptedException {
	what.selectreviewerdropdown(string);
	}

	@Then("Validate whether created template is submitted for Approval Successfully.")
	public void validate_whether_created_template_is_submitted_for_approval_successfully() throws InterruptedException {
		
	
		
	}
	
	@Then("Validate whether {string} of submitted for Approval template is showing pending.")
	public void validate_whether_of_submitted_for_approval_template_is_showing_pending(String string) throws InterruptedException {
	    what.whatsappbreadcrumb();
		what.templatenamefolderlist(string);
	}

	@Then("clicks on Save button and check the validation message.")
	public void clicks_on_save_button_and_check_the_validation_message() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("User navigates to Folder section")
	public void user_navigates_to_folder_section() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Validate whether saved template is showing in folder section and click on that template open view.")
	public void validate_whether_saved_template_is_showing_in_folder_section_and_click_on_that_template_open_view() {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}

	@Then("Validate whether {string} of saved template is showing Draft status.")
	public void validate_whether_of_saved_template_is_showing_draft_status(String string) {
	    // Write code here that turns the phrase above into concrete actions
	    throw new io.cucumber.java.PendingException();
	}
}

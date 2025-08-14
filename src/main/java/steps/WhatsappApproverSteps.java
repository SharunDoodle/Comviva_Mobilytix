package steps;

import common.RandomGenerator;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.WhatsappApproverPage;
import pages.WhatsapptemplatePage;

public class WhatsappApproverSteps {

	WhatsappApproverPage approver = new WhatsappApproverPage();
	
	@When("clicks on create new template {string}, and taken to template creation page.")
	public void clicks_on_create_new_template_and_taken_to_template_creation_page(String templateName) throws InterruptedException {
		WhatsapptemplatePage temp = new WhatsapptemplatePage();
		Thread.sleep(3000);
		temp.Createnewtemplate();
		Thread.sleep(3000);

	    templateName = templateName + RandomGenerator.generateRandomString(3);
	    approver.entertemplatename(templateName);    

	    Thread.sleep(3000);
		temp.createtemplbutton();
		 Thread.sleep(3000);
	}
		
	
	
	@And("logs out")
	public void logs_out() throws InterruptedException {
		Thread.sleep(3000);
		approver.signoutbutton();
	   Thread.sleep(3000);
	}

	@And("logs in as approver {string} with {string}")
	public void logs_in_as_approver_with(String string, String string2) throws InterruptedException {
		 Thread.sleep(3000);
	    approver.Approverusernameenter(string);
	    approver.Approverpasswordenter(string2);
	    Thread.sleep(3000);
	    approver.loginbutt();
	    
	    
	}

	@And("clicks on notification icon")
	public void clicks_on_notification_icon() throws InterruptedException {
		Thread.sleep(3000);
		approver.Notificationbutton();
		Thread.sleep(3000);
	}

	@And("selects the newly received template")
	public void selects_the_newly_received_template() throws InterruptedException {
		Thread.sleep(3000);
		approver.viewbuttonclick();
		Thread.sleep(3000);
	}

	@Then("adds comment {string} and approves the template")
	public void adds_comment_and_approves_the_template(String string) throws InterruptedException {
	    approver.Addcomment();
	    approver.Addcommenttextbox(string);
	    Thread.sleep(3000);
	    approver.Approvebuttonclick();
	    Thread.sleep(3000);
	    approver.Yesbuttonclick();
	    Thread.sleep(5000);
	    
	}

	@Then("user finds the approved template which was approved by the Approver {string} and validates template name and the status")
	public void user_finds_the_approved_template_which_was_approved_by_the_Approver_and_validates_template_name_and_the_status(String string) throws InterruptedException {
		approver.templatenamefolderlist(string);
		Thread.sleep(5000);
		//approver.openview();
		//Thread.sleep(8000);
	}

	@Then("Clicks on open view button to view that template.")
	public void clicks_on_open_view_button_to_view_that_template() {
	   
	}

}

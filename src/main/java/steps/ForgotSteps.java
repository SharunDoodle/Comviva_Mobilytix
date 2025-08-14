package steps;

import org.apache.commons.logging.Log;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import pages.ForgotPage;

public class ForgotSteps {
	
	ForgotPage forgot = new ForgotPage();


    @When("user clicks on forgot password")
    public void user_clicks_on_forgot_password() {
    	forgot.ClickForgotPassword();
    }
    @Then("User should be taken to forgot password page")
    public void user_should_be_taken_to_forgot_password_page() throws InterruptedException {
    	forgot.VerifyForgotPasswordPage();
    }

    @When("user enters valid emailid {string}")
    public void user_enters_valid_emailid(String email) {
    	
    }

    @When("click verify button")
    public void click_verify_button() {
    	
    }

    @When("verify user is in forgot password page")
    public void verify_user_is_in_forgot_password_page() {
    	
    }

    @Then("User should get reset link sent to ur mail id success message")
    public void user_should_get_reset_link_sent_success_message() {
    	
    }
    
	
//	@Given("user is on the reset password page")
//	public void user_is_on_the_reset_password_page() {
//	    // Write code here that turns the phrase above into concrete actions
//	    throw new io.cucumber.java.PendingException();
//	}
//	@When("user enters valid new password {string} and confirm new password\"\"")
//	public void user_enters_valid_new_password_and_confirm_new_password(String string) {
//	    // Write code here that turns the phrase above into concrete actions
//	    throw new io.cucumber.java.PendingException();
//	}
//	@When("click on change password button")
//	public void click_on_change_password_button() {
//	    // Write code here that turns the phrase above into concrete actions
//	    throw new io.cucumber.java.PendingException();
//	}
//	@When("Gets changed password successfull message")
//	public void gets_changed_password_successfull_message() {
//	    // Write code here that turns the phrase above into concrete actions
//	    throw new io.cucumber.java.PendingException();
//	}
}

package steps;

import static common.BaseUtil.driver;
//import static common.BaseUtil.getDriver;
//import static common.BaseUtil.getDriver;

import org.openqa.selenium.WebDriver;

import common.BaseUtil;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;
import pages.LoginPage;

public class LoginSteps {

    LoginPage login = new LoginPage();


    @When("user enters credentials {string} and {string}")
    public void user_enters_credentials_and(String Name, String Pass) throws InterruptedException {
        login.enterPassword(Pass);
    	login.enterUserName(Name);
    }

    @When("login button should be enabled for valid credentials")
    public void login_button_should_be_enabled_for_valid_credentials() throws InterruptedException {
        login.enabledloginbutton();
    }


    @When("user clicks on the login button")
    public void user_clicks_on_the_login_button() throws InterruptedException {
        login.clickSubmitbtn();
    }


    @Then("user will get invalid username error message and login fails.")
    public void user_will_get_invalid_username_error_message_and_login_fails() throws Exception {
        login.verifyErrormessage();
    }

    @Then("user successfully logged in.")
    public void user_successfully_logged_in() {
        login.LoginSuccessfull();

    }


    @Then("user will get invalid password error message and login fails.")
    public void user_will_get_invalid_password_error_message_and_login_fails() {
        login.Invalidpassword();
    }

    @Then("user will get invalid username and invalid password error message.")
    public void user_will_get_invalid_username_and_invalid_password_error_message() throws Exception {
        login.verifyErrormessage();
    }

    @Then("Login button should be disabled and not clickable")
    public void login_button_should_be_disabled_and_not_clickable() throws InterruptedException {
        login.Loginbuttonisdisabled();

    }


    @Then("click on the eye icon")
    public void clickOnTheEyeIcon() throws InterruptedException {
        login.ClickEyeIcon();
    }

    @Then("Verify the password is visible")
    public void verify_the_password_is_visible() {
       login.VerifyHiddenPassword();
    }
}

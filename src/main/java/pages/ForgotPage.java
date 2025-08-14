package pages;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class ForgotPage extends BasePage{

	public ForgotPage() {
        super();
        
      }
	
	//Forgot Password Page
	@FindBy(xpath = "//*[text()='Forgot Password?']")
	public WebElement forgotpasswordbutton;
	
	@FindBy(xpath = "//input[@name='email']")
	public WebElement forgotemailid;
	
	@FindBy(xpath = "//input[@name='email']")
	public WebElement forgotverifybutton;
	
	@FindBy (xpath = "//*[text()='An email has been sent to your registered mail id for resetting your password.']")
	public WebElement resetpasswordsuccessmessage;
	
	//Mailinator Flow
	
	@FindBy(id = "search")
	public WebElement searchmail;
	
	@FindBy(xpath = "//*[text()='GO']")
	public WebElement gobutton;
	
	//Mailinator Inbox
	
	@FindBy(xpath = "//tr[@ng-repeat='email in emails'][1]")
	public WebElement inboxmail;
	
	public void enterUserName(String emailid) {
        highlightElement(driver,forgotemailid);
        sendKeys(forgotemailid,emailid);
	}
//	public void 
//	String grabtext = resetpasswordsuccessmessage.getText();
//	
//	String abi = grabtext.split("password.")[1];
//	String Actual = abi;
//	String Expected = LoginPageBasics.Username();

	public void ClickForgotPassword() {
		highlightElement(driver,forgotpasswordbutton );
		click(forgotpasswordbutton);
	}

	public void VerifyForgotPasswordPage() throws InterruptedException {
		boolean flag;
		String url=driver.getCurrentUrl();
		
		if(url.contains("forgot-password")) {
			flag=true;
		}else {
			flag=false;
		}
		Assert.assertTrue(flag);	
	}
	
	}
	


package pages;

import common.BaseComponent;
import common.BaseUtil;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

import static common.BaseComponent.*;
import static common.BaseUtil.driver;

public class LoginPage extends BasePage {
    public LoginPage() {
        super();
    }
    @FindBy(name = "userName")
    public WebElement userName;

    @FindBy(name = "password")
    public WebElement password;

    @FindBy(xpath = "//input[@name='password']/following-sibling::img")
    public WebElement EyeIcon;

    @FindBy(css = "button[type='submit']")
    public WebElement Loginbutton;

    @FindBy(xpath = "//span[.='Invalid username, please check!']")
    public WebElement errorInvalidusername;

    @FindBy(xpath = "//div[.='Logged in successfully'][@role='alert']")
    public WebElement LoginSuccess;

    @FindBy(xpath = "//div[.='Wrong Password. Please Try Again!'][@role='alert']")
    public WebElement errorInvalidpassword;

    @FindBy(xpath = "//span[@class='truncate']")
    public WebElement LoginButton;

    @FindBy(xpath = "//button[@disabled]")
    public WebElement DisabledLoginButton;

    @FindBy(xpath = "//img[@alt='logo']")
    public WebElement ProfileIcon;



    public void enterUserName(String Name) {
        highlightElement(driver,userName);
        sendKeys(userName,Name);

    }
    public void enterPassword(String pass) throws InterruptedException{
        highlightElement(driver,password);
        sendKeys(password,pass);
    }
    public void clickSubmitbtn() throws InterruptedException{
       highlightElement(driver,Loginbutton);
        click(Loginbutton);
    }

    public void LoginSuccessfull() {
        waitVisibility(LoginSuccess);
        highlightElement(driver,LoginSuccess);
        String	Actual = LoginSuccess.getText();
        System.out.println(Actual);
        String  Expected = "Logged in successfully";
        Assert.assertEquals(Actual, Expected);
        highlightElement(driver,ProfileIcon);
        isDisplayed(ProfileIcon);
        unhighlightElement(driver,ProfileIcon);

    }

    public void Invalidpassword() {
        highlightElement(driver,errorInvalidpassword);
        String	Actual = errorInvalidpassword.getText();
        unhighlightElement(driver,errorInvalidpassword);
        String  Expected= "Wrong Password. Please Try Again!";
        Assert.assertEquals(Actual, Expected);
    }

    public void Loginbuttonisdisabled() {
        waitVisibility(DisabledLoginButton);
        Assert.assertTrue(isDisplayed(DisabledLoginButton));
    }

    public void verifyErrormessage() throws Exception {
        boolean flag=false;
        highlightElement(driver,errorInvalidusername);
        String error = errorInvalidusername.getText();
        unhighlightElement(driver,errorInvalidusername);
        if(error.equalsIgnoreCase("Invalid username, please check!")) {
            flag=true;
        }
        Assert.assertTrue(flag);
    }

    public void ClickEyeIcon() throws InterruptedException {
        System.out.println(password.getText());
click(EyeIcon);
        System.out.println(password.getText());


    }

    public void VerifyHiddenPassword() {
        boolean flag=false;
        if (password.getAttribute("type").equalsIgnoreCase("text")) {
            flag=true;
        }
        Assert.assertTrue(flag);
    }
    public void enabledloginbutton() throws InterruptedException{
        highlightElement(driver,Loginbutton);
         
   Assert.assertTrue(Loginbutton.isEnabled(), "Submit button should not be clickable");
}
}

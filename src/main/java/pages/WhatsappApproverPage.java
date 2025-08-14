package pages;

import java.util.List;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class WhatsappApproverPage extends BasePage {
    public WhatsappApproverPage() {
        super();
   
    } 


    
    @FindBy(xpath = "//input[@placeholder='Enter Template Name']")
    public static WebElement templatename;
    
    @FindBy(xpath ="//div[@class='my-2 flex items-center justify-between']//span")
    public List<WebElement> folderlist;
    
    @FindBy(xpath = "//div[@class='my-2 flex items-center justify-between']//p")
    public WebElement templatestatus;
        
    @FindBy(xpath =  "//div//span[.='Sign Out']")
    public WebElement Signout;
    
    @FindBy(xpath = "//button[.='Logout']")
    public WebElement Logout;
    
    @FindBy(name = "userName")
    public WebElement Approverusername;

    @FindBy(name = "password")
    public WebElement Approverpassword;
    
    @FindBy(xpath = "//input[@name='password']/following-sibling::img")
    public WebElement EyeIcon;

    @FindBy(css = "button[type='submit']")
    public WebElement Loginbutton;
    
    @FindBy(xpath = "//img[@alt='notifications']")
    public WebElement notific;
    
    @FindBy(xpath = "//button[.='View']")
    public List<WebElement> viewbutton;

    @FindBy(xpath = "//button//span[.='Add Comments']")
    public WebElement Addcomments;
    
    @FindBy(xpath = "//textarea[@placeholder='Type your comment...']")
    public WebElement Addcommenttextarea;
    
    @FindBy(xpath = "//button//span[.='Submit for Approval']")
    public WebElement Approvebutton;
    
    @FindBy(xpath = "//button//span[.='Reject']")
    public WebElement Rejectbutton;
    
    @FindBy(xpath = "//button//span[.='Yes']")
    public WebElement Yesbutton;
    
    @FindBy(xpath = "//button//span[.='No']")
    public WebElement Nobutton;
    
    @FindBy(xpath ="//img[@alt='open preview']")
    public WebElement creatoropenview;
    

    
    private String storedTemplateName;
    
    public void entertemplatename(String tempname){
    	templatename.sendKeys(tempname);
    	 storedTemplateName = tempname;
    }
    
    public String getStoredTemplateName() {
        return storedTemplateName != null ? storedTemplateName.toLowerCase() : null;
        
    }
       
public void templatenamefolderlist(String tempstatus) throws InterruptedException {
    	
    	Thread.sleep(2000);
    	 for (WebElement list : folderlist)
    		{
        	 
     			if(list.getText().equalsIgnoreCase(getStoredTemplateName()))
     			{
     				String	actual = list.getText();
     				if (templatestatus.getText().contains(tempstatus))
     					
     					Assert.assertTrue(templatestatus.isDisplayed());
     					System.out.println(templatestatus.getText());
     					creatoropenview.click();
     		
     		Assert.assertEquals(actual, getStoredTemplateName());
     		System.out.println(getStoredTemplateName());
     			System.out.println(list.getText());
     				break;
     				
     			}
    		}
     				
     			}
    
    
public void signoutbutton(){
	Signout.click();
	Logout.click();
}

public void Approverusernameenter(String username){
	Approverusername.sendKeys(username);
}

public void Approverpasswordenter(String pass){
	Approverpassword.sendKeys(pass);
}

public void loginbutt() throws InterruptedException{
	EyeIcon.click();
	Thread.sleep(3000);
	Loginbutton.click();
}

public void Notificationbutton(){
	notific.click();

}

public void viewbuttonclick(){
	viewbutton.get(0).click();
}

public void Addcomment(){
	Addcomments.click();
}

public void Addcommenttextbox(String comment){
	Addcommenttextarea.click();
	Addcommenttextarea.sendKeys(comment);
	
}
public void Approvebuttonclick(){
	Approvebutton.click();

}
public void Yesbuttonclick(){
	Yesbutton.click();

}

public void openview(){
creatoropenview.click();
}
}
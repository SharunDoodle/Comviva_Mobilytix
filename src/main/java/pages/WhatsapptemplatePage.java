package pages;

import java.util.List;
import java.util.NoSuchElementException;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class WhatsapptemplatePage extends BasePage {
    public WhatsapptemplatePage() {
        super();
        
    }
    @FindBy(xpath = "//button[text()='Rules Setup']")
    public WebElement Rulessetup;
    
    @FindBy(xpath ="//button//span[.='Update']")
    public WebElement updatebutton;
    
    @FindBy(xpath = "//div[.='Select header type']//input")
    public WebElement headerdrop;

    @FindBy(xpath = "//div[@role='option']")
    public List<WebElement> headerlist;
    
    @FindBy(xpath = "//input[@type='file']")
    public WebElement fileUploadInput;
    
    @FindBy(name = "userName")
    public WebElement userName1;

    @FindBy(name = "password")
    public WebElement password1;

    @FindBy(xpath = "//input[@name='password']/following-sibling::img")
    public WebElement EyeIcon1;

    @FindBy(xpath = "//span[text()='Login']")
    public WebElement Loginbutton1;
    
    @FindBy(xpath = "//*[text()='Create New Template']")
    public WebElement Newtemplate;
    
    @FindBy(xpath = "//input[@placeholder='Enter Template Name']")
    public static WebElement templatename;
    
    @FindBy(xpath = "//*[text()='Continue']")
    public WebElement continuebut;
    
    @FindBy(xpath = "(//div[.='Select a template category'])//input")
    public WebElement templatecategory;

    @FindBy(xpath = "//div[@role='option']")
    public List<WebElement> templatecategorylist;
    
    @FindBy(xpath = "//div[.='Select a template type']//input")
    public WebElement templatetype;

    @FindBy(xpath = "//div[@role='option']")
    public List<WebElement> templatetypelist;

    @FindBy(xpath = "//div[.='Select message language']//input")
    public WebElement messagelanguage;
    
    @FindBy(xpath = "//div[@role='option']")
    public List<WebElement> messagelanguagelist;
    
    @FindBy(xpath = "//div[@contenteditable='true']")
    public WebElement messagebodytext;

    @FindBy(xpath = "//*[@type='button']//b[.='B']")
    public WebElement bold;
    
    @FindBy(xpath ="//*[@type='button']//*[.='Add Variable']")
    public WebElement Addvariable;		
    
    @FindBy(xpath ="//button[.='😊']")
    public WebElement smileybutton;
    
    @FindBy(xpath = "//input[@placeholder='Search']")
    public WebElement smileysearch;


    @FindBy(xpath ="//button[@data-full-name='shopping bags']")
    public WebElement shoppingsmiley;
    
    @FindBy(xpath = "//button[@type='button']//*[.='Submit for Approval']")
    public WebElement submitforapprove;
 
    @FindBy(xpath = "//*[.='Select Approver']//input")
    public WebElement selectapprover;
    
    @FindBy(xpath = "//div[@role='option']")
    public List<WebElement> selectapproverlist;
    
    @FindBy(xpath = "//*[.='Select Reviewer']//input")
    public WebElement selectreviewer;
    
    @FindBy(xpath = "//div[@role='option']")
    public List<WebElement> selectreviewerlist;
    
    @FindBy(xpath = "//div[@class='flex']//a[.='Whatsapp']")
    public WebElement whatsappfolderpage;
    
    @FindBy(xpath ="//div[@class='my-2 flex items-center justify-between']//span")
    public List<WebElement> folderlist;
    
    @FindBy(xpath =  "//button[@type='submit']//span[.='Save']")
    public WebElement savebutton;
    
    @FindBy(xpath ="//button//span[.='Submit']")
    public WebElement Submitbutton;
    
    @FindBy(xpath = "//div[@class='my-2 flex items-center justify-between']//p")
    public WebElement templatestatus;
    
    //Implementations
  
    public void rulessetup(){
    	Rulessetup.click();
    }
    
    public WebElement chooselevel(String level) {
        return driver.findElement(By.xpath("//label[p[contains(text(),'" + level + "')]]//span[@class='radioDot']"));
        
    }
    public WebElement scrollRuleSetup() {
        WebElement scrollElement = driver.findElement(By.xpath("//div[@class='flex-1 overflow-auto mt-5']"));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollBy(0, 700);", scrollElement);
        return scrollElement;
    }
    
    public void uploadImage(String fileName) throws InterruptedException {
        String filePath = System.getProperty("user.dir") + "/src/test/resources/uploadfiles/" + fileName;
        Thread.sleep(3000);
        fileUploadInput.sendKeys(filePath);
        Thread.sleep(3000);
        //\Uploadfiles\image.jpg
    }
    
    
    public void Createnewtemplate(){
    	Newtemplate.click();
    }
    
    private String storedTemplateName;
    
    public void entertemplatename(String tempname){
    	templatename.sendKeys(tempname);
    	 storedTemplateName = tempname;
    }
    
    public String getStoredTemplateName() {
        return storedTemplateName != null ? storedTemplateName.toLowerCase() : null;
        
    }
    
    
    public void createtemplbutton(){
    	continuebut.click();
    }
    
  
    public void templatecategodroplist( String tempcatlist ){
    	templatecategory.click();
        for (WebElement list : templatecategorylist)
   		{
       	 
    			if(list.getText().equalsIgnoreCase(tempcatlist))
    			{
    				list.click();
    				break;
    				
    			}
 
}
    
    }	
    
    public void templatetypedropdown(String temptypelist) {
    	Actions a = new Actions(driver);
    	a.moveToElement(templatetype).click().perform();
    	 for (WebElement lists : templatetypelist)
    		{
        	 
     			if(lists.getText().equalsIgnoreCase(temptypelist))
     			{
     				lists.click();
     				break;
     				
     			}
    	
    }

}


    public void messagelanguagedropdown(String messagelanglist) {
    	messagelanguage.click();
    	 for (WebElement list : messagelanguagelist)
    		{
        	 
     			if(list.getText().equalsIgnoreCase(messagelanglist))
     			{
     				list.click();
     				break;
     				
     			}
}
    }
    
    public void headerdropdownlist( String headlist ){
    	
        for (WebElement list : headerlist)
   		{
       	 
    			if(list.getText().equalsIgnoreCase(headlist))
    			{
    				list.click();
    				break;
    				
    			}
 
}
    
    }	
    
    public void scroll() {
	    JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.querySelector('.overflow-y-scroll.pb-3').scrollBy(0, 400)");
	    }
    
    
    public void messagebody(String string) {
    	
    	bold.click();
    	bold.click();
    	Actions a = new Actions(driver);
    	
    	messagebodytext.sendKeys(string.split("\\+")[0]);
    	bold.click();
    	a.keyDown(Keys.SPACE).perform();
    	Addvariable.click();
    	
    	smileybutton.click();
    	smileysearch.sendKeys("shopping");
    	shoppingsmiley.click();

    	
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	
    	
    	messagebodytext.sendKeys(string.split("\\+")[1]);
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	messagebodytext.sendKeys(string.split("\\+")[2]);
    	Addvariable.click();
    	messagebodytext.sendKeys(string.split("\\+")[3]);
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	messagebodytext.sendKeys(string.split("\\+")[4]);
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.keyDown(Keys.SPACE).perform();
    	messagebodytext.sendKeys(string.split("\\+")[5]);
    		a.keyDown(Keys.SPACE).perform();
    	messagebodytext.sendKeys(string.split("\\+")[6]);
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	a.moveToElement(messagebodytext).sendKeys(Keys.ENTER).perform();
    	messagebodytext.sendKeys(string.split("\\+")[7]);
    	
    	Addvariable.click();
	
    }
    
    public void scrollmore() {
	    JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("document.querySelector('.overflow-y-scroll.pb-3').scrollBy(0, 650)");
	    }
    
    
    
    public void savebutton() {
    savebutton.click();
    }
    
    public void submitforapproval() {
    	submitforapprove.click();
    }
    
    public void selectapproverdropdown(String selectapproverlists) {
    	selectapprover.click();
    	for (WebElement list : selectapproverlist)
		{
    	 
 			if(list.getText().equalsIgnoreCase(selectapproverlists))
 			{
 				list.click();
 				
 				break;
 				
 			}
		}
    	 	
    }

    public void selectreviewerdropdown(String selectreviewerlists) {
    	selectreviewer.click();
    	for (WebElement list : selectreviewerlist)
		{
    	 
 			if(list.getText().equalsIgnoreCase(selectreviewerlists))
 			{
 				list.click();
 				
 				break;
 				
 			}
 			
		}
    	
    }
    
    
    public WebElement getPriorityByText(String priorityText) {
        return driver.findElement(By.xpath("//label[p[contains(text(),'" + priorityText + "')]]//span[@class='radioDot']"));
    }
    
    /*public static String getEnteredTemplateName() {
        return templatename.getAttribute("value");
        
    }*/
    	
    public void submitbutton(){
    	Submitbutton.click();
    }
   /* public boolean isTemplatePresent(String entertemplatename) {
        try {
            WebElement templateElement = driver.findElement(
                By.xpath("//span[contains(@class, 'truncate') and contains(text(),'" + entertemplatename + "')]")
            );
            return templateElement.isDisplayed();
        } catch (NoSuchElementException e) {
            return false;
        }
    }*/
    public void whatsappbreadcrumb(){
    whatsappfolderpage.click();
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
     		
     		Assert.assertEquals(actual, getStoredTemplateName());
     		System.out.println(getStoredTemplateName());
     			System.out.println(list.getText());
     				break;
     				
     			}
    
}
    	 
    }
    
}
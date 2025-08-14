package pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.testng.Assert;

public class AdminPage extends BasePage {
    public AdminPage() {
        super();
    }
        
    @FindBy(name = "userName")
    public WebElement userName1;

    @FindBy(name = "password")
    public WebElement password1;

    @FindBy(xpath = "//input[@name='password']/following-sibling::img")
    public WebElement EyeIcon1;

    @FindBy(xpath = "//span[text()='Login']")
    public WebElement Loginbutton1;

    @FindBy(xpath = "//a[@href='/settings']")
    public WebElement Settings;
    
    @FindBy(xpath = "//button[text()='Users']")
    public WebElement Users;
    
    @FindBy(xpath = "//span[text()='Add New User']")
    public WebElement Addnewuser;
	
    @FindBy(xpath = "//input[@name='first_name']")
    public WebElement Firstname;
    
    @FindBy(xpath = "//input[@name='last_name']")
    public WebElement Lastname;
    
    @FindBy(xpath = "//input[@name='employee_id']")
    public WebElement Employeeid;
    
    @FindBy(xpath = "//input[@name='email']")
    public WebElement Emailid;
    
    @FindBy(id = "react-select-3-placeholder")
    public WebElement Role;
    
    @FindBy(xpath = "//label[@class='text-sm text-gray-800']")
    public List<WebElement> Rolelist;
    
    @FindBy(xpath = "//table/tbody/tr/td/input[@name='permissions.whatsappTemplate.all']")
    public WebElement Whatsapp;
    
    @FindBy(xpath = "//span[text()='Save']")
    public WebElement Savebutton;

    @FindBy(xpath = "//ul//li")

    public List<WebElement> Tablist;
    
    @FindBy(xpath = "//span[text()='Add New Role']")
    public WebElement Addnewrole;
    
    @FindBy(xpath = "//input[@name='roleName']")
    public WebElement Rolename;
    
    @FindBy(xpath = "//*[@name='description']")
    public WebElement Roledes;
    
    @FindBy(xpath = "//p[text()='New Role has been Successfully Added']")
    public WebElement Roleaddedsuccess;
    
    @FindBy(xpath = "//tbody//tr//td")
    public List<WebElement> Rolenamecolumn;

    @FindBy(xpath = "//div[@role='dialog']//img[@alt='Close']")
    public WebElement close;
    
    public void closee(){
    	highlightElement(driver,close);
        click(close);
        unhighlightElement(driver,close);
        }
    
        
    public void newrole(){
    click(Addnewrole);
    }
   
    public void rolename(String rolenam){
        sendKeys(Rolename,rolenam);
    }
    
    public void roledescrip(String roledes){
        sendKeys(Roledes,roledes);
    }
    
    public void newroleadded(){
    	
    	String	Actual = Roleaddedsuccess.getText();
        System.out.println(Actual);
        String  Expected = "New Role has been Successfully Added";
        Assert.assertEquals(Actual, Expected);
    }
  
    
   
    public void Loginsuccess(){

    	userName1.sendKeys("superadmin@gmail.com");
    	password1.sendKeys("Admin@1234");
    	Loginbutton1.click();
    }
    
    public void Settings(){
    	Settings.click();
    }
    
    public void Users(){
    	Users.click();
    }
    
    public void Newuser(){
    	Addnewuser.click();
    }
    
    public void firstName(String FName) {
        highlightElement(driver,Firstname);
        sendKeys(Firstname,FName);
    }
    
     public void lastName(String LName) {
            highlightElement(driver,Lastname);
            sendKeys(Lastname,LName);   
     }
     
     public void employeeid(String Empid) {
         highlightElement(driver,Employeeid);
         sendKeys(Employeeid,Empid);   
  }
     
     public void emailid(String Emlid) {
         highlightElement(driver,Emailid);
         sendKeys(Emailid,Emlid);   
  }
     
     public void role(){
    	 Role.click();
     }
     
     public void rolelist() {
    	 
     for (WebElement rolel : Rolelist)
		{
    	 
 			if(rolel.getText().equalsIgnoreCase("Creator"))
 			{
 				rolel.click();
 				break;	
 			}
    	 }
     }
     
     public void scroll() {
    	    JavascriptExecutor js = (JavascriptExecutor)driver;
    		js.executeScript("document.querySelector('form.hide-scroll-bar').scrollBy(0,400)");
    	    }
    	    
    	    public void whatsapp(){
    	    	Actions actions = new Actions(driver);
    			actions.moveToElement(Whatsapp).click().perform();
    	    	
    	    }
    	    
    	    public void Save(){
    	    	Savebutton.click();
    	    }
 
    	   
    	    public void tablist( String taball ){
    	    	 
    	        for (WebElement list : Tablist)
    	   		{
    	       	 
    	    			if(list.getText().equalsIgnoreCase(taball))
    	    			{
    	    				list.click();
    	    				
    	    			}
    	   	}
    	    }
    	    
    	        public void Rolenamecolumn (String rolename) {
    	       	 
    	            for (WebElement rolecolumn : Rolenamecolumn)
    	       		{
    	           	 
    	        			//if(rolecolumn.getText().equalsIgnoreCase(rolename))
    	            	if(rolecolumn.getText().contains(rolename))
    	        			{
    	        			  	        	
    	        		    	String	Actual1 = rolecolumn.getText();
    	        		        
    	        		        String  Expected1 = rolename;
    	        		        Assert.assertEquals(Actual1, Expected1);
    	        		        System.out.println(Actual1 + "Role name present");  
    	        		    }
    	        			}
    	       	}
    	        
    	            }
    	        
    	    
    
   /* public void enterUserName1(String Name1) {
        highlightElement(driver,userName1);
        sendKeys(userName1,Name1);

    }
    public void enterPassword1(String pass1) throws InterruptedException{
        highlightElement(driver,password1);
        sendKeys(password1,pass1);
    }
    public void clickSubmitbtn() throws InterruptedException{
       highlightElement(driver,Loginbutton1);
        click(Loginbutton1);
    }*/
          	

	    
        
    

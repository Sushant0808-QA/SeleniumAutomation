package Day48POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pagefactorlogin {
	
	//Constructor
	
	WebDriver driver;
	
	pagefactorlogin(WebDriver driver)
	{
		this.driver = driver;
		PageFactory.initElements(driver, this);
		
	}
	
	
	
	//locators
	
	@FindBy (xpath = "//input[@id='login-username']")
	WebElement username_loc;
	
	@FindBy (xpath = "//input[@id='login-password']")
	WebElement passw_loc;
	
	@FindBy (xpath = "//button[normalize-space()='Sign In']")
	WebElement signin;
	
	//action
	
	public void setUser(String user)
	{
		username_loc.sendKeys(user);
	}
	
	public void setpass (String passw)
	{
		passw_loc.sendKeys(passw);
	}
	
	public void clicklogin()
	{
		signin.click();
	}

}

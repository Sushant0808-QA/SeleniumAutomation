package Day48POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PageElement1 {
	
	WebDriver driver;
	
	//Constructor
	
	PageElement1(WebDriver driver)
	{
		this.driver = driver;
		
	}
	
	//locators
	
	By username_loc = By.xpath("//input[@id='login-username']");
	By passw_loc = By.xpath("//input[@id='login-password']");
	By signin = By.xpath("//button[normalize-space()='Sign In']");
	
	//Action methods
	
	public void setUser(String user)
	{
		driver.findElement(username_loc).sendKeys(user);
		
		
	}
	
	public void setpass (String passw)
	{
		driver.findElement(passw_loc).sendKeys(passw);
	}
	
	public void clicklogin()
	{
		driver.findElement(signin).click();
	}
	

}

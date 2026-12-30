package Day48POM;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class pagefact2 {
	
	//Constructor
	
	WebDriver driver;
	
	pagefact2(WebDriver driver)
	{
		this.driver = driver;
		
		PageFactory.initElements(driver, this);
		
	}
	
	//locator
	
	@FindBy (xpath = ("//input[@id='login-username']"))
	WebElement username;
	
	@FindBy (xpath = ("//input[@id='login-password']"))
	WebElement password;
	
	@FindBy (xpath =("//button[normalize-space()='Sign In']"))
	WebElement login;
	
	//driver.findElement(By.xpath("//button[@aria-label='Logout']")).click();
	
	@FindBy (xpath = ("//button[@aria-label='Logout']"))
	WebElement logout;
	
	

	
	
	
	//action
	
	public void setuser(String user)
	{
		username.sendKeys(user);
	}
	
	public void setpass (String pass)
	{
		password.sendKeys(pass);
	}
	public void login1()
	{
		login.click();
	}
	
	public void logout1()
	{
		logout.click();
	}

}

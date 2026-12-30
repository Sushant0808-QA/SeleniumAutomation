package Day46dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class Dataprovider2 {
	
	WebDriver driver;
	
	@DataProvider(name="ss")
	Object [][]logindata()
	{
		Object sush [][]= 
			{
					
					{"locked_user", "bank_sauce"},
					{"sush@gmail", "234"},
					{"standard_user","bank_sauce"}					
			};
		return sush;
		
	}
	
	@BeforeClass
	void open_app()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://qaplayground.com/bank/login");
		
	}
	
	@Test(dataProvider = "ss")
	void login_test(String user, String pass) throws InterruptedException
	
	{		WebElement username = driver.findElement(By.xpath("//input[@id='login-username']"));
	        WebElement password = driver.findElement(By.xpath("//div[@class='relative']/child::input[@id='login-password']"));


	        username.sendKeys(Keys.CONTROL, "a");
	        username.sendKeys(Keys.BACK_SPACE);
	        
	        password.sendKeys(Keys.CONTROL, "a");
	        password.sendKeys(Keys.BACK_SPACE);
	
		username.sendKeys(user);
		password.sendKeys(pass);
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		
		Boolean account = driver.findElement(By.xpath("//h1[normalize-space()='Welcome back, Alex']")).isDisplayed();
		
		if(account==true)
		{
			WebElement logout = driver.findElement(By.xpath("//button[@aria-label='Logout']"));
			logout.click();
			System.out.println("account login successfully");
			
		}
		
		else
		{
			System.out.println("account login details fail");		
		}
		
	}
	
	@AfterClass
	void teardonw()
	{
		driver.quit();
	}
	

}

package Day48POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class loginpage1 {
	
	WebDriver driver;
	
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://qaplayground.com/bank/login");

	}
	
	@Test
	void login1()
	{
		PageElement1 sush = new PageElement1(driver);
		
		sush.setUser("standard_user");
		
		sush.setpass("bank_sauce");
		
		sush.clicklogin();
		
		Boolean res1= driver.findElement(By.xpath("//h1[normalize-space()='Welcome back, Alex']")).isDisplayed();
		
		Assert.assertEquals(true, res1);
		
	}
	
	@AfterClass
	void close()
	{
		driver.quit();
	}
	
	

}

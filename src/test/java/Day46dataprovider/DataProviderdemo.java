package Day46dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;



public class DataProviderdemo {
	
	WebDriver driver;
	
	@DataProvider (name="dp")
	Object[][]logindata()
	{
		Object data [][]= {
				{"abc@gmail.com", "test123"},
				{"xyz@gmail.com", "test012"},
				{"standard_user", "bank_sauce"},
				{"pavanol123@gmail.com", "test@123"},
				{"johncanedy@gmail.com", "test"},
		};
		return data;
	}

	@BeforeClass ()
	void Setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("http://qaplayground.com/bank/login");


	}

	@Test(dataProvider="dp")

	void login (String user, String passw) {
		

		WebElement username = driver.findElement(By.xpath("//input[@id='login-username']"));
		WebElement Password = driver.findElement(By.xpath("//input[@id='login-password']"));
		
	    username.sendKeys(Keys.CONTROL, "a");
        username.sendKeys(Keys.BACK_SPACE);
        
        Password.sendKeys(Keys.CONTROL, "a");
        Password.sendKeys(Keys.BACK_SPACE);
        
        username.sendKeys(user);
        Password.sendKeys(passw);
        
        
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();
		
		Boolean alex = driver.findElement(By.xpath("//h1[normalize-space()='Welcome back, Alex']")).isDisplayed();
		
		if(alex==true)
		{
			
			driver.findElement(By.xpath("//button[@aria-label='Logout']")).click();
			
			Assert.assertTrue(true);
			
			System.out.println("login correctly");
		}
		
		else
		{
			Assert.fail();
			System.out.println("login failed");
		}

	}
	
	@AfterClass
	void teardonw()
	{
		driver.quit();
	}
	
	

}

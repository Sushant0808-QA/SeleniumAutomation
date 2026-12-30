package Day46dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProvider3 {
	
	WebDriver driver;

	// @DataProvider anotation and add object in double array then add return
	// before class open login page
	// @Test (dataprovider = "")
	// In method add string varible
	// create webelement
	// clear all data using keys.control
	// add value of string
	// boolean true or fals and right if condition
	// then logout
	// else refresh the page

	// https://qaplayground.com/bank/lo

	@DataProvider(name = "sush")

	Object[][] logindata() {
		Object pasha[][] = { { "standard_user", "bank_sauce" }, { "admin_user", "admin_sauce" },
				{ "Sushant_user", "bank_sauce" }

		};
		return pasha;
	}

	@BeforeClass
	void openapp() {
		
		driver = new ChromeDriver();
		
		driver.get("https://qaplayground.com/bank/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		

	}
	
	@Test(dataProvider = "sush")
	void login_page(String user, String passw)
	{
		WebElement username = driver.findElement(By.xpath("//input[@id='login-username']"));
		
		WebElement password = driver.findElement(By.xpath("//input[@id='login-password']"));
		
		WebElement submit = driver.findElement(By.xpath("//button[@type='submit']"));
		
	
		
		username.sendKeys(user);
		password.sendKeys(passw);
		
		submit.click();
		
		
		Boolean dashboard = driver.findElement(By.xpath("//span[text()='SecureBank']")).isDisplayed();
		
		if(dashboard== true)
		{
			WebElement logout = driver.findElement(By.xpath("//button[@aria-label='Logout']"));
			logout.click();
			System.out.println("account login successfully");
			
			driver.navigate().refresh();
			
			
		}
		
		else
		{
			System.out.println("account login fail");
			driver.navigate().refresh();

		}
	}

}

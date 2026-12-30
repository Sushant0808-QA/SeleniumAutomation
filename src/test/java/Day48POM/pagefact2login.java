package Day48POM;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class pagefact2login {
	
	WebDriver driver;
    pagefact2 rs;  // Global object declaration


	
	@BeforeClass
	void setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://qaplayground.com/bank/login");
		 rs = new pagefact2(driver);  // Object initialization
		
	}
	
	@Test(priority=1)
	void login()
	
	
	{

		rs.setuser("standard_user");
		rs.setpass("bank_sauce");
		rs.login1();
		
	}
	
	@Test (priority = 2)
	void logout()
	{

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement sush = wait.until(ExpectedConditions.elementToBeClickable(rs.logout));
		sush.click();

	}
	
	@AfterClass
	void close()
	{
		//driver.quit();
	}

}

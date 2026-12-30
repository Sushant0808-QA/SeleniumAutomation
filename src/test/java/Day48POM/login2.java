package Day48POM;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class login2 {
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
	void login2()
	{
		pagefactorlogin ms = new pagefactorlogin(driver);
		
		ms.setUser("standard_user");
		ms.setpass("bank_sauce");
		ms.clicklogin();
	}
	
	@AfterClass
	void close()
	{
		driver.quit();
	}
	
}

package Day21Selenium;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class baseclass {
		
	public WebDriver driver;
			
			@BeforeClass
		public	void css ()
			{
				driver = new ChromeDriver();
				
				driver.get("https://tutorialsninja.com/demo/");
				driver.manage().window().maximize();
				driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

}
			}

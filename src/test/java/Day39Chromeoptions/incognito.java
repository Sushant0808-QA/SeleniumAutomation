package Day39Chromeoptions;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.testng.annotations.Test;

public class incognito {
	
	WebDriver driver;
	
	@Test
	void incog1()
	{
		
		ChromeOptions option = new ChromeOptions();
		
		option.addArguments("--incognito");
		
        driver = new ChromeDriver(option);
		
		driver.get("https://tutorialsninja.com/demo/");
		
		System.out.println(driver.getTitle());
		
	}

}

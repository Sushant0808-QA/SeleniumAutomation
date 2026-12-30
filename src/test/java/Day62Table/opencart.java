package Day62Table;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class opencart {
	
	WebDriver driver;

	@BeforeClass
	void setu()

	{
		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();

	}
	
	@Test(priority = 1)
	void total_row()
	{
		String sush =driver.getCurrentUrl();
		System.out.println(sush);
	}

}

package DataDrivenTesting;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;

public class baseclassDD {
	
	public WebDriver driver;
	
	@BeforeClass
public	void css ()
	{
		driver = new ChromeDriver();
		
		driver.get("https://qaplayground.com/bank/login");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

}

}

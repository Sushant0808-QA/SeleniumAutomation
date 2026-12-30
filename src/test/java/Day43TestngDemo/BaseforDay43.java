package Day43TestngDemo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class BaseforDay43 {
public WebDriver driver;
	
	@BeforeClass
	void Openapp()
	{
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.behance.net/gallery/253931393/Nova-AI-SaaS-Workspace-Landing-Page");
	}
	
	@AfterClass
	void close()
	{
		//driver.quit();
	}
	
	

}

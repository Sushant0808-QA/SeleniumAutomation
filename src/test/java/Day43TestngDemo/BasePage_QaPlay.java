package Day43TestngDemo;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class  BasePage_QaPlay {
	
	public WebDriver driver;
	
	@BeforeClass
	public void OpenApp()
	{
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://qaplayground.com/");	
		
	}
	
	@AfterClass
	public void CloseApp()
	{
		//driver.quit();
		
	}
	

}

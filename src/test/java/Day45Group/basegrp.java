package Day45Group;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

public class basegrp {
	
	public WebDriver driver;
	
	@BeforeClass(alwaysRun = true)
	public void opnapp2()
	{
	    System.out.println("BeforeClass Started");

	    driver = new ChromeDriver();

	    System.out.println("Driver initialized: " + driver);

	    driver.manage().window().maximize();

	    driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	    driver.get("https://qaplayground.com/bank/login");

	    System.out.println("Application opened successfully");
	}
	
	@AfterClass()
	public void closeapp()
	{
		//driver.close();
		
	}
	
	

}

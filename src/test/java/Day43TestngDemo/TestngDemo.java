	package Day43TestngDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestngDemo {
	
	WebDriver driver;
	
	@BeforeClass
	void Openapp()
	{
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://www.amazon.com/");
	}
	
	@Test (priority = 1)
	void Search()
	{
		driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']")).sendKeys("havells fan");
	
	}
	
	@Test(priority =2)
	void clickk()
	{
		driver.findElement(By.xpath("//input[@id='nav-search-submit-buttoneryrtyrt']")).click();
	}
	
	@Test(priority=3)
	void gettext()
	{
		String page = driver.findElement(By.linkText("//span[contains(text(),'\"havells fan\"')]")).getText();	
	}
	
	@Test (priority=4)
	void newlink()
	{
		driver.navigate().to("https://www.behance.net/gallery/253931393/Nova-AI-SaaS-Workspace-Landing-Page");
	}
	@AfterClass
	void close()
	{
		driver.quit();
	}

}

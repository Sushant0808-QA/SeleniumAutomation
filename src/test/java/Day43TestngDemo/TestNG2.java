package Day43TestngDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TestNG2 extends BaseforDay43{
	

	
	@Test (priority = 1)
	void Search() throws InterruptedException
	{
		WebElement search = driver.findElement(By.xpath("//input[@name='search']"));
		
		search.sendKeys("poster");
		search.sendKeys(Keys.ENTER);
		
		Thread.sleep(2000);
		driver.navigate().back();
		
		search.clear();
		
		
		String Expectedname = driver.findElement(By.xpath("//span[text()='Sujit Sasane']")).getText();
		
		String actualname = "Sujit Sasane";
		
		Assert.assertEquals(Expectedname, actualname);		
	}
	


}

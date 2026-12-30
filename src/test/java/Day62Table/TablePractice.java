package Day62Table;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class TablePractice {

	WebDriver driver;

	@BeforeClass
	void setu()

	{
		driver = new ChromeDriver();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://testautomationpractice.blogspot.com/");
		driver.manage().window().maximize();

	}
	
	@Test(priority = 1)
	void total_row()
	{
		int rown = driver.findElements(By.xpath("//table[@name='BookTable']//tr")).size();
		
		Assert.assertEquals(rown, 7);
		System.out.println(rown);
	}
	@Test(priority = 2)
	void total_clmn()
	{
		int clmn1 = driver.findElements(By.xpath("//table[@name='BookTable']//th")).size();
		
		Assert.assertEquals(clmn1, 4);
		
		System.out.println(clmn1);
	}
	

}

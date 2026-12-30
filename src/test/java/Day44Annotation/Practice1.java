package Day44Annotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Practice1 {
	
	WebDriver driver;
	
	@BeforeSuite
	void Setup()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		
	}
	
	@BeforeTest
	
	void opnapp()
	{
		driver.get("https://qaplayground.com/practice/alerts-dialogs");
		
	}
	
	@BeforeClass
	void title()
	{
		String title = driver.getTitle();
		
		System.out.println(title);
		
	}
	
	@BeforeMethod
	void url()
	{
		String url = driver.getCurrentUrl();
		
		System.out.println(url);
	
		
	}
	
	@Test(priority =1)
	
	void CloseInfoAlertDialog()
	{
		
		driver.findElement(By.xpath("//button[normalize-space()='Open Info Dialog']")).click();
		
		Boolean title1= driver.findElement(By.xpath("//h2[@id='info-dialog-title']")).isDisplayed();
		
		Assert.assertTrue(title1);
	}
	
	@Test(priority = 2, dependsOnMethods = {"CloseInfoAlertDialog"})
	
	void closeapp()
	{
		driver.findElement(By.xpath("//button[normalize-space()='Got It']")).click();
		
		boolean  check1 = driver.findElement(By.xpath("//span[contains(normalize-space(),'Info dialog dismissed')]")).isDisplayed();
		
		Assert.assertEquals(check1, true);

	}
	
	@AfterClass
	void closeapp1()
	{
		driver.close();
	}
	

}

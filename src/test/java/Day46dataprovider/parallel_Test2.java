package Day46dataprovider;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class parallel_Test2 {
	
	WebDriver driver;
	
	//before class
	// @parameter
	// void method and add String value
	//switch case
	// create xml file and add 
	// parallel ="tests" in test
	// parameter name and value
	// class name add
	
	@BeforeClass
	@Parameters("browser")
	void Open_broswer(String br)
	{
		switch(br)
		{
		case "chrome" : driver = new ChromeDriver(); break;
		case "edge" : driver = new EdgeDriver(); break;
		case "firefox" : driver = new FirefoxDriver(); break;
		default : System.out.println("broswer unavailable");
		}
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	}
	
	@Test(priority =1)
	void openapp()
	{
		driver.get("http://qaplayground.com/bank/login");

		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();

		SoftAssert sush = new SoftAssert();

		sush.assertEquals(openappch, true);
	}
	
	@Test(priority = 2)

	void login() {
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='login-password']")).sendKeys("bank_sauce");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();

		Boolean alex = driver.findElement(By.xpath("//h1[normalize-space()='Welcome back, Alex']")).isDisplayed();
		Assert.assertEquals(alex, true);
	}

	@Test(priority = 3)

	void logout() {
		driver.findElement(By.xpath("//button[@aria-label='Logout']")).click();
		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();
		SoftAssert sush = new SoftAssert();
		sush.assertEquals(openappch, true);
	}
	
	@AfterClass
	void closebrowser()
	{
		driver.quit();
	}
	


}

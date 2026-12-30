package Day45Group;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class forgotpassword {
	
	WebDriver driver;

	@BeforeClass (groups = {"regression"})
	void Setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test(priority = 1, groups = {"regresion"})

	void opnapp() {
		driver.get("http://qaplayground.com/bank/login");

		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();

		SoftAssert sush = new SoftAssert();

		sush.assertEquals(openappch, true);

	}
	
	@Test(priority = 2, groups={"regresion"})
			void forgot()
			{ 
		WebElement passw = driver.findElement(By.xpath("//a[normalize-space()='Forgot password?']"));
		
		Boolean  check1 = driver.findElement(By.xpath("//p[@class='mb-5 text-sm text-slate-500']")).isDisplayed();
		
		if(passw.isDisplayed())
		{
			passw.click();
			
			Assert.assertEquals(true, check1);
			
			System.out.println("pass");
		}
		
		else
		{
			Assert.fail();
			
			System.out.println("fail");
		}
		
			}
	
	@Test(priority =3, groups = {"regresion"})
	void sentmail()
	{
		driver.findElement(By.xpath("//input[@id='forgot-email']")).sendKeys("cajay64210@herclan.com");
		
		
		driver.findElement(By.xpath("//button[normalize-space()='Send Reset Link']")).click();
		
		Boolean  check2 = driver.findElement(By.xpath("//p[contains(@data-testid,'forgot-password-success-msg')]")).isDisplayed();
		
		Assert.assertEquals(true, check2);
	
	}
	@AfterClass(groups = {"regresion"})
	void closee()
	{
		driver.quit();
		
	}
}

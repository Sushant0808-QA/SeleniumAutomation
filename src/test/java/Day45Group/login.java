package Day45Group;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class login {
	WebDriver driver;

	@BeforeClass (groups = {"sanity"})
	void Setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test(priority = 1, groups = {"sanity"})

	void opnapp() {
		driver.get("http://qaplayground.com/bank/login");

		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();

		SoftAssert sush = new SoftAssert();

		sush.assertEquals(openappch, true);

	}

	@Test(priority = 2, dependsOnMethods = {"opnapp"}, groups = {"sanity"})

	void login() {
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='login-password']")).sendKeys("bank_sauce");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();

		Boolean alex = driver.findElement(By.xpath("//h1[normalize-space()='Welcome back, Alex']")).isDisplayed();

		Assert.assertEquals(alex, true);
	}

	@Test(priority = 3, dependsOnMethods = {"login"}, groups = {"sanity"})

	void logout() {
		driver.findElement(By.xpath("//button[@aria-label='Logout']sdgfddh")).click();

		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();

		SoftAssert sush = new SoftAssert();

		sush.assertEquals(openappch, true);
	}
	
	@Test(priority = 4, dependsOnMethods = {"logout"})
	void testss()
	{
		System.out.println("skipped test case");
	}

}



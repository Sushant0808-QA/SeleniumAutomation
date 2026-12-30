package Day44Annotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

public class test_softassertion {

	WebDriver driver;

	@BeforeClass
	void Setup() {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

	}

	@Test(priority = 1)

	void opnapp() {
		driver.get("http://qaplayground.com/bank/login");

		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();

		SoftAssert sush = new SoftAssert();

		sush.assertEquals(openappch, true);

	}

	@Test(priority = 2, dependsOnMethods = {"opnapp"})

	void login() {
		driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys("standard_user");
		driver.findElement(By.xpath("//input[@id='login-password']")).sendKeys("bank_sauce");
		driver.findElement(By.xpath("//button[normalize-space()='Sign In']")).click();

		Boolean alex = driver.findElement(By.xpath("//h1[normalize-space()='Welcome back, Alex']")).isDisplayed();

		Assert.assertEquals(alex, true);
	}

	@Test(priority = 3, dependsOnMethods = {"login"})

	void logout() {
		driver.findElement(By.xpath("//button[@aria-label='Logout']")).click();

		Boolean openappch = driver.findElement(By.xpath("//h1[normalize-space()='SecureBank']")).isDisplayed();

		SoftAssert sush = new SoftAssert();

		sush.assertEquals(openappch, true);
	}

}

package Day45Group;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Login_usebase extends basegrp{
	
	@Test(priority = 1, groups = {"smoke"})
	void username()
	{
	    System.out.println("Username test started");

	    System.out.println("Driver value: " + driver);

	    WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

	    WebElement username = wait.until(
	        ExpectedConditions.visibilityOfElementLocated(
	            By.xpath("//input[@id='login-username']")
	        )
	    );

	    username.sendKeys("standard_user");
	}
	
	@Test (priority = 2, dependsOnMethods = {"username"}, groups = {"smoke"})
	void password()
	{
		driver.findElement(By.xpath("//input[@id='login-password']")).sendKeys("bank_sauce");
		
	}
	
	@Test(priority = 3, dependsOnMethods = {"password"}, groups = {"smoke"})
	void click()
	{
		driver.findElement(By.xpath("//button[@type='submit']")).click();
		
		
	}

}

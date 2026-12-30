package Day21Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class waits extends baseclass{
	
	@Test
	void explicit_wait()
	{
		WebDriverWait wait =  new WebDriverWait(driver, Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//img[@title='MacBook']")).click();
		
		//WebElement addcart = wait.until(ExpectedCondition.elementToBeClickable(By.xpath("//button[@id='button-cart']")));
	WebElement addcart = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//button[@id='button-cart']")));
		
	addcart.click();
	
	//button[@class='btn btn-inverse btn-block btn-lg dropdown-toggle']
	
	WebElement cartbtn = wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//button[@class='btn btn-inverse btn-block btn-lg dropdown-toggle']")));
	cartbtn.click();
	
	driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	}

}

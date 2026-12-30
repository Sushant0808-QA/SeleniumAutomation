package Day21Selenium;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;


public class Alertdemo {
	WebDriver driver;

	@Test(priority = 1)
	void selectdrop() throws InterruptedException {
		driver = new ChromeDriver();

		driver.get("https://qapracticehub.com/#alerts");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		Thread.sleep(2000);
		//open alert module
		WebElement alert_module = driver.findElement(By.xpath("//a[text()='Alerts']"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOfAllElements(alert_module));
		
		alert_module.click();
		
		
		//button[@id='btn-alert']
		
		driver.findElement(By.xpath("//button[@id='btn-alert']")).click();
		
		Alert sush_alert = driver.switchTo().alert();
		
		sush_alert.accept();
		
		//button[@id='btn-confirm']
		
		driver.findElement(By.xpath("//button[@id='btn-confirm']")).click();
		Alert sush_alert2 = driver.switchTo().alert();
		Thread.sleep(2000);

		sush_alert2.dismiss();
		
		//button[@id='btn-prompt']
		driver.findElement(By.xpath("//button[@id='btn-prompt']")).click();
		Alert sush_alert3 = driver.switchTo().alert();
		sush_alert3.sendKeys("Sushant");
		Thread.sleep(2000);
		sush_alert3.accept();

	
		
		//button[@id='btn-prompt-validated']
		driver.findElement(By.xpath("//button[@id='btn-prompt-validated']")).click();
		Alert alert3 = driver.switchTo().alert();
		Thread.sleep(2000);
		alert3.dismiss();	
		
		
		// imp eth toaster message catch karayla //*[contains(text(), 'Toast notification at')] he vaparale ahe

        driver.findElement(By.xpath("//button[@id='btn-show-toast']")).click();
		WebElement final1 = driver.findElement(By.xpath("//*[contains(text(),'Toast notification at')]"));
		Thread.sleep(2000);
		if(final1.isDisplayed())
		{
			Assert.assertTrue(true);
			driver.quit();
			System.out.println("All test case pass");
			
		}
		
		else
		{
			Assert.assertFalse(false);
		}
	

}
	
}

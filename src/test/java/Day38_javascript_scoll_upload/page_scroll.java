package Day38_javascript_scoll_upload;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Day21Selenium.baseclass;

public class page_scroll extends baseclass {
	
	//element parynt page scroll sathi first to webelement create kara then javascriptexecutor downcasting obj create kara
	
	// JavascriptExecutor js = (JavaScriptExecutor)driver;
	
	// js.executescript("arguments[0].scrollIntoView(true)", apple);
	
	@Test(priority=1)
	void scroll() throws InterruptedException
	
	{
		WebElement apple = driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']"));
		
		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true)", apple);
		
		Thread.sleep(3000);
			
		
	}
	
	@Test(priority=2)
	void zoom_in_out() throws InterruptedException
	{
		JavascriptExecutor js = (JavascriptExecutor)driver;
		
		//JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("document.body.style.zoom='100'");
		
		//zoom out
		js.executeScript("document.body.style.zoom='50%'");

		Thread.sleep(2000);
		
		//zoom in
		
		js.executeScript("document.body.style.zoom='80%'");

		Thread.sleep(2000);
		
		// reset
		
		js.executeScript("document.body.style.zoom='100%'");

		Thread.sleep(2000);
		
		driver.quit();
	}

}

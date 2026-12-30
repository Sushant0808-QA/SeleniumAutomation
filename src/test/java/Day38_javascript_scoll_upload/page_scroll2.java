package Day38_javascript_scoll_upload;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Day21Selenium.baseclass;

public class page_scroll2 extends baseclass {
	
	
	
	@Test
	void scroll()
	{
		WebElement apple = driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']"));

		JavascriptExecutor js = (JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].scrollIntoView(true)", apple);
		
		js.executeScript("document.body.style.zoom='27%'");
		


		
		
	}


}

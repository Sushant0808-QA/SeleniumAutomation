package Day37_KeyBoard_Action;

import java.util.List;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.annotations.Test;

import Day21Selenium.baseclass;

public class keyboard_Action extends baseclass {
	
	@Test(priority=1)
	void open_new_window()
	{
		
		//first Action obj create kara
		// act.keyDown(Keys.CONTROL).Click(var_name).keyUp(Keys.CONTROL).perform();
		 
		//  driver.findElement(By.xpath(""))
		String hometab = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[@title='My Account']")).click();
		
		WebElement reg = driver.findElement(By.xpath("//a[text()='Register']"));
		
		Actions act = new Actions(driver);
		
		act.keyDown(Keys.CONTROL).click(reg).keyUp(Keys.CONTROL).perform();
		
		Set<String>  ids = driver.getWindowHandles();
		
		for(String id : ids)
		{
			if(!id.equals(hometab))
			{
				driver.switchTo().window(id);
				break;
			}
		}
		
		 driver.findElement(By.xpath("//input[@name='firstname']")).sendKeys("Sushant");
		 
      WebElement F_name = driver.findElement(By.xpath("//input[@name='firstname']"));
		 
		 Actions act1 = new Actions(driver);
		 
		 act1.click(F_name).keyDown(Keys.CONTROL).sendKeys("a").sendKeys("c").keyUp(Keys.CONTROL).perform();
		 
		 WebElement L_name = driver.findElement(By.xpath("//input[@name='lastname']"));
		 
		 act1.click(L_name).keyDown(Keys.CONTROL).sendKeys("v").keyUp(Keys.CONTROL).perform();
		 
		 
		 //switch to homepage
		 
		 driver.switchTo().window(hometab);
		 
		
		 driver.findElement(By.xpath("//input[@name='search']")).sendKeys("laptop");
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		 
		
	}

}

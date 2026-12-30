package Day36_MouseAction;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.testng.Assert;
import org.testng.annotations.Test;

import Day21Selenium.baseclass;

public class Mouse_Hover extends baseclass {
	
	//first actions liha
	//act.movetoelement(var_name).perform();
	//act.contextClick(var_name).perform();
	//act.doubleclick().perform();
	
	// DragAnddrop sathi frist 2 webelement create kara
	//act.dragAndDrop(Source, target).perform();
	
	
	@Test(priority=1)
	void mouseaction() throws InterruptedException
	{
		
		System.out.println("Driver value: " + driver);
		Thread.sleep(2000);
		
		WebElement desktop = driver.findElement(By.xpath("//a[text()='Desktops']"));
		
		Actions act = new Actions(driver);
		
		act.moveToElement(desktop).perform();
		
		WebElement mac = driver.findElement(By.xpath("//a[text()='Mac (1)']"));
		
		act.moveToElement(mac).click().perform();
		
		String title = driver.getTitle();
		
		Assert.assertEquals(title, "Mac");
				
			
	}
	@Test(priority=2)
	void right_click()
	{
		WebElement right = driver.findElement(By.xpath("//a[text()='Product Compare (0)']"));
        Actions act = new Actions(driver);
        
        act.contextClick(right).perform();

		
	}
	@Test(priority=3)
	void double_click()
	{
		WebElement double1 = driver.findElement(By.xpath("//a[text()='Laptops & Notebooks (5)']"));
		Actions act = new Actions(driver);
		
		act.doubleClick(double1).perform();
		
		
		
	}
	
	@Test(priority=4)
	void drag_drop() throws InterruptedException
	{
		
		
		driver.navigate().to("https://qaplayground.com/practice/drag-drop");
		Thread.sleep(2000);
		
		//div[text()='📦 Item']
		
		WebElement source = driver.findElement(By.xpath("//div[text()='📦 Item']"));
		WebElement target = driver.findElement(By.xpath("//div[@data-testid='dd-drop-zone']"));
		
		Actions act = new Actions(driver);
		
		act.dragAndDrop(source, target).perform();
		
		boolean dragdone = driver.findElement(By.xpath("//div[text()='📦 Item dropped ✓']")).isDisplayed();
		
		Assert.assertTrue(dragdone);
		
		
	}

}

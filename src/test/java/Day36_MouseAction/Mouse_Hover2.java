package Day36_MouseAction;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import Day21Selenium.baseclass;

public class Mouse_Hover2 extends baseclass {
	
	@Test(priority=1)
	void mouse()
	{
		WebElement Components = driver.findElement(By.xpath("//a[text()='Components']"));
		
		Actions act_sush = new Actions(driver);
		
		act_sush.moveToElement(Components).perform();
		
		WebElement Open_Scanners = driver.findElement(By.xpath("//a[contains(text(), 'Scanners')]"));
		
		act_sush.moveToElement(Open_Scanners).click().perform();
		
		WebElement right_click = driver.findElement(By.xpath("//a[text()='Continue']"));
		
		//act_sush.contextClick(right_click).perform();
		
		//driver.findElement(By.xpath("//div[@id='content']")).click();
		
		WebElement double_click = driver.findElement(By.xpath("//a[text()='Tablets']"));
		
		act_sush.doubleClick(double_click).perform();
		
		driver.navigate().to("https://qaplayground.com/practice/drag-drop");
		
		WebElement circle_drag = driver.findElement(By.xpath("//span[text()='Circle']/preceding-sibling::div"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		wait.until(ExpectedConditions.visibilityOf(circle_drag));
		
		WebElement cricle_drop = driver.findElement(By.xpath("//div[@data-testid='dd-typed-zone'][@data-accepts='shape-circle']"));
		
		act_sush.dragAndDrop(circle_drag, cricle_drop).perform();
		
		
	}

}

package Day21Selenium;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class WindowHandles {
	WebDriver driver;
	
	@Test
	void win_hand()
	
	{
		
		driver = new ChromeDriver();
		
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
// parent ID
		
		String ParentID = driver.getWindowHandle();
		
		driver.findElement(By.xpath("//a[normalize-space()='Meta Pay']")).click();
		
		Set<String> AllWin_IDs = driver.getWindowHandles();
		
		for (String W_id :AllWin_IDs)
		{
			if(!(ParentID== W_id) )
			{
				driver.switchTo().window(W_id);
			}
			
		}
		
		driver.findElement(By.xpath("//a[text()='Check availability']")).click();
		driver.findElement(By.xpath("//a[text()='Asia-Pacific']")).click();
		System.out.println("now title "+ driver.getTitle());
		
		driver.switchTo().window(ParentID);
		
		System.out.println("paraenttile "+ driver.getTitle());
		
		driver.findElement(By.xpath("//input[@name='email']")).sendKeys("sushapasha@gmail.com");
		
	}

}

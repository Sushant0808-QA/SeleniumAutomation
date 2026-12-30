package Day32Table;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class table2 {
	WebDriver driver;

	@Test(priority = 1)
	void tabletest () throws InterruptedException {
		driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		int total = 0;
		
		int row = driver.findElements(By.xpath("//table[@id='product']/parent::div//tr")).size();
		
		for (int r=1; r<row; r++)
		{
			String price = driver.findElement(By.xpath("//table[@id='product']/parent::div//tr["+r+"]//td[4]")).getText();
			
			int amount = Integer.parseInt(price);
			
			 total = amount + total ;
			
		}
		
		System.out.println("total calculation :" + total);
		

}
}

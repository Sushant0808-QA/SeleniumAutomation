package Day32Table;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.Test;

public class table1 {
	
	WebDriver driver;

	@Test(priority = 1)
	void tabletest () throws InterruptedException {
		driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
			
		//table[@id='product']/parent::div
		
		int row = driver.findElements(By.xpath("//table[@id='product']/parent::div//tr")).size();
		
		System.out.println(row);
		
		int column = driver.findElements(By.xpath("//table[@id='product']/parent::div//th")).size();
		
		System.out.println(column);
		
		String Alex_Amount = driver.findElement(By.xpath("//table[@id='product']/parent::div//tr[1]//td[4]")).getText();
		
		if (Alex_Amount.equalsIgnoreCase("28"))
		{
			Assert.assertTrue(true);
		}
		
		else
		{
			Assert.assertTrue(false);
		}
		
	
}
	@Test(priority = 2)
	void printall()
	{
		int row = driver.findElements(By.xpath("//table[@id='product']/parent::div//tr")).size();
		
		int column = driver.findElements(By.xpath("//table[@id='product']/parent::div//th")).size();
		
		for (int r=1; r<row; r++) 
		{
			for (int c=1; c<=column; c++)
			{
				
				String value = driver.findElement(By.xpath("//table[@id='product']/parent::div//tr["+r+"]//td["+c+"]")).getText();
				
				System.out.print(value +" ");
			}
			
			System.out.println();
		}
		
		String getprice = driver.findElement(By.xpath("//table[@name='courses']//tr[2]//td[3]")).getText();
		
		System.out.println("Getprice :" + getprice);
		
	}
	
	@Test(priority = 3)
	void printsname()
	{
		String name = driver.findElement(By.xpath("//div[@class='tableFixHead']/child::table[@id='product']//tr[1]//td[1]")).getText();
		
		if(name.equalsIgnoreCase("Alex"))
		{
			Assert.assertTrue(true);
			
			System.out.println(name);
		}
		else
		{
			Assert.assertFalse(false);
		}
		
		
		
	}
	
	@Test(priority=4)
	void alex_price()
	{
		String alexname = driver.findElement(By.xpath("//div[@class='tableFixHead']/child::table[@id='product']//tr[1]//td[1]")).getText();
		
		if (alexname.equals("Alex"))
		{
			String price = driver.findElement(By.xpath("//div[@class='tableFixHead']/child::table[@id='product']//tr[1]//td[4]")).getText();
			
			System.out.println(price);
		}
	}
		
	}
	
	


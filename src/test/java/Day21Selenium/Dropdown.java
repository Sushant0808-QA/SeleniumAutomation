package Day21Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class Dropdown {

	WebDriver driver;

	@Test(priority = 1)
	void selectdrop() {
		driver = new ChromeDriver();

		driver.get("https://rahulshettyacademy.com/AutomationPractice/#");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		//select[@id='dropdown-class-example']
		//

	WebElement dropdown = driver.findElement(By.xpath("//select[@id='dropdown-class-example']"));
	
	WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	
	wait.until(ExpectedConditions.elementToBeClickable(dropdown));
	
	Select sush = new Select(dropdown);
	
	sush.selectByValue("option1");

	
	
	
	}

	@Test(priority = 2)
	void auto_suggest_Dropdown() {
		
        driver = new ChromeDriver();
		driver.get("https://www.amazon.com/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.findElement(By.xpath("//input[@placeholder='Search Amazon']")).sendKeys("iphone");
		
		WebElement iphn17 = driver.findElement(By.xpath("//div[@aria-label='iphone 17 pro max']"));

		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement autosug = wait.until(ExpectedConditions.elementToBeClickable(iphn17));
		
		autosug.click();
		
	
		

	}
	
	@Test(priority=3)
	void dependant_drop()
	{
		driver.get("https://practice.softwaretestingmentor.com/lists-dropdowns");
		
		WebElement contient = driver.findElement(By.xpath("//select[@id='continent-select']"));
		
		Select c1 = new Select(contient);
		
		c1.selectByValue("north-america");
		//c1.selectByIndex(0);
		// c1.selectByVisibleText("North America")
		
	
		
		WebElement country = driver.findElement(By.xpath("//select[@id='chain-country-select']"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.elementToBeClickable(country));
		
		Select c2 = new Select(country);
		
		c2.selectByValue("usa");
		
		WebElement city = driver.findElement(By.xpath("//select[@id='chain-city-select']"));
		
		wait.until(ExpectedConditions.elementToBeClickable(city));
		
		Select c3 = new Select(city);
		
		c3.selectByValue("los-angeles");
		driver.quit();

		
	
		
	}
}

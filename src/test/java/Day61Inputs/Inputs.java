package Day61Inputs;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class Inputs {
	
	WebDriver driver;
	
	@BeforeClass
	void opnapp()
	{
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://qaplayground.com/practice/input-fields");
		
	}
	
	@Test(priority = 1)
	void Moviename()
	{
		driver.findElement(By.xpath("//input[@id='movieNameInput'][@type='text']")).sendKeys("Natasamrat");
		
		driver.findElement(By.xpath("//button[@id='submitMovieBtn'][contains(text(),'Submit')]")).click();
		
		Boolean moviename= driver.findElement(By.xpath("//span[contains(text(),'You entered: Natasamrat')]")).isDisplayed();
		
		Assert.assertEquals(true, moviename);
	}
	
	@Test(priority = 2)
	void appendtext()
	{
		driver.findElement(By.xpath("//input[@id='appendInput'][@value='Avengers']")).click();
		driver.findElement(By.xpath("//input[@id='appendInput']")).sendKeys(" Endgame");
		driver.findElement(By.xpath("//input[@id='appendInput']")).sendKeys(Keys.TAB);
		Assert.assertEquals(driver.findElement(By.cssSelector("[data-testid='result-s02']")).getText(), "Current value: Avengers Endgame");
		
	}
	
	@Test(priority = 3)
	void readvalud()
	{
		String expval = driver.findElement(By.xpath("//input[@id='readValueInput']")).getText();
		driver.findElement(By.xpath("//button[@id='readValueBtn']")).click();
		
		String actl = driver.findElement(By.xpath("//span[normalize-space()='Value: The Matrix']")).getText();
		
		Assert.assertEquals(expval, actl);
	}
	
	//input[@id='clearInput']
		
	@Test(priority = 4)
	void clearinput()
	{
		driver.findElement(By.xpath("//input[@id='clearInput']")).clear();
		driver.findElement(By.xpath("//button[@id='clearFieldBtn']")).click();
	}
	
	//input[@id='disabledInput']
	
	@Test(priority = 5)
	void disabledInput()
	{
		WebElement inputdis = driver.findElement(By.xpath("//input[@id='disabledInput']"));
		
		if(inputdis.isEnabled())
		{
			Assert.assertTrue(true);
		}
		else
		{
			Assert.assertFalse(false);
		}
		
	}
	
	@Test(priority = 6)
	void Readonly()
	{
		WebElement readon = driver.findElement(By.xpath("//input[@id='readonlyInput']"));
		
		if(readon.isEnabled())
		{
			Assert.assertTrue(true);
		}
		
		else
		{
			Assert.assertFalse(false);
		}
	}
	
	@Test(priority = 7)
	void mainpage()
	{
	    driver.get("https://qaplayground.com/");
	}
	
	@Test(priority = 8)
	void iframes()
	{
		driver.findElement(By.xpath("//h3[normalize-space()='iFrames']")).click();
		
	
	}
	
	@Test(priority = 9)
	void fristtest() {
		
		WebElement frame1= driver.findElement(By.xpath("//iframe[@title='Basic Iframe']"));
		
		driver.switchTo().frame(frame1);
		
		driver.findElement(By.xpath("//input[@id='iframe-name-input']")).sendKeys("Sushant");
	
	
		driver.findElement(By.xpath("//button[@id='iframe-submit-btn']")).click();

	}
	
	
	
	

}

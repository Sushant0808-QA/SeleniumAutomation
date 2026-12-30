package Day61Inputs;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

public class iframe {
	
	WebDriver driver;
	
	
	@Test(priority = 1)
	void mainpage() {
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
		driver.get("https://qaplayground.com/");
	}
	
	@Test(priority = 2)
	void iframes()
	{
		driver.findElement(By.xpath("//h3[normalize-space()='iFrames']")).click();
		
	
	}
	
	@Test(priority = 3)
	void fristtest() {
		
		WebElement frame1= driver.findElement(By.xpath("//iframe[@title='Basic Iframe']"));
		
		driver.switchTo().frame(frame1);
		
		driver.findElement(By.xpath("//input[@id='iframe-name-input']")).sendKeys("Sushant");
	
	
		driver.findElement(By.xpath("//button[@id='iframe-submit-btn']")).click();
		
		driver.switchTo().defaultContent();

	}
	@Test(priority = 4)
	void secondttest()
	{
		
		WebElement scnd = driver.findElement(
			    By.xpath("//iframe[@title='Form Iframe']")
			);

			driver.switchTo().frame(scnd);

			WebElement lang = driver.findElement(
			    By.xpath("//select[@id='iframe-lang-select']")
			);

			Select s = new Select(lang);

			List<WebElement> options = s.getOptions();

			s.selectByValue("java");

			driver.findElement(
			    By.xpath("//input[@id='iframe-agree-chk']")
			).click();

			driver.findElement(
			    By.xpath("//button[@id='iframe-save-btn']")
			).click();

			driver.switchTo().defaultContent();
	
	}
	
	@Test(priority = 5)
	
	void multipleframe()
	{
		WebElement M1 = driver.findElement(By.xpath("//iframe[@title='Frame One']"));
		
		driver.switchTo().frame(M1);
		
		driver.findElement(By.xpath("//button[normalize-space()='Click Me']")).click();
		driver.switchTo().defaultContent();
		
		WebElement M2 = driver.findElement(By.xpath("//iframe[@title='Frame Two']"));
		
		driver.switchTo().frame(M2);
		driver.findElement(By.xpath("//button[@id='f2-action-btn']")).click();
		
		driver.switchTo().defaultContent();
		
		//iframe[@title='Frame Three']
		
		WebElement M3 = driver.findElement(By.xpath("//iframe[@title='Frame Three']"));
		
		driver.switchTo().frame(M3);
		
		driver.findElement(By.xpath("//button[normalize-space()='Confirm Action']")).click();
		
		driver.switchTo().defaultContent();

		
		
	}
	
	//iframe[@title='Frame One']

}

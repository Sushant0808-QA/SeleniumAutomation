package Day21Selenium;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class locators {
	
	WebDriver driver;
	
	@Test
	void locat()
	{
		driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
	//id
	boolean id=	driver.findElement(By.id("form-currency")).isDisplayed();
	System.out.println(id);
		
	//name
	boolean name = driver.findElement(By.className("img-responsive")).isDisplayed();
	System.out.println(name);
	
	//tagname
	
	List<WebElement> imagesize = driver.findElements(By.tagName("img"));
	 
	System.out.println(imagesize.size());
	
	}

}

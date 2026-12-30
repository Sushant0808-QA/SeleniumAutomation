package Day21Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class CssSelectors {
	
WebDriver driver;
	
	@Test
	void css ()
	{
		driver = new ChromeDriver();
		
		driver.get("https://tutorialsninja.com/demo/");
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		boolean tag = driver.findElement(By.cssSelector("nav#top")).isDisplayed();
		System.out.println(tag);
		
		boolean clasname = driver.findElement(By.cssSelector("span.input-group-btn")).isDisplayed();
		System.out.println(clasname);
		
		boolean attribute = driver.findElement(By.cssSelector("input[name='search']")).isDisplayed();
		System.out.println(attribute);
		
		/*    tag[atribute='value'] 
		 *
		 */

}}

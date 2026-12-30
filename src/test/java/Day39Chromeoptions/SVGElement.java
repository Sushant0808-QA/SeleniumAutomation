package Day39Chromeoptions;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

public class SVGElement {
	
	WebDriver driver;
	
	@Test
	
	void svg()
	{
		driver = new ChromeDriver();
		
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		
		driver.get("https://testkru.com/Elements/SVGelemnts");
		
		WebElement svgtext = driver.findElement(By.xpath("//*[local-name()='svg']"));
		svgtext.click();
		
		
		
	}
	
	

}

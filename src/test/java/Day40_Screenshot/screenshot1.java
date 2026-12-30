package Day40_Screenshot;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import Day21Selenium.baseclass;

public class screenshot1 extends baseclass{
	
	@Test(priority=2)
	void screenshot_1() throws IOException
	{
		
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File source = ts.getScreenshotAs(OutputType.FILE);
		
		//destination path
		
		File Destination = new File("C:\\Users\\susha\\OneDrive\\Pictures\\Screenshots\\Storepagecheck.png");
		
		// path gheun last la screenshot name like Storepage.png asa add kele
		
		Files.copy(source.toPath(), Destination.toPath());		
		
	}
		
	@Test (priority=2)
	void specific_element() throws IOException
	{
		
		WebElement element = driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']"));

        File source = element.getScreenshotAs(OutputType.FILE);

        File Destination = new File ("C:\\Screenshot1\\sush1.png");

        Files.copy(source.toPath(), Destination.toPath() );
		
		
		
	}
	
	@Test(priority=3)
	void Specific_Section() throws IOException
	{
		/*WebElement section = driver.findElement(By.xpath("//a[text()='Apple Cinema 30\"']/ancestor::div[@class='product-thumb transition']"));
		
		File source2 = section.getScreenshotAs(OutputType.FILE);
		
		File destination2 = new File ("C:\\Users\\susha\\OneDrive\\Pictures\\Screenshots\\apple.png");
		
		Files.copy(source2.toPath(), destination2.toPath()); */
		
		
	}
	
}

package Day40_Screenshot;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.annotations.Test;

import com.google.common.io.Files;

import Day21Selenium.baseclass;

public class Screenshot2 extends baseclass {
	
	@Test 
	void ts() throws IOException
	{
		TakesScreenshot ts = (TakesScreenshot) driver;
		
		File source1 = ts.getScreenshotAs(OutputType.FILE);
		
		File Desti1 = new File ("C:\\Users\\susha\\OneDrive\\Pictures\\Screenshots\\Storepage3.png");
	
		Files.copy(source1, Desti1);	
		
		

		
	}

}

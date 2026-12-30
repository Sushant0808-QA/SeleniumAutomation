package Day38_javascript_scoll_upload;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class file_upload2 {
	
WebDriver driver;
	
	@BeforeClass
	void openapp()
	{
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://qaplayground.com/practice/file-upload");
		
	}
	
	@Test(priority=1)
	void single_file1()
	
	
	{
		
		String img1 = "C:\\Users\\susha\\OneDrive\\Pictures\\Screenshots\\Storepage3.png";
		
		driver.findElement(By.xpath("//input[@id='fu-single-input']")).sendKeys(img1);
		
		
	}

}

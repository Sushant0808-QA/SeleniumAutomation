package Day38_javascript_scoll_upload;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class file_upload {
	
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
	void single_file()
	{
		//"C:\Users\susha\Downloads\sachin_1.webp" --> file path asa yeil \ la \\ madhe update karave lagate
		
		String sachin_img = "C:\\Users\\susha\\Downloads\\sachin_1.webp";
		
		driver.findElement(By.xpath("//input[@id='fu-single-input']")).sendKeys(sachin_img);
		
		boolean file1 = driver.findElement(By.xpath("//span[normalize-space()='\"sachin_1.webp\" selected (21.1 KB)']")).isDisplayed();
		
		Assert.assertTrue(file1);
		
		String filename = driver.findElement(By.xpath("//span[@id='result-s01']")).getText();
	
		System.out.println(filename);
		
	}
	@Test(priority=2)
	
	void double_file()
	{
		String sachin_img = "C:\\Users\\susha\\Downloads\\sachin_1.webp";
		
		String virat_img = "C:\\Users\\susha\\Downloads\\Virat_2.jpg";
		
		driver.findElement(By.xpath("//input[@id='fu-multi-input']")).sendKeys(virat_img +"\n"+ sachin_img);
		
		
		String sushant_img = "C:\\Users\\susha\\Downloads\\Sushant_image.jfif";
		
	WebElement Scenario_3 = driver.findElement(By.xpath("//input[@id='fu-filename-input']"));
	
	Scenario_3.sendKeys(sushant_img);
		
		


	}

}

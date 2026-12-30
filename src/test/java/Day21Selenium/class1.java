package Day21Selenium;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class class1 {

	public static void main(String[] args) {

		WebDriver driver = new ChromeDriver();

		driver.manage().window().maximize();

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));

		driver.get("https://www.amazon.com/");

		driver.findElement(By.xpath("//a[normalize-space()='Gift Cards']")).click();
		
		String URL = driver.getCurrentUrl();

		String title = driver.getTitle();

		System.out.println(URL);

		System.out.println(title);
		
		
	}

}

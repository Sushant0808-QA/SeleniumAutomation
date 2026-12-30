package Day44Annotation;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import Day43TestngDemo.BasePage_QaPlay;

public class TC_01_Form extends BasePage_QaPlay {
	
	
	@Test(priority=1, groups={"smoke"})
	void OpenForm()
	{
		WebElement Form_page = driver.findElement(By.xpath("//a[@data-card='forms-inputs']"));
		
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		wait.until(ExpectedConditions.visibilityOf(Form_page));
		
		Form_page.click();
		
		String Exp_text = driver.findElement(By.xpath("//span[text()='Type a Movie Name']")).getText();
		
	String	Actual_text = "Type a Movie Name";
	Assert.assertEquals(Exp_text, Actual_text);
	
	
		
	}
	
	
		
		
	}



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

public class TC_02_Fomr extends BasePage_QaPlay {
	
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

	@Test(priority = 2, groups={"regression"})
	void movieNameInput()
	{
		
		WebElement MovieName = driver.findElement(By.xpath("//input[@id='movieNameInput']"));
		
		MovieName.sendKeys("KING");
		
		WebElement submit = driver.findElement(By.xpath("//input[@id='movieNameInput']/following-sibling::button"));
		
		submit.click();
		
		//You entered: KING
		
		String act_result = "You entered: KING";
		
		String exp_Result = driver.findElement(By.xpath("//span[normalize-space()='You entered: KING']")).getText();
		
		SoftAssert sush = new SoftAssert();
		
		sush.assertEquals(act_result, exp_Result);
	}

    @Test(priority = 3, groups={"regression"})
    void clearAndAdd_text()
    {
        WebElement Append = driver.findElement(
            By.xpath("//input[@id='appendInput']"));

        Append.clear();
        Append.sendKeys("Sushant");
    }
}

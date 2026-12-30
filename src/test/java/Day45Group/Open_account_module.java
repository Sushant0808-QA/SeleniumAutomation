package Day45Group;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

public class Open_account_module extends Login_usebase {
	
	@Test (priority = 4, dependsOnMethods = {"click"}, groups = {"regr"})
	void opn_account_module()
	{
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		WebElement opn_acnt_mdl = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//a[@data-nav='accounts']")));
		
		opn_acnt_mdl.click();
		
		String title_1 = driver.findElement(By.xpath("//h1[normalize-space()='My Accounts']")).getText();
		
		String title_2 = "My Accounts";
		
		Assert.assertEquals(title_1, title_2);
		
	
	}
	
	@Test (priority = 5, dependsOnMethods = {"opn_account_module"}, groups={"regr"})
	void add_acount()
	{
		driver.findElement(By.xpath("//button[text()='Add Account']")).click();
		
		
	}
	
	

}


package DataDrivenTesting;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.time.Duration;

public class LoginTest extends baseclassDD {

    @Test(dataProvider = "Login", dataProviderClass = DataProviderClass.class)
    void logintest(String TC_Sr, String Login, String Password, String ExpectedResult) {

        driver.get("https://qaplayground.com/bank/login");

        System.out.println("Test Case: " + TC_Sr);

        driver.findElement(By.xpath("//input[@id='login-username']")).sendKeys(Login);

        driver.findElement(By.xpath("//input[@id='login-password']")).sendKeys(Password);

        driver.findElement(By.xpath("//button[text()='Sign In']")).click();

        String ActualResult;

        try {

            WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(5));

            WebElement dashboard = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                  By.xpath("//span[text()='Dashboard']")));

            if (dashboard.isDisplayed()) {

                ActualResult = "Pass";

                driver.findElement(By.xpath("//span[text()='Logout']")).click();
            }
            else {
                ActualResult = "Fail";
            }

        }
        catch (Exception e) {

            ActualResult = "Fail";
        }

        System.out.println("Expected Result: " + ExpectedResult);
        System.out.println("Actual Result: " + ActualResult);

        Assert.assertEquals(ActualResult, ExpectedResult,
                "Test case failed: " + TC_Sr);

    }
}

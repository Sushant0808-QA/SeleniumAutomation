package Day43TestngDemo;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public class testcase_02_21nov2026 extends BaseforDay43 {

    @Test
    void testcase2() {

        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));

        WebElement startbutton = wait.until(
            ExpectedConditions.elementToBeClickable(
                By.xpath("//a[normalize-space()='Start Free Trial']")
            )
        );

        startbutton.click();
    }
}
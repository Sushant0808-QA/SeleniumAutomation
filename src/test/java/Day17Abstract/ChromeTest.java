package Day17Abstract;

import org.testng.annotations.Test;

public class ChromeTest implements takeScreenshot, WebDriver1 {

	
	@Test (priority =1)
	public void screenshot() {

	    System.out.println("Screenshot captured");

	}

    @Test (priority = 2)
    public void openbrowser() {
    	
        System.out.println("Chrome browser opened");

    }

}
package Day21Selenium;

import org.testng.annotations.Test;

public class navigation extends baseclass{
	
	@Test
	void naviget() throws InterruptedException
	{
		Thread.sleep(2000);
		driver.navigate().to("https://tutorialsninja.com/demo/index.php?route=product/product&product_id=43");
		
		System.out.println("1st " +driver.getTitle());
		
		Thread.sleep(2000);
		
		driver.navigate().back();

		
		//back

		
		System.out.println("2nd " +driver.getTitle());
		
		Thread.sleep(2000);
		
		//forword
		
		driver.navigate().forward();
		

		
		System.out.println("3rd " +driver.getTitle());
		
		Thread.sleep(2000);
		
		//back and refresh
		
		driver.navigate().back();
		
		driver.navigate().refresh();
		

		
		System.out.println("4th " +driver.getTitle());



		
		
	}

}

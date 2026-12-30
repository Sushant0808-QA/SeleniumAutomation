package Day21Selenium;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

public class xpath1 extends baseclass {

	@Test
	void xpathAxes() {
		// text()
		boolean text = driver.findElement(By.xpath("//a[text()='MacBook']")).isDisplayed();
		
		boolean text1 = driver.findElement(By.xpath("//a[normalize-space()='MacBook']")).isDisplayed();

		
		System.out.println("text " +text);
		
		// contains

		boolean contains = driver.findElement(By.xpath("//input[contains(@name,'search')]")).isDisplayed();
		System.out.println("contains "+contains);
		
		// starts-with

		boolean starts_with = driver.findElement(By.xpath("//input[starts-with(@name,'sear')]")).isDisplayed();
		System.out.println("starts_with "+starts_with);


		// chained xpath //div[@class='image']/a/img[@title='MacBook']

		boolean chainned = driver.findElement(By.xpath("//div[@class='image']/a/img[@title='MacBook']")).isDisplayed();
		System.out.println("chainned "+chainned);
		
		// /parent::a 

		boolean parent = driver.findElement(By.xpath("//img[@title='MacBook']/parent::a")).isDisplayed();
		System.out.println("parent "+ parent);
		
		
		
		//  /child::a  
		
		boolean child =driver.findElement(By.xpath("//div[@class='image']/child::a/img[@title='iPhone']")).isDisplayed();
		
		System.out.println("child "+ child);
		
		//  /ancestor::div

			boolean price = driver.findElement(
				By.xpath("//h4/a[text()='MacBook']/ancestor::div[@class='caption']//p[@class='price']/span[1]")).isDisplayed();

	    System.out.println("price "+price);
	    
	    //  /descendant::img
	    
	    boolean descendant = driver.findElement(By.xpath("//div[@class='image']/descendant::img[@title='MacBook']")).isDisplayed();
	    
	    System.out.println("descdendant "+descendant);
	    
	    // /following-sibling::p
	    
	    boolean following_sibling = driver.findElement(By.xpath("//h4/a[normalize-space()='MacBook']/parent::h4/following-sibling::p[1]")).isDisplayed();
	    
	    System.out.println("following_sibling "+ following_sibling);
	    
	   // /preciding-sibling::a
	    
	    //span[normalize-space()='Ex Tax:$500.00']/parent::p[@class='price']/preceding-sibling::h4
	    
	    boolean preceding_sibling = driver.findElement(By.xpath("//span[normalize-space()='Ex Tax:$500.00']/parent::p[@class='price']/preceding-sibling::h4")).isDisplayed();
	    
	    System.out.println("preceding-sibling "+ preceding_sibling);
	    
	   

	}

}

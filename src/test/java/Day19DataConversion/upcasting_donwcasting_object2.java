package Day19DataConversion;

import org.testng.annotations.Test;

	public class upcasting_donwcasting_object2 {
		
		@Test (priority = 1)
		void upcastingtest()
		{
			WebDriver11 driver1 = new ChromeDriver1();
			
			driver1.openbrowser();
			driver1.openwebsite();
			
			
		}
		
		@Test (priority = 2)
		void downcastingtest()
		{
			System.out.println("---downcasting---");
			WebDriver11 driver1 = new ChromeDriver1();
			
			ChromeDriver1 chrome1 = (ChromeDriver1)driver1;
			
			chrome1.chromeMethod();
			driver1.openbrowser();
			driver1.openwebsite();
		
			
			
		}
		
		@Test(priority =3)
		void normal ()
		{
			
			System.out.println("----Normal object ----");
			WebDriver11 p = new WebDriver11();
			p.openbrowser();
			p.openwebsite();
			
			ChromeDriver1 C = new ChromeDriver1();
			C.chromeMethod();
			
		}
	
	}

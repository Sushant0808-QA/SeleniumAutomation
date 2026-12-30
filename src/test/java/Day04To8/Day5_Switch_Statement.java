package Day04To8;

import org.testng.annotations.Test;

public class Day5_Switch_Statement {
	
	
		String Status = "shipped";
		String paytype="cash";
		String product = "Onetime";
		
		@Test(priority=1)
		void statuscheck()
		{
			switch(Status)
			{
			
			case "in_progress" : System.out.println("status inpor"); break;
			case "deliver" : System.out.println("status deliver"); break;
			case "shipped" : System.out.println("shipped"); break;
			default : System.out.println("status not displayed");
			
			}
			
		}
			
		@Test(priority=2)
		void paytype1()
		{
			switch(paytype)
			{
			case "credit card" :System.out.println("card payment");break;
			case "debit card" : System.out.println("debit card payment");break;
			case "ACH" : System.out.println("ACH payment");break;
			case "cash" : System.out.println("cash done");break;
			default : System.out.println("payment unsuccessful");
			
			}
		}
		
		@Test(priority=3)
		void producttype()
		{
			
			switch(product)
			{
			case "subscription" : System.out.println("subscription pro"); break;
			case "onetime" : System.out.println("small onetime");break;
			case "Onetime" : System.out.println("capital onetime");break;
			default : System.out.println("not match");
			
			 
			
			}
		}			
		
	}



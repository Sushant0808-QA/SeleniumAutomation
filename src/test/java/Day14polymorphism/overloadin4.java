package Day14polymorphism;

import org.testng.annotations.Test;

public class overloadin4 {
	
	@Test
	void customer_details ()
	
	{
		overloadin3 sush = new overloadin3();
		
		sush.customer_details(1, "sushant");
		sush.customer_details(1, "sushant", "Sushant@gmail.com");
		
		
	}

}

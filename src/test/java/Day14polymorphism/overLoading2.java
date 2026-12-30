package Day14polymorphism;

import org.testng.annotations.Test;

public class overLoading2 {
	
	@Test
	void payment()
	{
		overloading1 sush = new overloading1();
		
		sush.pay(1200);
		sush.pay(1000, "upi");
		sush.pay("cash", 1500);
	}

}
   
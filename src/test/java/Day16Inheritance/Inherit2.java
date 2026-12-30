package Day16Inheritance;

import org.testng.annotations.Test;

public class Inherit2 extends inherit1 {
	
	@Test (priority=1)
	void check()
	{
		details1();
	}
	
	@Test (priority=2)
	void check2()
	{
		details2();
	}
	
	

}

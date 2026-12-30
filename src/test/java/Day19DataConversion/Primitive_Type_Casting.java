package Day19DataConversion;

import org.testng.annotations.Test;

public class Primitive_Type_Casting {
	
	@Test
	void premitivee()
	{
		
		//upcasting
		
		int i = 100;
		long l = i;
		
		System.out.println(l);
		
		double d = 12.5;
		
		int in = (int)d;
		System.out.println(in);
		
	}

}

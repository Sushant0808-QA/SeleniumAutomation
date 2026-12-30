package Day19DataConversion;

import org.testng.annotations.Test;

public class Primitive_String {
	// String.valueof(s);
	@Test
	void Other_To_String()
	{
		//int -> String
		
		int x = 100;
		String s = String.valueOf(x);
		
		// double -> String
		
		double d = 10.5;
		String d1= String.valueOf(d);
		
		boolean b = true;
		String b1= String.valueOf(b);
		
		char c = 'a';
		String c1 = String.valueOf(c);
		
		System.out.println(s);
		System.out.println(d1);
		System.out.println(b1);
		System.out.println(c1);

	}

}

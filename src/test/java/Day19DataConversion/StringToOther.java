 package Day19DataConversion;

import org.testng.annotations.Test;

public class StringToOther {
	//Integer.parseInt(s2);
	//Double.parsedouble(d1)
	@Test (priority=1)
	void String_int()
	{
		String s1="10";
		String s2="20";
		
		int sum = Integer.parseInt(s1)+ Integer.parseInt(s2);
		System.out.println(sum);
	}
	
	@Test (priority=2)
	void String_double()
	{
		String d1="10.5";
		double d = Double.parseDouble(d1);
		System.out.println(d);
	}
	@Test (priority=3)
	void String_boolean()
	{
		String b1 = "true";
		boolean b = Boolean.parseBoolean(b1);
		System.out.println(b);
		
	}
	
	@Test(priority=4)
	void String_char()
	{
		String a = "Apple";
		char c = a.charAt(2);
		System.out.println(c);
	}

}

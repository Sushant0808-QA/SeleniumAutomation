package Day04To8;

import org.testng.annotations.Test;

public class Day9_String {
	String s = "Welcome";
	@Test(priority=1)
	void teststring()
	{
		
		System.out.println(s.length());
		
		System.out.println(s.toUpperCase());
		
		System.out.println("--------------");
	}
	@Test(priority=2)
	void reverse()
	{
		System.out.println("-----reverse----");
		StringBuilder sb = new StringBuilder();
		
		String rev = sb.reverse().toString();
		System.out.println(rev);
		
	}
	
	@Test(priority=3)
	void remove_special_car()
	{
		String a = "sush%^((&%#ant";
		String ab = a.replaceAll("[^a-zA-Z0-9]","");
				
	}
	
	@Test(priority=4)
	void append1()
	{
		System.out.println("-------append---------");
		String sb = "Meera";
		StringBuilder ss = new StringBuilder(sb);
		
		StringBuilder MS = ss.append(" Shelake");
		
		System.out.println(MS);
	}

}

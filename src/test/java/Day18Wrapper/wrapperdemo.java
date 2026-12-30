package Day18Wrapper;

import org.testng.annotations.Test;

public class wrapperdemo {
	
	@Test
	void wrap()
	{
		//primitive
		int i =10;
		double d = 10.5;
		char c ='A';
		boolean b = true;
		
		//Autoboxing
		
		Integer iobj =i;
		Double dobj=d;
		Character cobj=c;
		Boolean bobj=b;
		
		System.out.println(iobj);
		System.out.println(dobj);

		System.out.println(cobj);
		System.out.println(bobj);
		
		System.out.println("-----------------");
		
		//unboxing
		int t=iobj;
		double e = dobj;
		char r = cobj;
		boolean n = bobj;
		
		System.out.println(t);
		System.out.println(e);
		System.out.println(r);
		System.out.println(n);

		

		
	}

}

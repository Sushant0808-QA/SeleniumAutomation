package Day15Encapsulation;

import org.testng.annotations.Test;

public class encap4 {
	
	@Test
	void encap()
	{
	encap3 sush = new encap3();
	
	sush.setid(1);
	sush.setname("sushant");
	sush.setemail("Email");
	

	
System.out.println(	sush.getid());	

System.out.println(sush.getname());
	}

}

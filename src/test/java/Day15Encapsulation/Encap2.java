package Day15Encapsulation;

import org.testng.annotations.Test;

public class Encap2 {

	@Test
	void encaptest() {

		encap1 e = new encap1();

		e.setiidd(10);
		e.setename("Sushant");
		e.zet("QA automation eng");

		System.out.println(e.getid());
		System.out.println(e.getEname());
		System.out.println(e.met());

	}

}

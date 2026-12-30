package Day14polymorphism;

import org.testng.annotations.Test;

public class overriding2 extends overriding1 {
	
	
	@Override // compulsary nahi ki @Override vaparane
	void payment()
	{
		System.out.println("payment using card");
	}
	
	@Test
	void confirm()
	{
		overriding1 ab = new overriding2();
		
		ab.payment();
	}

}

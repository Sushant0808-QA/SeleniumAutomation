package Day44Annotation;

import static org.testng.Assert.assertTrue;

import org.testng.Assert;
import org.testng.annotations.Test;

public class AssertionsDemo {

	
	@Test
	void testTitle()
	{
		String exp_title="Opencart";
		String act_title="Opencart2";
		
		/*if(exp_title.equals(act_title))
		{
			System.out.println("test passed");
		}
		else
		{
			System.out.println("test failed");
		}*/
		
		//Assert.assertEquals(exp_title, act_title);	
		
		if(exp_title.equals(act_title))
		{
			System.out.println("both are same");
			Assert.assertTrue(true);
			
		}
		
		else
		{
			System.out.println("both are not same");
			Assert.assertTrue(false);
		}
		
	}
}

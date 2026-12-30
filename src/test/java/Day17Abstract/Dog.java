package Day17Abstract;

import org.testng.annotations.Test;

public class Dog extends Animal {
	
	@Override 
	void sound()
	{
		System.out.println("dog barks");
		
	}
	
	@Test
	void checksount()
	{
		Dog D = new Dog();
		D.sound();
		
	}

}

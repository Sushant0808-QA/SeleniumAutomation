package Day14polymorphism;

public class overloading1 {
	
	void pay(int amount)
	{
		System.out.println("payment amount" + amount);
	}
	
	void pay(int amount, String mode)
	{
		System.out.println("payment amount" + amount);
		System.out.println("payment mode"+ mode);
	}
	
	void pay(String mode, int amount)
	{
		System.out.println("payment amount" + amount);
		System.out.println("payment mode"+ mode);
	}

}

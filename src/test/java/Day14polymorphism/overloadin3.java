package Day14polymorphism;

public class overloadin3 {
	
	
	void customer_details (int id, String name)
	{
		System.out.println("id -" + id + " name -" + name);
	}
	
	void customer_details (int id, String name, String email)
	{
		System.out.println("id- " + id + " name- " + name + " Email- " + email);
	}

}

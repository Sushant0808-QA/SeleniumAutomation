package Day04To8;

public class Day5Nested_if_else {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		
		boolean loggedIn = true;
		boolean paymentsuccesfull = false;
		
		if(loggedIn)
		{
			System.out.println("login successfully");
		
		
		if(paymentsuccesfull)
		{
			System.out.println("payment done");
		}
		else
		{
			System.out.println("payment failed");
		}
		}
		else
		{
			System.out.println("login failed");
		}

	}

}

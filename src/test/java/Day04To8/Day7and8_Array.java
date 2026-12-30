package Day04To8;

import org.testng.annotations.Test;

public class Day7and8_Array {
	
	@Test(priority=1)
	void single_dimensional()
	{
		int a[]= {10,20,30,60};
		int total_a = a.length;
		
		System.out.println("a.length " +total_a);
		
		int thNum = a[2];
		
		System.out.println("a[2] " + thNum);
		
		String BD = "Sushant";
		
		int total_text = BD.length();
		
		System.out.println("BD length  " + total_text);
		
		System.out.println("--------------------------");
		
		for(int sush:a)
		{
			System.out.println(sush);
		}
		
	}
	
	@Test (priority=2)
	
void double_dimentional()


{
	System.out.println("double_dimentional");
		String b[][]= {{"1","sushant"}, {"2","prashant"}, {"3","Meera"}
				
		};
		
		System.out.println("return size of row " + b.length); // return size of row
		System.out.println("return size of column " + b[0].length);  // return size of column
		
	for (int i=0; i<b.length; i++)
	{
		for (int j=0; j<b[i].length; j++)
		{
			System.out.print(b[i][j]);
		}
		System.out.println();
		
	}			
		
}
	
	@Test (priority = 3)
	
	void EnhancedLopp ()
	{
		System.out.println("------again--------");
		
		String bro [][]= {{"1","rahul"}, {"2", "saurav"}, {"3","rohini"},{"4","sushantp"}};
		
		for (String[] hdnl : bro)
		{
			for (String patil : hdnl)
			{
				System.out.print(patil + " ");
			}
			System.out.println();
			
		}
	}
	

}

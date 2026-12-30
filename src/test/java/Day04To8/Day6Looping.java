package Day04To8;

import org.testng.annotations.Test;

public class Day6Looping {	
		
		@Test(priority=1)
		void whileloop()
		{
			System.out.println("-----------1 te 5 ----------- ");
			int s = 1;
			
			while(s<=5)
			{
				System.out.println(s);
				s++;
				
			}
		
		}
		
		@Test(priority=2)
		void do_whilel_lop()
		{
			System.out.println("-----------6 te 10 ----------- ");

			int b = 6;
			do
			{
				System.out.println(b);
				b++;
			} while(b<=10);
		}
		
		@Test(priority=3)
		void forllop()
		{
			
			System.out.println("------------- 11 te 15 _--------");
			
			for(int ab=11; ab<=15; ab++)
			{
				System.out.println(ab);
			}
			
			
		}
		
		@Test(priority =4)
		void testcontinue()
		{
			System.out.println("------------- break continue --------");

			for(int d = 16; d<=20; d++)
			{
				if(d==17)
				{
					continue;
				}
				
				if(d==19)
				{
					break;
				}
				System.out.println(d);
				
			}
			
		}
		
		@Test(priority=5)
		void enhancedforloop()
		{
			String[] products= {"laptop", "mouse", "keyboard"};
			
			for(String sush:products)
			{
				System.out.println(sush);
			}
			
			int ab[]= {25,26,27,28,29};
			
			for(int Meera:ab)
			{
				System.out.println(Meera);
			}
		}
		
		@Test (priority = 6)
		void nov16()
		{
			for (int r = 21; r<=25; r++)
			{
				System.out.println(r);
			}
			
			System.out.println("-------------------");
			
			int rm[]= {30,31,32,33};
			
			for (int ms:rm)
			{
				System.out.println(ms);
			}
			
			for(int t = 30; t<=35; t++)
			{  
				System.out.println(t);
				
			}
			
			System.out.println("--------Last---------");
			
			int tm[][]= {{100, 200}, {300, 400}};
			
			for (int[] k:tm)
			{
				for (int kgf : k)
				{
					System.out.println(kgf);
				}
				
				
			}
			
			
		}

}

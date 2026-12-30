	package Day04To8;
	
	import org.testng.annotations.Test;
	
	public class Day12emp2 {
		
		 @Test(priority=0)
		    void dagi() {
				System.out.println("---------d2--------");

		day12emp1 s = new day12emp1();
		
		s.eid=14;
		s.ename="Meera";
		s.job="enjoinglife";
		
		s.d1();
		
		
		 }
	
		 @Test(priority=1)
		 void aba()
		 {
			 day12emp1 abaa = new day12emp1();
			 
			 abaa.d2(18, "rohini", "houswife");
		 }
		 
	}

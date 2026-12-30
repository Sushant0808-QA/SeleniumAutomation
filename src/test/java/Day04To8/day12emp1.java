package Day04To8;

import org.testng.annotations.Test;

public class day12emp1 {

    int eid;
    String ename;
    String job;

    @Test(priority=0)
    void display()
    {
        eid = 12;
        ename = "sushant";
        job = "QA automation tester";
    }

    @Test(priority=1)
    void d1()
    {
        System.out.println(eid);
        System.out.println(ename);
        System.out.println(job);
    }
    
    @Test(priority=2)
    void d2(int eid, String ename, String job)
    {
    	  System.out.println(eid);
          System.out.println(ename);
          System.out.println(job);
    }
}
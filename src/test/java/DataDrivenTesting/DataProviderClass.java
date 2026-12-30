package DataDrivenTesting;

import java.io.IOException;

import org.testng.annotations.DataProvider;

public class DataProviderClass {
	
	@DataProvider (name="Login")
	
	public Object[][] getData() throws IOException
	{
		Object data[][] = ExcelUtils.getExceldata();
		return data;
		
		
			
	}

}

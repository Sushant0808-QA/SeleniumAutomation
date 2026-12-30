package DataDrivenTesting;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtils {
	
	public static Object[][] getExceldata() throws IOException
	{
		
		// filepath need to add
		
    String filepath = "C:\\Users\\susha\\eclipse-workspace\\SeleniumAutomation\\TestData\\BCD.xlsx";
		
		// fileinput stream
		
		FileInputStream file = new FileInputStream(filepath);
		
		Workbook workbook1= WorkbookFactory.create(file);
		
		Sheet sheet = workbook1.getSheet("Sheet1");
		
		
		int totalrow = sheet.getLastRowNum();
		int totalcolumn = sheet.getRow(0).getLastCellNum();
		
		Object data[][] = new Object[totalrow][totalcolumn];
		
        DataFormatter formatter = new DataFormatter();
        
        for (int i = 1; i <= totalrow; i++) {

            Row row = sheet.getRow(i);

            for (int j = 0; j < totalcolumn; j++) {

                if (row == null || row.getCell(j) == null) {
                    data[i - 1][j] = "";
                }
                else {
                    data[i - 1][j] =
                            formatter.formatCellValue(row.getCell(j));
                }
            }
        }

        workbook1.close();
        file.close();

        return data;
		
		
		
		
		
		
		
	}

}

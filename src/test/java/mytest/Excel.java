package mytest;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.testng.annotations.DataProvider;

public class Excel {
	
	
	@DataProvider( )
	public static String[][] dataprovider() throws IOException {
		
		String data = "./xl/nnn.xlsx" ;
		
		
		
			XSSFWorkbook wb = new XSSFWorkbook(data);
		
	              XSSFSheet sheet =  wb.getSheetAt(0);
	             int z = sheet.getPhysicalNumberOfRows();
	           short x = sheet.getRow(0).getLastCellNum();
	          System.out.println(z +"   "+ x);
	          String[][] data1=new String[z][x];
	          
	             XSSFRow row;
				for (int i = 0; i <z; i++) {
					row = sheet.getRow(i);
				
	            XSSFCell cell;
				for (int j = 0; j < x; j++) {
					cell = row.getCell(j);
					// String a = cell.getStringCellValue();
				DataFormatter df = new DataFormatter();
				String b = df.formatCellValue(cell);
			           System.out.println(b);
			           data1[i-1][j]=b;
			           
				}
				}
				
				return data1;
		
		

	}

}

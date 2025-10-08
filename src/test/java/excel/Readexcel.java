package excel;

import java.io.IOException;

import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Readexcel {
	
	public String[][] readexcel(String data) throws IOException {
		try {
			XSSFWorkbook wf = new XSSFWorkbook(data);
			
			XSSFSheet sheet = wf.getSheetAt(0);
			int a = sheet.getPhysicalNumberOfRows();
			int b = sheet.getRow(0).getLastCellNum();
			String[][] data1 = new String[a][b];
			DataFormatter df = new DataFormatter();
			XSSFRow row;
			for (int i = 1; i <a; i++) {
				row = sheet.getRow(i);
				XSSFCell cell;
				for (int j = 0; j <b; j++) {
					cell = row.getCell(j);
					
				String d =	df.formatCellValue(cell);
				data1[i-1][j]=d;
				}
				
				
			}
			wf.close();
			return data1;
		} catch (IOException e) {
			
			e.printStackTrace();
			return null;
		}
		
		

}
}

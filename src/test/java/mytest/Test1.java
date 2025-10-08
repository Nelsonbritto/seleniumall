package mytest;




import java.io.IOException;
import java.util.concurrent.TimeUnit;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.Test;

public class Test1 {
	
	@Test
	public void test() throws IOException   {
		
		String xl = "C:\\Users\\User\\eclipse-workspace\\mytest\\xl\\nnn.xlsx";
		XSSFWorkbook wb = new XSSFWorkbook(xl);
		XSSFSheet sheet = wb.getSheetAt(0);
		
		XSSFRow row = sheet.getRow(1);
		System.out.println(row.getCell(1));
		
		

	}

}

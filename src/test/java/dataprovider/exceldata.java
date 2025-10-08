package dataprovider;



import org.testng.annotations.BeforeTest;

import org.testng.annotations.Test;

import base.Base;


public class exceldata extends Base{
	
	@BeforeTest
	public void setdata() {
		xl="C:\\Users\\User\\eclipse-workspace\\mytest\\xl\\nnn.xlsx";
	}
	
	
	@Test(dataProvider = "data" , dataProviderClass = Dataprovi.class)
	public void getdata(String[] data) {
		System.out.println(data[0]);
		System.out.println(data[1]);
	}
	
	

}

package dataprovider;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

import base.Base;

public class Exceldata1 extends Base {
	
	@BeforeTest
	public void setdata() {
		xl="./xl/a.xlsx";
	}
	
	
	@Test(dataProvider = "data" , dataProviderClass = Dataprovi.class)
	public void getdata(String[] data) {
		System.out.println(data[0]);
		System.out.println(data[1]);
	}

}

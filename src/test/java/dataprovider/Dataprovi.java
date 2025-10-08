package dataprovider;

import java.io.IOException;


import org.testng.annotations.DataProvider;

import base.Base;
import excel.Readexcel;

public class Dataprovi extends Base {
	@DataProvider(name = "data",parallel = false)
	public String[][] readexcelfirst() throws IOException {
		System.out.println(xl);
		Readexcel rx = new Readexcel();
		return rx.readexcel(xl);
		
		
	}

}

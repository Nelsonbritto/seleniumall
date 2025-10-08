package mytest;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestForPriority {
	


@Test(dataProvider = "dataprovider" , dataProviderClass = Excel.class)
	public void login(String data[])
	{
		System.out.println(data[0]);
		System.out.println(data[1]);
		
		}

	}



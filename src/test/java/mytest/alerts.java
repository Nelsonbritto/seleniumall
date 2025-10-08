package mytest;



import java.io.File;
import java.io.IOException;
import java.util.List;
import java.util.concurrent.TimeUnit;

import org.apache.commons.math3.ode.events.FieldEventHandler;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.GeckoDriverInfo;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.github.bonigarcia.wdm.WebDriverManager;


public  class alerts {

	public static void main(String[] args) throws ArithmeticException  {
		
		//WebDriverManager.firefoxdriver().setup();

//		RemoteWebDriver driver = new ChromeDriver();
//		driver.manage().timeouts().implicitlyWait(2000, TimeUnit.SECONDS);
//	driver.get("https://letcode.in/frame");
//	driver.switchTo().frame(0);
//	driver.findElement(By.name("fname")).sendKeys("nelson britto");
//	driver.findElement(By.name("lname")).sendKeys("arockiasamy");
//	driver.switchTo().frame(1);
//	
//	driver.findElement(By.name("email")).sendKeys("nelsontwis123@gmail.com");
//	

	
	
int a = 10;
int b=0;


	try {
		b=a%0;
		
		System.out.println(b);
	} catch (ArithmeticException e) {
		
		e.printStackTrace();
	//throw new RuntimeException();

}
	
	System.out.println(a);



	
	
	//driver.quit();
	}
}



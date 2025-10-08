package mytest;



import java.io.File;
import java.io.IOException;

import org.apache.commons.math3.ode.events.FieldEventHandler;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;


public  class screenshot {
@Test(priority = 0 , invocationCount = 3, invocationTimeOut = 20000 , enabled = true)
	public  void main() throws IOException  {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();
		
		driver.get("https://letcode.in/test");
		File src = driver.getScreenshotAs(OutputType.FILE);
		File dest = new File("./images/seq1.png");
		FileHandler.copy(src, dest);
		driver.quit();
		
//		File src1 = driver.findElement(By.xpath("//div[contains(@class,'columns is-multiline is-mobile')]"
//				+ "/div[1]")).getScreenshotAs(OutputType.FILE);
//		File dest1 = new File("./images/sr2.png");
//		FileHandler.copy(src1, dest1);
//		
//		
//		File src2 = driver.findElement(By.xpath("//img[@alt='edit']")).getScreenshotAs(OutputType.FILE);
//		File dest2 = new File("./images/sr3.png");
//		FileHandler.copy(src2, dest2);
//		
	}
}

	

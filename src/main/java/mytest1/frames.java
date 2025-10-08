package mytest1;



import java.io.File;
import java.io.IOException;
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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


public  class frames {

	public static void main(String[] args)   {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://letcode.in/test");
		driver.findElement(By.linkText("Inner HTML")).click();
		driver.switchTo().frame(0);
		String name = driver.findElement(By.className("label")).getText();
		System.out.println(name);
		driver.findElement(By.name("fname")).sendKeys("nelson");
		String a =driver.findElement(By.name("lname")).getAttribute("placeholder");
		System.out.println(a);
		driver.findElement(By.name("lname")).sendKeys("britto");

		driver.switchTo().frame(1);
		driver.findElement(By.name("email")).sendKeys("nelsontwis123");


		driver.quit();
	}
}



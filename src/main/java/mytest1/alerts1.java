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


public  class alerts1 {

	public static void main(String[] args) throws IOException  {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);

		driver.get("https://letcode.in/");
		driver.findElement(By.id("testing")).click();
		driver.findElement(By.linkText("Dialog")).click();
		driver.findElement(By.id("accept")).click();
		driver.switchTo().alert().accept();

		driver.findElement(By.id("confirm")).click();
		Alert alert = driver.switchTo().alert();
		System.out.println( alert.getText());
		alert.accept();
		
		driver.findElement(By.id("prompt")).click();
		alert.sendKeys("nelson britto");
		System.out.println(alert.getText());
		alert.accept();
		driver.quit();








	}
}



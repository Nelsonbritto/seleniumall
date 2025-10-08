package mytest;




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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

public  class radio {
@Test
	public  void main()   {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://letcode.in/radio");
		driver.findElement(By.id("yes")).click();
		WebElement s1 = driver.findElement(By.name("one"));
		WebElement s2 = driver.findElement(By.id("two"));
		s1.click();
		s2.click();
		if(s1.isSelected() && s2.isSelected())
		{
			System.out.println("multiclick");
			
		}
		else
			System.out.println("oneclick");
		
		
		WebElement s3 = driver.findElement(By.name("nobug"));
		WebElement s4 = driver.findElement(By.id("bug"));
		s3.click();
		s4.click();
		if(s3.isSelected() && s4.isSelected())
		{
			System.out.println("muticlick bug");
			
		}
		else
			System.out.println("no bug");
		System.out.println(driver.findElement(By.id("foo")).isSelected()+ "foo");
		System.out.println(driver.findElement(By.id("notfoo")).isSelected()+ "bar");
		
		System.out.println(driver.findElement(By.id("maybe")).isEnabled() + "enabled");
		System.out.println(driver.findElement(By.xpath("(//input[@type='checkbox'])[1]")).isSelected() + "selected");
		driver.findElement(By.xpath("(//input[@type='checkbox'])[2]")).click();
		
		driver.quit();
	}
}



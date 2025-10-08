package mytest1;



import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Set;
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


public  class webtable {

	public static void main(String[] args)   {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		WebDriverWait wait = new WebDriverWait(driver, 10);

		driver.get("https://letcode.in/table");
	WebElement table =  driver.findElement(By.id("simpletable"));
	List<WebElement> head = table.findElements(By.tagName("th"));
	
	for (WebElement h1 : head) {
		System.out.println(h1.getText());
		
	}
	System.out.println(head.get(2).getText());
	
	List<WebElement> row = table.findElements(By.cssSelector("tbody tr"));
	
	
	for (int i = 0; i < row.size(); i++)
	{
	List<WebElement> colm =	row.get(i).findElements(By.tagName("td"));
	System.out.println(colm.get(1).getText());
	
	if(colm.get(1).getText().equals("Man"))
	{
		colm.get(3).findElement(By.tagName("input")).click();
	}
		
	}
	
	



	}
}



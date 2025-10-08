package mytest1;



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
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


public  class dropdown {

	public static void main(String[] args)   {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.get("https://letcode.in/test");
		driver.findElement(By.linkText("Drop-Down")).click();
		WebElement fruit =  driver.findElement(By.id("fruits"));
		Select select = new Select(fruit);
		select.selectByIndex(2);
		System.out.println(	select.isMultiple());

		WebElement hero = driver.findElement(By.id("superheros"));
		Select h1 = new Select(hero);
		h1.selectByIndex(1);
		h1.selectByIndex(3);
		List<WebElement> h2 =	h1.getAllSelectedOptions();

		for (WebElement h3 : h2) {
			System.out.println(h3.getText());

		}
		System.out.println(h1.isMultiple());

		WebElement l1 =driver.findElement(By.id("lang"));
		Select l2 = new Select(l1);
		List<WebElement> l3 =l2.getOptions();

		int a =l3.size();
		l2.selectByIndex(a-1);

		for (WebElement l4 : l3) {
			System.out.println(l4.getText());

		}

		WebElement cn = driver.findElement(By.id("country"));
		Select cn1 = new Select(cn);
		cn1.selectByValue("India");
		System.out.println(cn1.getFirstSelectedOption().getText());

		driver.quit();

	}
}



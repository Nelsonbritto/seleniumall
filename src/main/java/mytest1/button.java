package mytest1;

import java.awt.Desktop.Action;
import java.awt.Dimension;
import java.awt.RenderingHints.Key;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.Scanner;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.Rectangle;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.Wait;
import org.openqa.selenium.support.ui.WebDriverWait;


public  class button {

	public static void main(String[] args) {

		RemoteWebDriver driver = new ChromeDriver();
		Actions action = new Actions(driver);

		driver.get("https://letcode.in/");
		driver.findElement(By.id("testing")).click();
		driver.findElement(By.linkText("Click")).click();
		driver.findElement(By.id("home")).click();
		driver.navigate().back();
		WebElement location = driver.findElement(By.id("position"));
		System.out.println(location.getLocation());
		String color = driver.findElement(By.id("color")).getCssValue("background-color");
		System.out.println(color);
		WebElement size = driver.findElement(By.id("property"));
		System.out.println(size.getSize());
		boolean button = driver.findElement(By.id("isDisabled")).isEnabled();
		System.out.println(button);
		WebElement hold = driver.findElement(By.xpath("//h2[.='Button Hold!']"));
		action.clickAndHold(hold).perform();
		driver.quit();

	


	}

}

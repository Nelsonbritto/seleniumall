package mytest;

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
import org.testng.annotations.Test;


public  class input {
@Test
	public static void main() {

		RemoteWebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();

		driver.get("https://letcode.in/");
		driver.findElement(By.id("testing")).click();
		driver.findElement(By.linkText("Edit")).click();
		String name = driver.findElement(By.xpath("//label[.='Enter your full Name']")).getText();
		System.out.println(name);
		driver.findElement(By.id("fullName")).sendKeys("nelson britto");
		driver.findElement(By.id("join")).sendKeys(" + person",Keys.TAB);
		String inside = driver.findElement(By.id("getMe")).getAttribute("value");
		System.out.println(inside);
		driver.findElement(By.id("clearMe")).clear();
		boolean confirmText =  driver.findElement(By.id("noEdit")).isEnabled();
		System.out.println(confirmText);
		String readOnly = driver.findElement(By.id("dontwrite")).getAttribute("readonly");
		System.out.println(readOnly);
		driver.quit();


	}

}

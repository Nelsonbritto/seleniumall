package mytest;

import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import java.util.concurrent.TimeUnit;

import org.apache.xpath.operations.Equals;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Test {

	public static void main(String[] args) throws IOException {
		RemoteWebDriver driver = new ChromeDriver();
		WebDriverWait wait = new WebDriverWait(driver, 10);
		driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
		driver.manage().window().maximize();
		Actions action = new Actions(driver);

driver.get("https://letcode.in/table");
WebElement table = driver.findElement(By.id("simpletable"));
List<WebElement> header = table.findElements(By.tagName("th"));
for (WebElement h1 : header) {
	
	System.out.println(h1.getText());
	
}

List<WebElement> row = table.findElements(By.cssSelector("tbody tr"));
for (int i = 0; i < row.size(); i++) {
	List<WebElement> data = row.get(i).findElements(By.tagName("td"));
	for (int j = 0; j <data.size(); j++) {
		if(data.get(j).getText().equals("Man") ) {
		System.out.println(data.get(j).getText());
		WebElement input = row.get(i).findElement(By.tagName("input"));
		input.click();
		}
	}
}


	}

}

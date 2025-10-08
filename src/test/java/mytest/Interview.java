package mytest;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Interview {
public static void main(String[] args) {
	
RemoteWebDriver driver = new ChromeDriver();
Actions action = new Actions(driver);
WebDriverWait wait = new WebDriverWait(driver, 20);
driver.manage().window().maximize();
driver.manage().timeouts().implicitlyWait(10, TimeUnit.SECONDS);
driver.get("https://letcode.in/button");
driver.findElement(By.xpath("//button[@class='button is-link']")).click();
driver.navigate().back();
WebElement position = driver.findElement(By.xpath("(//button[contains(@class,'button is-link')])[2]"));
System.out.println(position.getLocation());
System.out.println(driver.findElement(By.xpath("(//button[@class='button is-primary'])[1]")).getCssValue("background-color"));
System.out.println(driver.findElement(By.xpath("(//button[@class='button is-primary'])[1]")).getSize());
System.out.println(driver.findElement(By.xpath("(//button[@class='button is-primary'])[1]")).isEnabled());

WebElement hold = driver.findElement(By.xpath("//h2[contains(.,'Button Hold!')]"));

action.clickAndHold(hold).perform();


WebElement ch = driver.findElement(By.xpath("//h2[contains(.,' Button has been long pressed')]"));

System.out.println(ch.getText());
action.release(ch).perform();



//driver.quit();
}
}

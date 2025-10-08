package mytest;

import java.nio.channels.SelectableChannel;
import java.util.NoSuchElementException;
import java.util.concurrent.ConcurrentHashMap.KeySetView;
import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.Test;

import net.bytebuddy.asm.Advice.Enter;

public class Gmailcreation  {
	
	RemoteWebDriver driver;
	@Test
	public void gmail  () throws Exception
	{
		int n=1;
		driver = new ChromeDriver();
		driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
		driver.get("https://accounts.google.com/v3/signin/identifier?continue=https%3A%2F%2Fwww.google.com%2Fsearch%3Fq%3Dgmail%2Blogin%26oq%3Dgmail%2Blo%26pf%3Dcs%26sourceid%3Dchrome%26ie%3DUTF-8&ec=GAZAAQ&hl=en&ifkv=AeZLP98SJI3j7sWhEDNmFtTTbmcx-SGb-w6odZWxGCTyIjQHrMmErXs1B6UB42ROXPRbMu0OuKoWGA&passive=true&flowName=GlifWebSignIn&flowEntry=ServiceLogin&dsh=S-2011570006%3A1734530211842412&ddm=1");
	driver.findElement(By.xpath("//span[contains(.,'Create account')]")).click();
	
	driver.findElement(By.xpath("//span[.='For my personal use']")).click();
	driver.findElement(By.name("firstName")).sendKeys("nnn");
	driver.findElement(By.name("lastName")).sendKeys("aaa");
	driver.findElement(By.xpath("//span[.='Next']")).click();
	
	WebElement month = driver.findElement(By.cssSelector("select#month"));
	Select select = new Select(month);
	select.selectByIndex(1);
	
	 driver.findElement(By.id("day")).sendKeys("05");
	
	
	 driver.findElement(By.id("year")).sendKeys("1990");
	 
	WebElement gender =  driver.findElement(By.id("gender"));
	Select select2 = new Select(gender);
	select2.selectByIndex(1);
	
	driver.findElement(By.xpath("//span[.='Next']")).click();

//		driver.findElement(By.id("selectionc4")).click();
//	driver.findElement(By.name("Username")).sendKeys("nnnaaannnaaa98765432"+n);
//	
//	driver.findElement(By.xpath("//span[.='Next']")).click();

		driver.findElement(By.name("Username")).sendKeys("nnnaaannnaaa98765432"+n);
	driver.findElement(By.xpath("//span[.='Next']")).click();
	

//driver.findElement(By.name("Username")).sendKeys("nnnaaannnaaa98765432"+n);
//driver.findElement(By.xpath("//span[.='Next']")).click();
//	
//
	driver.findElement(By.name("Passwd")).sendKeys("NNNaaa@123");
	WebElement pw = driver.findElement(By.name("PasswdAgain"));
	WebDriverWait wait = new WebDriverWait(driver, 20);
	wait.until(ExpectedConditions.visibilityOf(pw)).sendKeys("NNNaaa@123");
	driver.findElement(By.xpath("//span[.='Next']")).click();
	driver.findElement(By.id("phoneNumberId")).sendKeys("91984757",Keys.ENTER);
// 	WebElement nxt = driver.findElement(By.xpath("//span[.='Next']"));
// 	wait.until(ExpectedConditions.visibilityOf(nxt)).click();
	
	}

}

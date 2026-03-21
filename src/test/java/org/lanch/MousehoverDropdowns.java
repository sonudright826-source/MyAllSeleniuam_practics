package org.lanch;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import javax.swing.Action;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MousehoverDropdowns {

	public static void main(String[] args) throws InterruptedException, AWTException {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag");
		driver.manage().window().maximize();
//		WebElement clickButton = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
//		clickButton.click();
		
	   Actions  a = new Actions(driver);
	   WebElement login = driver.findElement(By.xpath("//*[@id='nav-link-accountList']/child::a"));
//	   a.moveToElement(login).perform();
	   a.contextClick(login).perform();
//	   a.doubleClick(login).perform();
	  

	   
	   Thread.sleep(2000);

	   
//	   WebElement list = driver.findElement(By.xpath("//*[text()='Create a Wish List']"));
//	   a.moveToElement(list).perform();
	   
//	   WebElement login = driver.findElement(By.xpath("//*[text()='EN']"));
//		a.moveToElement(login).perform();
		
		
		
		
		
//		Actions a = new Actions(driver);
//		WebElement login = driver.findElement(By.xpath("//div[@id='nav-link-accountList']/child::a"));
//	a.moveToElement(login).perform();
		//a.contextClick(login).perform();
//		a.doubleClick(login).perform();
		
//		driver.findElement(By.xpath("//*[text()='Create a Wish List']")).click();
		
		
//		WebElement flagIndia = driver.findElement(By.xpath("//*[@id='icp-nav-flyout']/child::a"));
		//a.moveToElement(flagIndia).perform();
//		a.contextClick(flagIndia).perform();
//		a.doubleClick(flagIndia).perform();
//		WebElement hindi = driver.findElement(By.xpath("(//*[text()='हिन्दी'])[1]"));

	}

}

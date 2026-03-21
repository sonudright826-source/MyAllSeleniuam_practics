package org.lanch;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.util.ArrayList;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Action;
import org.openqa.selenium.interactions.Actions;

public class WindowHandiling {

	public static void main(String[] args) throws AWTException, InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
//		driver.get("https://www.facebook.com/");
		
		
		
		driver.get("https://www.amazon.in/?&tag");

		
		Actions a =new Actions(driver);
		WebElement login = driver.findElement(By.xpath("//*[@id='nav-link-accountList']/child::a"));
		
		a.contextClick(login).perform();
		
		Robot r = new Robot();
		r.keyPress(KeyEvent.VK_DOWN);
		r.keyRelease(KeyEvent.VK_DOWN);
		
		r.keyPress(KeyEvent.VK_ENTER);
		r.keyRelease(KeyEvent.VK_ENTER);
		
		String parent = driver.getWindowHandle();
		Set<String> allids = driver.getWindowHandles();
		
//		ArrayList<String> ids = new ArrayList<String>();
//		ids.addAll(allids);
//		ids.get(1);
		
		for(String id : allids) {
			if(!id.equals(parent)) {
				driver.switchTo().window(id);
			}
		}
		
		
		
		
		
		
		
		
		
		
		
		

//		Actions a = new Actions(driver);
//		WebElement forgot = driver.findElement(By.xpath("//*[text()='Forgotten password?']"));
//		
		
	
		
		
//		a.contextClick(forgot).perform();
//		
//		Robot r = new Robot();
//		r.keyPress(KeyEvent.VK_DOWN);
//		r.keyRelease(KeyEvent.VK_DOWN);
//		
//		
//		r.keyPress(KeyEvent.VK_ENTER);
//		r.keyRelease(KeyEvent.VK_ENTER);
//		
//		//String parent = driver.getWindowHandle();
//		Set<String> allIds = driver.getWindowHandles();
//		
//		ArrayList<String> ids = new ArrayList<String>();
//		ids.addAll(allIds);
//		ids.get(2);
		
//		for(String id : allIds) {
//			if(!id.equals(parent)) {
//				
//			
//			
//		}
		 
		
		Thread.sleep(2000);
		
	}

}
package org.lanch;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class AlertsHendling {
	
	

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://demoqa.com/alerts");
		
		///  narmal alert
		
		WebElement alert = driver.findElement(By.xpath("//*[@id='alertButton']"));
		alert.click();
		Thread.sleep(2000);
		Alert a = driver.switchTo().alert();
//		a.accept();
//		a.dismiss();
		a.getText();
		
//		WebElement alert = driver.findElement(By.xpath("//*[@id='alertButton']"));
//		alert.click();
//		Thread.sleep(2000);
//		Alert a = driver.switchTo().alert();
//		a.accept();
		
		//   Comfirmation Alert
//		
//		WebElement alert = driver.findElement(By.xpath("//*[@id='confirmButton']"));
//		alert.click();
//		Thread.sleep(2000);
//		Alert a = driver.switchTo().alert();
//		a.accept();
//		a.dismiss();
		
		//   promt Alert
		
//		driver.findElement(By.xpath("//*[@id='promtButton']")).click();
//		Thread.sleep(2000);
//		Alert a = driver.switchTo().alert();
//		a.getText();
		
	}

}

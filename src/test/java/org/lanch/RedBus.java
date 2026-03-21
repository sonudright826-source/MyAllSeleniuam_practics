//package org.lanch;
//
//import java.util.List;
//
//import org.openqa.selenium.By;
//import org.openqa.selenium.WebElement;
//import org.openqa.selenium.chrome.ChromeDriver;
//
//public class RedBus {
//
//	public static void main(String[] args) {
//		ChromeDriver driver = new ChromeDriver();
//		driver.manage().window().maximize();
//		driver.manage().deleteAllCookies();
//		driver.get("https://www.redbus.in/");
//		
//		//driver.manage().deleteAllCookies();
////		WebElement usertextForm = driver.findElement(By.xpath("//div[text()='From']"));
////		usertextForm.click();
////		usertextForm.sendKeys("Patna");
////		WebElement redBus = driver.findElement(By.className("label___586c63 "));
////		redBus.sendKeys("HydraBad");
//		//
//		
//		String s = "B";
//	
//		List<WebElement> elements = driver.findElements(By.xpath("//*[text()='Info']/following-sibling::div/a"));
//		for(WebElement  e: elements) {
////			System.out.println(e.getText());
//			if(e.getText().endsWith(s)) {
//				System.out.println(e);
//			}
//			
//		}
//
//	}
//
//}


package org.lanch;

import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class RedBus {

	public static void main(String[] args) throws InterruptedException {
		
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		
		driver.get("https://www.redbus.in/");
		
		WebElement element = driver.findElement(By.xpath("//div[text()='From']"));
		element.click();
//		WebElement element2 = driver.findElement(By.xpath("//div[text()='To']"));
//		element2.click();
//		Thread.sleep(3000);
//		
//		List<WebElement> elements = driver.findElements(By.xpath("//*[text()='Info']/following-sibling::div/a"));
//		
//		System.out.println("Elements starting with letter 'B':");
//		System.out.println("----------------");
//		
//		for(WebElement e : elements) {
//			String text = e.getText().trim();  
//			
//			if(text.startsWith("B")) {        
//				System.out.println(text);
//			}
//		}
//		
//		driver.quit(); 
	}
}

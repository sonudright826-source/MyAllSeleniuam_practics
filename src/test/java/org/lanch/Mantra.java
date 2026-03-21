package org.lanch;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Mantra {
	

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.flipkart.com/");
		
//		List<WebElement> elements = driver.findElements(By.xpath("//*[text()='GROUP COMPANIES']/following-sibling::a"));
//		for(WebElement e : elements) {
//			System.out.println(e.getText());
//		}
		
		List<WebElement> elements = driver.findElements(By.xpath("//*[text()='ABOUT']/following-sibling::a"));
		for(WebElement e : elements ) {
			System.out.println(e.getText());
		}
	}

}

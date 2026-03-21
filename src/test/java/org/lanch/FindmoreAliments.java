package org.lanch;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FindmoreAliments {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://demoqa.com/checkbox");
		driver.findElement(By.xpath("//*[@title='Toggle']")).click();
		String s = "Documents";
		List<WebElement> elements = driver.findElements(By.xpath("//*[@class='rct-title']"));
		for(WebElement e : elements) {
			if(e.getText().equals(s)) {
				e.click();
			}
		}
		
//		driver.findElement(By.xpath("(//*[@title='Toggle'])[2]")).click();
//		driver.findElement(By.xpath("//*[text()='Notes']")).click();
		
		

		}
		
		}



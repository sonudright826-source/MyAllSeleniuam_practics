package org.lanch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Navigate {

	public static void main(String[] args) throws InterruptedException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		//driver.navigate().to("https://www.amazon.com/");
		WebElement userText = driver.findElement(By.id("email"));
		userText.sendKeys("sonudright@gmail.com");
		WebElement passWord = driver.findElement(By.id("pass"));
		passWord.sendKeys("9631585973");
		WebElement logine = driver.findElement(By.name("login"));
		logine.click();
//		Thread.sleep(5000);
//		driver.navigate().back();
//		Thread.sleep(5000);
//		driver.navigate().forward();
//		Thread.sleep(5000);
//		driver.navigate().refresh();
		
	}

}

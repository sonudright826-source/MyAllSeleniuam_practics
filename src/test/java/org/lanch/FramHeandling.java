package org.lanch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class FramHeandling {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://netbanking.hdfcbank.com/netbanking");
//		driver.switchTo().frame(0);
//		driver.switchTo().frame("login_page");
		
		WebElement f = driver.findElement(By.xpath("//*[@name='login_page']"));
		driver.switchTo().frame(f);
		
WebElement element = driver.findElement(By.xpath("//*[@name='fldLoginUserId']"));
element.sendKeys("Sonu Dright");
		
		
}

}

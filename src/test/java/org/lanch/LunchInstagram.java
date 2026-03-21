package org.lanch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LunchInstagram {

	public static void main(String[] args) {
ChromeDriver driver = new ChromeDriver();
driver.get("https://www.instagram.com/");
driver.manage().window().maximize();
WebElement userText = driver.findElement(By.xpath("//input[@aria-label='Phone number, username, or email']"));
userText.sendKeys("sonudright@gmail.com");
WebElement textPass = driver.findElement(By.xpath("//input[@aria-label='Password']"));
textPass.sendKeys("9631585973");
WebElement clicks = driver.findElement(By.xpath("//div[text()='Log in']"));
clicks.click();

	}

}

package org.lanch;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Amazonbrawser {
	

	
	
	public static void main(String[] args) throws IOException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.amazon.com/");
		
		WebElement element = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
		element.click();
		WebElement element2 = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		element2.sendKeys("I phone");
		WebElement element3 = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
		element3.click();
		
		
		TakesScreenshot t = (TakesScreenshot) driver;
		
		File src = t.getScreenshotAs(OutputType.FILE);
		
		File des = new File("C:\\Users\\Sonu Dright\\Desktop\\javaSelenium\\SeleniumAutomation\\tekscreenshort/tssc.png");
		FileUtils.copyToDirectory(src, des);
	}

}

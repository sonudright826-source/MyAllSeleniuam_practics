package org.lanch;

import java.io.File;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.chrome.ChromeDriver;

public class ScreenShort {

	public static void main(String[] args) throws IOException {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");

		
		
		TakesScreenshot t = (TakesScreenshot)driver;
		File src = t.getScreenshotAs(OutputType.FILE);
		File des = new File("C:\\Users\\Sonu Dright\\Desktop\\javaSelenium\\SeleniumAutomation\\ScreenShort/mysst.png");
		FileUtils.copyFileToDirectory(src, des);
		
		
		
		
//		 TakesScreenshot t =  (TakesScreenshot)driver;
//		 File src = t.getScreenshotAs(OutputType.FILE);
//		 File des = new File("C:\\Users\\Sonu Dright\\Desktop\\javaSelenium\\SeleniumAutomation\\ScreenShort/mysst.png");
//		 FileUtils.copyFileToDirectory(src, des );
		 
	}

}

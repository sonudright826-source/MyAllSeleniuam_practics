package org.lanch;

import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LanchBrowser {

	public static void main(String[] args) throws InterruptedException {
//		ChromeDriver driver = new ChromeDriver();
//		driver.get("https://www.facebook.com/");
//		String title = driver.getTitle();
//		System.out.println(" title is "+title);
//		
//		String currentUrl = driver.getCurrentUrl();
//		System.out.println("CurrentUrl is "+currentUrl);
//		String pageSource = driver.getPageSource();
//		System.out.println(pageSource);
//		
//		driver.close();
//		//driver.quit();
//		
//		ChromeDriver driver1 = new ChromeDriver();
//		driver1.get("https://www.instagram.com/");
//		String title2 = driver1.getTitle();
//		System.out.println("This  title is "+title2);
//		String currentUrl2 = driver1.getCurrentUrl();
//		System.out.println("Current Url is "+currentUrl2);
//		String pageSource2 = driver1.getPageSource();
//		System.out.println(pageSource2);
//		driver1.close();
//		//driver1.quit();
//		
//		ChromeDriver driver3 = new ChromeDriver();
//		driver3.get("https://www.flipkart.com/");
//		String title3 = driver3.getTitle();
//		System.out.println("This is a title "+title3);
//		String currentUrl3 = driver3.getCurrentUrl();
//		System.out.println("Current Url is "+currentUrl3);
//		String pageSource3 = driver3.getPageSource();
//		System.out.println(pageSource3);
//	   // driver3.close();
//		//driver3.quit();
		
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.navigate().to("https://www.amazon.com/");
		Thread.sleep(2000);
		driver.navigate().back();
		driver.navigate().forward();
		driver.navigate().refresh();
		
//		String title = driver.getTitle();
//		System.out.println("This is Tytle  " + title);
//		String currentUrl = driver.getCurrentUrl();
//		System.out.println("this is CurentUrl " + currentUrl);
//		String pageSource = driver.getPageSource();
//		System.out.println("this is CurrentUrl " + pageSource);
//		Dimension d = new Dimension(800,600);
//		driver.manage().window().setSize(d);
//		Point p = new Point(200, 300);
//		driver.manage().window().setPosition(p);
		
	//	driver.close();
	//	driver.quit();
		
		
		
		
		
		

	}
	
}

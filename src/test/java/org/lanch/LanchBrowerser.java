package org.lanch;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LanchBrowerser {

	public static void main(String[] args) {
		FirefoxDriver drivers = new FirefoxDriver();
		  drivers.manage().window().maximize();
		 // drivers.manage().deleteAllCookies();
		drivers.get("https://www.amazon.in/");
		WebElement usertextBox = drivers.findElement(By.name("field-keywords"));
		usertextBox.sendKeys("voltas ka ac ");
		WebElement clickSearch = drivers.findElement(By.className("nav-search-submit"));
		clickSearch.click();
		
		
//	  Dimension d = new Dimension(500, 1000);
//	  drivers.manage().window().setSize(d);
//	  Point p = new Point(200, 200);
//	  drivers.manage().window().setPosition(p);
		
//		WebElement element = drivers.findElement(By.id("id"));
//		element.click();
		
		
		
		
	
	  
		
		
		
		
		
		
	}

}

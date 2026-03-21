package org.newbase;

import org.lanch.LanchBrowser;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;


public class NewBaseClass {
	
	public static WebDriver driver;

public static void LanchBrowser(String browser, String url) {
if(browser.equals("Chrome")) {
	driver = new ChromeDriver();
	
	
}else if(browser.equals("Edge")) {
	driver = new EdgeDriver();
}else {
	System.out.println("plese enter a valid browser");
	
}
driver.manage().window().maximize();
driver.manage().deleteAllCookies();
driver.get(url);

}

public  String getValueToText(WebElement e) {
if(e.isDisplayed()&&e.isEnabled()) {
	 return e.getText();
	 
	 
}
else {
	System.out.println("the element is either not evulable");
}

return null;
}


public static void clickOnButton(WebElement e) {
	
	if(e.isDisplayed() && e.isEnabled()) {
		e.click();
	}
	else {
		System.out.println("the element is either  not enable ");
	}
}

public static void sendPPinCode(WebElement e, String value) {
	if(e.isDisplayed() && e.isEnabled()) {
		e.clear();
		e.sendKeys(value);
	}
	else {
		
		System.out.println("the element is either  not enable ");
	}
}



}

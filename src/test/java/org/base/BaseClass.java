package org.base;

import java.awt.Desktop.Action;
import java.awt.event.ActionEvent;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class BaseClass {

    public static  WebDriver driver;

 
    public static void LaunchBrowser(String browser, String url) {

        if (browser.equalsIgnoreCase("Chrome")) {
            driver = new ChromeDriver();

        } else if (browser.equalsIgnoreCase("Edge")) {
            driver = new EdgeDriver();

        } else {
            System.out.println("Please enter a valid browser");
            return;
        }

        driver.manage().window().maximize();
        driver.manage().deleteAllCookies();
        driver.get(url);
    }
    public void sendValueToTexBox(WebElement e, String value) {
    	if(e.isDisplayed() && e.isEnabled()) {
    		e.clear();
    		e.sendKeys(value);
    	}
    	else {
    		System.out.println("the element is either not enabled  or displayed");
    	}

	}
    
    public void clickOnElement(WebElement e) {
    	if(e.isDisplayed() && e.isEnabled()) {
    	e.click();
    	}
    	else {
    		System.out.println("the element is either not enabled  or displayed");
    	}
	}
    
    public void dragandDropElement(WebElement src, WebElement des) {
    	Actions a = new Actions(driver);
    	a.dragAndDrop(src, des).perform();

	}
    
    
    public void seleckByVisibleText(WebElement e, String visibletext) {

    	Select s = new Select(e);
    	s.selectByContainsVisibleText(visibletext);
	}


    

    

}

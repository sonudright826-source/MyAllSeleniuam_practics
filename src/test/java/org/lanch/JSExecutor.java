package org.lanch;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class JSExecutor {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofMillis(20));
		driver.navigate().to("https://www.amazon.in/?&tag");
		
		WebElement element = driver.findElement(By.xpath("//*[text()='Starting ₹49 | Deals on home essentials']"));
		
		JavascriptExecutor js = (JavascriptExecutor)driver;
		js.executeScript("arguments[0].scrollIntoView(false);", element);
		
		WebDriverWait w = new WebDriverWait(driver, Duration.ofMillis(20));
		w.until(ExpectedConditions.alertIsPresent());
		
	    
		
		
		//*[text()='Starting ₹149 | Headphones']
	}

}

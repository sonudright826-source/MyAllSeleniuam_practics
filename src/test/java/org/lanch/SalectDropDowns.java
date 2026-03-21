package org.lanch;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class SalectDropDowns {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().deleteAllCookies();
		driver.get("https://www.facebook.com/");
		
		WebElement accountclick = driver.findElement(By.xpath("//a[text()='Create new account']"));
		accountclick.click();
		
		WebElement males = driver.findElement(By.xpath("//label[text()='Male']"));
		males.click();
		 WebElement fName = driver.findElement(By.xpath("//input[@name='firstname']"));
		fName.sendKeys("Sonu");
		WebElement lName = driver.findElement(By.xpath("//input[@name='lastname']"));
		lName.sendKeys("Dright");
		WebElement number = driver.findElement(By.xpath("//input[@name='reg_email__']"));
		number.sendKeys("9631585973");
		WebElement password = driver.findElement(By.xpath("//input[@type='password']"));
		password.sendKeys("123456789");
		WebElement buttons = driver.findElement(By.xpath("//button[@id='u_0_n_0C']"));
		buttons.click();
		WebElement monthdd = driver.findElement(By.xpath("//*[@id='month']"));
		Select s = new Select(monthdd);
		List<WebElement> options = s.getOptions();

		for(WebElement o :options) {
			//System.out.println(o.getAttribute("value") + " -----> "+ o.getText());
			//s.selectByIndex(0);
			//.selectByValue("5");
			s.selectByVisibleText("Oct");
			
			
			WebElement daydd = driver.findElement(By.xpath("//*[@id='day']"));
			Select s1 = new Select(daydd);
			List<WebElement> options2 = s1.getOptions();
			for(WebElement o1 : options2 ) {
				//System.out.println(o1.getAttribute("value") + "-------> " + o1.getText());
				//s1.selectByIndex(21);
			//	s1.deselectByValue("22");
				s1.selectByVisibleText("22");
				WebElement yeardd = driver.findElement(By.xpath("//select[@id='year']"));
				Select s2 = new Select(yeardd);
				s2.selectByIndex(27);
				
				
				
				
			}
			
			
			
		}
		
		
	}

}

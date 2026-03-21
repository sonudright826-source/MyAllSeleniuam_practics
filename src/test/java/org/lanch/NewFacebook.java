package org.lanch;

import java.util.List;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class NewFacebook {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/r.php?entry_point=login");
		WebElement element = driver.findElement(By.xpath("//*[text()='Male']"));
		element.click();
		WebElement element2 = driver.findElement(By.xpath("(//*[text()='Sign Up'])[1]"));
		element2.click();
		
		// Select by  months
		
		WebElement monthD = driver.findElement(By.xpath("//*[@id='month']"));
		
		Select s = new Select(monthD);
		List<WebElement> options = s.getOptions();
		for(WebElement o : options) {
//		System.out.println(o.getAttribute("value")+ "------->" + o.getText());
//			
			//s.selectByIndex(4);
			//s.selectByValue("4");
		s.selectByVisibleText("Oct");	
		}
		
		// Select by  days
		
		
		WebElement dayD = driver.findElement(By.xpath("//*[@id='day']"));
		
		Select s1 = new Select(dayD);
		List<WebElement> options1 = s1.getOptions();
		for(WebElement o1 : options1) {
//			System.out.println(o1.getAttribute("value")+ "------->" + o1.getText());
			//s1.selectByIndex(21);
			//s1.selectByValue("22");
			s1.selectByVisibleText("22");
			
			
		}
		
		// Select by  years
		
		
		WebElement yeard = driver.findElement(By.xpath("//*[@id='year']"));
		Select s2 = new Select(yeard);
		List<WebElement> options2 = s2.getOptions();
		for(WebElement o2 : options2 ) {
//			System.out.println(o2.getAttribute("value") + "-------->" + o2.getText());
			s2.selectByIndex(27);
		}
		
		
		
		
		
		
		
	
		
		
		
		
		
		
		
		
		
		
//		WebElement login = driver.findElement(By.xpath("//button[@name='login']"));
//		@Nullable
//		String attribute = login.getAttribute("type");
//		System.out.println(attribute);
		
//		String attribute = login.getAttribute("id");
//		System.out.println(attribute);
		
//		String attribute = login.getAttribute("name");
//		System.out.println(attribute);
//		Dimension size = login.getSize();
//		System.out.println(size.height);
//		System.out.println(size.width);
//		Point location = login.getLocation();
//		System.out.println(location.getX());
//		System.out.println(location.getY());
//		String text = login.getText();
//		System.out.println(text);
//		String tagName = login.getTagName();
//		System.out.println(tagName);
//		
//		String cssValue = login.getCssValue("font-size");
//		System.out.println(cssValue);
//		String cssValue2 = login.getCssValue("color");
//		System.out.println(cssValue2);
//		String cssValue3 = login.getCssValue("font-weight");
//		System.out.println(cssValue3);
//		String cssValue4 = login.getCssValue("font-family");
//		System.out.println(cssValue4);
//		String cssValue5 = login.getCssValue("background");
//		System.out.println(cssValue5);
		
		////  axis method  of  xpath 
	
		//button[@name='login']
		//*[@id='globalContainer']/ancestor::body
		//*[@id='globalContainer']/descendant::h2
		//*[@class='_6lux'])[1]/child::input
		//*[@class='_6lux'])[1]/parent::div
		//*[@name='login_source']/following-sibling::input
		//*[@name='login_source']/preceding-sibling::div
		
	}

}

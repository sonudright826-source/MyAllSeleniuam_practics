package org.lanch;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.Dimension;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebAlimentMethodxPath {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com/");
		driver.manage().window().maximize();
		WebElement login = driver.findElement(By.xpath("//*[@name='login']"));
		@Nullable
		String attribute = login.getAttribute("id");
		System.out.println(attribute);
		Dimension size = login.getSize();
		System.out.println(size.height);
		System.out.println(size.width);
		Point location = login.getLocation();
		System.out.println(location.getX());
		System.out.println(location.getY());
		String text = login.getText();
		System.out.println(text);
		String tagName = login.getTagName();
		System.out.println(tagName);
		//login.submit();
		String cssValue = login.getCssValue("font-size");
		System.out.println(cssValue);
		String cssValue2 = login.getCssValue("color");
		System.out.println(cssValue2);
		String cssValue3 = login.getCssValue("font-weight");
		System.out.println(cssValue3);
		String cssValue4 = login.getCssValue("font-family");
		System.out.println(cssValue4);
		String cssValue5 = login.getCssValue("background");
		System.out.println(cssValue5);
		
		
		
		
		
		
	}

}

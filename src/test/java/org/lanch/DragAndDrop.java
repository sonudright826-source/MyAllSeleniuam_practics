package org.lanch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class DragAndDrop {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/test/drag_drop.html");
		driver.manage().window().maximize();
		
		WebElement src = driver.findElement(By.xpath(" //*[@id='fourth']"));
		WebElement des = driver.findElement(By.xpath(" //*[@id='amt7']"));
		Actions a = new Actions(driver);
		a.dragAndDrop(src, des).perform();
		
		WebElement src1 = driver.findElement(By.xpath("(//*[@style='color:#FFFFFF;'])[4]"));
		WebElement des1 = driver.findElement(By.xpath("//*[@id='amt8']"));
		a.dragAndDrop(src1, des1).perform();
		
		
		
		
//		WebElement src = driver.findElement(By.xpath("//*[@id='fourth']"));
//		WebElement des = driver.findElement(By.xpath("//*[@id='amt7']"));
//		Actions a = new Actions(driver);
//		a.dragAndDrop(src, des).perform();
//		WebElement src1 = driver.findElement(By.xpath("(//*[@style='color:#FFFFFF;'])[5]"));
//		WebElement des1 = driver.findElement(By.xpath("//*[@id=\'bank\']"));
//		a.dragAndDrop(src1, des1).perform();
//		WebElement src2 = driver.findElement(By.xpath("//a[text()=' SALES ']"));
//		WebElement des2 = driver.findElement(By.xpath("//ol[@id='loan']"));
//		a.dragAndDrop(src2, des2).perform();
//		WebElement src3 = driver.findElement(By.xpath("//*[@id='fourth']"));
//		WebElement des3 = driver.findElement(By.xpath("//*[@id='amt8']"));
//		a.dragAndDrop(src3, des3).perform();

	}
	

}

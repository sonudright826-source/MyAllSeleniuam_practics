package org.lanch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class ReletivexPathscalltype {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.get("https://www.amazon.in/?&tag");
		driver.manage().window().maximize();
		WebElement clickButton = driver.findElement(By.xpath("//button[text()='Continue shopping']"));
		clickButton.click();
//		WebElement search = driver.findElement(By.xpath("//input[@placeholder='Search Amazon.in']"));
//		search.sendKeys("Asus laptop ");
//		WebElement yuoclick = driver.findElement(By.xpath("//input[@id='nav-search-submit-button']"));
//		yuoclick.click();
//		WebElement userclick = driver.findElement(By.xpath("//span[@class='hm-icon-label']"));
//		userclick.click();
		
//		WebElement clickPrime = driver.findElement(By.xpath("//span[text()='Prime']"));
//		clickPrime.click();
		
//		WebElement clickFaition = driver.findElement(By.xpath("//a[text()='Fashion']"));
//		clickFaition.click();
//		WebElement clickMobiles = driver.findElement(By.xpath("//a[@class='nav-a']"));
//		clickMobiles.click();
//		WebElement clickText = driver.findElement(By.xpath("//meta[@name='description']"));
//		clickText.click();
//		WebElement clickBestseller = driver.findElement(By.xpath("//a[text()='Bestsellers']"));
//		clickBestseller.click();
//		WebElement maxplayer = driver.findElement(By.xpath("//a[text()='MX Player']"));
//		maxplayer.click();
//		WebElement element = driver.findElement(By.xpath("//a[contains(text(),'MX')]"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[@href='/b/32702023031?node=32702023031&ld=AZINSOANavDesktop_T3&ref_=nav_cs_sell_T3']"));
//		element.click();
//		element.clear();
//		WebElement elements = driver.findElement(By.xpath("//a[@class='nav-a']"));
//		elements.click();
//		WebElement element = driver.findElement(By.xpath("//a[@href='/gp/bestsellers/?ref_=nav_cs_bestsellers']"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[@href='/deals?ref_=nav_cs_gb']"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[@href='/mobile-phones/b/?ie=UTF8&node=1389401031&ref_=nav_cs_mobiles']"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[text()='Mobiles']"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[contains(text(),'Mobiles')]"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[@href='/electronics/b/?ie=UTF8&node=976419031&ref_=nav_cs_electronics']"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[text()= ' Electronics ']"));
//		element.click();
//		WebElement element = driver.findElement(By.xpath("//a[@href='/Books/b/?ie=UTF8&node=976389031&ref_=nav_cs_books']"));
//		element.click();
		WebElement element = driver.findElement(By.xpath("//a[text()='Books']"));
		element.click();
		WebElement elements = driver.findElement(By.xpath("//img[@alt='New arrivals']"));
		elements.click();
		//WebElement element2 = driver.findElement(By.xpath("//input[@type='text']"));
		//WebElement element2 = driver.findElement(By.xpath("//input[@id='twotabsearchtextbox']"));
		//WebElement element2 = driver.findElement(By.xpath("//input[@name='field-keywords']"));
		//WebElement element2 = driver.findElement(By.xpath("//input[@autocomplete='off']"));\
		//WebElement element2 = driver.findElement(By.xpath("//input[@role='searchbox']"));
		WebElement element2 = driver.findElement(By.xpath("//input[@dir='auto']"));
		element2.clear();
		element2.sendKeys("laptop asus");
		WebElement element3 = driver.findElement(By.xpath("//div[@class=\"nav-search-submit nav-sprite\"]"));
		element3.click();
		WebElement element4 = driver.findElement(By.xpath("//button[@id='a-autoid-1-announce']"));
		element4.click();
		WebElement element5 = driver.findElement(By.xpath("//*[@src='https://m.media-amazon.com/images/I/61CVKTNbMQL._AC_UY218_.jpg']"));
		element5.click();
		
		
	}

}

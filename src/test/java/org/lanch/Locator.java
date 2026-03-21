package org.lanch;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator {

	public static void main(String[] args) {
		ChromeDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.facebook.com/");
		//WebElement textbox = driver.findElement(By.id("email"));
		//WebElement textbox = driver.findElement(By.name("email"));
//		WebElement textbox = driver.findElement(By.className("inputtext"));
//		textbox.clear();
//		textbox.sendKeys(" Sonu Dright");
//		WebElement element = driver.findElement(By.id("pass"));
//		element.sendKeys("2345");
//		WebElement element = driver.findElement(By.id("pass"));
//		element.sendKeys("2345000");
		
//	  WebElement element = driver.findElement(By.xpath("//input[@placeholder='Password']"));
//	  element.sendKeys("324564787");
		//WebElement element2 = driver.findElement(By.xpath("//input[@id='email']"));
		//WebElement element2 = driver.findElement(By.xpath("//input[@name='email']"));
		//WebElement element2 = driver.findElement(By.xpath("//input[@autofocus=\"1\"]"));
		WebElement element2 = driver.findElement(By.xpath("//input[@autocomplete='username webauthn']"));
		element2.sendKeys("Sonu Dright");
		//WebElement element = driver.findElement(By.xpath("//input[@id='pass']"));
		//WebElement element = driver.findElement(By.xpath("//input[@type='password']"));
		WebElement element = driver.findElement(By.xpath("//input[@placeholder='Password']"));
		element.sendKeys("11234");
		
//		WebElement element3 = driver.findElement(By.xpath("//button[@value='1']"));
//		WebElement element3 = driver.findElement(By.xpath("//button[@name='login']"));

		//WebElement element3 = driver.findElement(By.xpath("//button[text()='Log in']"));

		//WebElement element3 = driver.findElement(By.xpath("//button[contains(text(),'Log')]"));
		//WebElement element3 = driver.findElement(By.xpath("//button[@type='submit']"));
//		WebElement element3 = driver.findElement(By.xpath("//button[@id='u_0_5_t0']"));
//		WebElement element3 = driver.findElement(By.xpath("//a[text()='Forgotten password?']"));
//		WebElement element3 = driver.findElement(By.xpath("//a[contains(text(),'Forgotten ')]"));
//		WebElement element3 = driver.findElement(By.xpath("//a[@href='/r.php?entry_point=login']"));
//		WebElement element3 = driver.findElement(By.xpath("//a[text()='Create new account']"));
		WebElement element3 = driver.findElement(By.xpath("//a[contains(text(),'Create')]"));

		element3.click();
//		System.out.println("is Displed "+ textbox.isDisplayed());
//		System.out.println("is Enabled "+ textbox.isEnabled());
//		System.out.println("is selected "+ textbox.isSelected());
		
		
//		WebElement element = driver.findElement(By.linkText("Forgotten password?"));
//		 element.click();
//		WebElement element1 = driver.findElement(By.partialLinkText("Forgotten"));
//        element1.click();
        
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
//		WebElement userTextbox = driver.findElement(By.id("email"));
//		userTextbox.sendKeys("sonudright@gmail.com");
		
//		WebElement nameEmail = driver.findElement(By.name("email"));
//		nameEmail.sendKeys("sonukumar@gmail.com");
//		WebElement idPass = driver.findElement(By.id("pass"));
//		idPass.sendKeys("abhi@gmail.com");
//		WebElement namePass = driver.findElement(By.name("pass"));
//		namePass.sendKeys("amit@gmail.com");
//		WebElement classText = driver.findElement(By.className("inputtext"));
//		classText.sendKeys("santosh");

//		WebElement linkText = driver.findElement(By.linkText("Forgotten password?"));
//		linkText.click();
		
//		System.out.println("is display "+classText.isDisplayed() );
//		System.out.println("is Anabled " +classText.isEnabled());
//		System.out.println("is clickebled " +classText.isSelected());
		
//		WebElement partialText = driver.findElement(By.partialLinkText("Forgotten"));
//		partialText.click();
//		WebElement searchEmail = driver.findElement(By.xpath(" //input[@placeholder='Email address or mobile number']"));
//		searchEmail.sendKeys("sonudright@gmail.com");
//		WebElement clickSearch = driver.findElement(By.xpath("//button[text()='Search']"));
//		clickSearch.click();
//		WebElement textEmail = driver.findElement(By.xpath("(//input)[1]"));
//		textEmail.sendKeys("sonudright@gmail.com");
//		WebElement usertext = driver.findElement(By.xpath("//input[@autofocus='1']"));
//		usertext.sendKeys("sonudright@gmail.com");
//		WebElement clickText = driver.findElement(By.xpath("//button[text()='Search']"));
//		clickText.click();
		
		
		
		
		
		
		
		
	}

}

package org.pages;

import org.base.BaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class LoginWithoutPageFactory  extends BaseClass{


	
	
		
		WebElement username;
		WebElement password;
		WebElement login;
		
		
		public WebElement getUsername() {
			return driver.findElement(By.id("email"));
		}
		public WebElement getPassword() {
			return driver.findElement(By.id("pass"));
		}
		public WebElement getLogin() {
			return driver.findElement(By.name("login"));
		}
		
		public void fillUserName() {
  sendValueToTexBox(getUsername(), "Sonu Dright");
		}
		
		public void fillPassWord() {
			sendValueToTexBox(getPassword(), "123234455");

		}
		
public void clickLogin() {
	clickOnElement(getLogin());

}

public void logiWithCredential(String username, String pass) {

	  sendValueToTexBox(getUsername(), username);
		sendValueToTexBox(getPassword(),pass);
		clickOnElement(getLogin());

}
	

}

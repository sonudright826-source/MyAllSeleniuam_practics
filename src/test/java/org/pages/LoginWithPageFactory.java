package org.pages;

import org.base.BaseClass;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.FindBys;
import org.openqa.selenium.support.PageFactory;

public class LoginWithPageFactory extends BaseClass {

	
	public LoginWithPageFactory() {
		PageFactory.initElements(driver, this );
	}
	
	
	@FindBy(id = "email")
	WebElement username;
	@FindBy(id = "pass")
	WebElement password;
	@FindBy(name = "login")
	WebElement login;
	
	public void fillUserName() {
sendValueToTexBox(username, "Sonu Dright");
	}
	
	public void fillPassWord() {
		sendValueToTexBox(password, "123234455");

	}
	
public void clickLogin() {
clickOnElement(login);


}

public void logiWithCredential(String user, String pass) {

  sendValueToTexBox(username, user);
	sendValueToTexBox(password,pass);
	clickOnElement(login);

}

}

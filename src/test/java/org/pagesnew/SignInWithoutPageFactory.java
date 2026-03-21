package org.pagesnew;

import org.newbase.NewBaseClass;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;

public class SignInWithoutPageFactory  extends NewBaseClass{

	WebElement clickshopingbutton;
	WebElement clicklocationbutton;
	WebElement getlocationtext;
	WebElement getdeliverylocation;
	WebElement clicksigninbutton;
	WebElement getpincode;
	WebElement pincode;
	WebElement clickapply;
	
	
	
	public WebElement getClickcontinewshopingbutton() {
		return driver.findElement(By.id("//*[text()='Continue shopping']"));
	}
	public WebElement getClicklocationbutton() {
		return driver.findElement(By.xpath("//*[@id='glow-ingress-block']"));
	}
	public WebElement getGetlocationtext() {
		
		return driver.findElement(By.xpath("//*[@id='a-popover-header-1']"));
	}
	
	public WebElement getGetdeliverylocation() {
		
		return driver.findElement(By.xpath("(//*[contains(text(),'delivery ')])[1]"));
	}
	public WebElement getClicksigninbutton() {
		return driver.findElement(By.xpath("//*[contains(text(),'addresses')]"));
	}
	public WebElement getGetpincode() {
		return driver.findElement(By.xpath("//*[text()='or enter an Indian pincode']"));
	}
	public WebElement getPincode() {
		return driver.findElement(By.xpath("//*[@id='GLUXZipUpdateInput']"));
	}
	public WebElement getClickapply() {
		return driver.findElement(By.xpath("//*[@id='GLUXZipUpdate']"));
	}
	
	
	public void clickShopingButton() {
clickOnButton(getClickcontinewshopingbutton());
	}
	
	public void clickLocationButton() {
  clickOnButton(getClicklocationbutton());	
  
	}
	
	
	
	public String getLocationText() {
    return  getValueToText(getGetlocationtext());
    
    
	}
	 
	public String deveryLocation() {
   return getValueToText(getGetdeliverylocation());
	}
	
	public void signInButton() {
clickOnButton(getClicksigninbutton());
	}
	
	public void indiaPinCode() {
		clickOnButton(getGetpincode());
		System.out.println(getGetpincode());
	}
	
	public void fillTextPinCode() {
   sendPPinCode(getPincode(), "841215");
	}
	
	public void clickAplyButton() {
clickOnButton(getClickapply());
	}
	
	
	public void signWithoutPageCredential(String pincode) {
//		clickShopingButton();
		clickOnButton(getClicklocationbutton());
	 getValueToText(getGetlocationtext());
//		 getValueToText(getGetdeliverylocation());
//		 clickOnButton(getClicksigninbutton());
//			clickOnButton(getGetpincode());
//			   sendPPinCode(getPincode(), "841215");
//			   clickOnButton(getClickapply());


	}
	
	 
	
	
	
	
  
	

}

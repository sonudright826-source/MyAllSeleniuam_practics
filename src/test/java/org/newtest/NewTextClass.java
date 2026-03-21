package org.newtest;

import org.lanch.LanchBrowerser;
import org.lanch.LanchBrowser;
import org.newbase.NewBaseClass;
import org.pagesnew.SignInWithoutPageFactory;

public class NewTextClass extends NewBaseClass{ 
	
	
	public static void main(String[] args) throws InterruptedException {
		LanchBrowser("Chrome", "https://www.amazon.in");
		Thread.sleep(5000);
		
		SignInWithoutPageFactory s = new SignInWithoutPageFactory();
		s.signWithoutPageCredential("841215");
	System.out.println(s.getLocationText());	
	//System.out.println(s.deveryLocation());
	
		s.getClickcontinewshopingbutton();
		s.getClicklocationbutton();
		
		s.getGetlocationtext();

		//s.deveryLocation();
		s.getClicksigninbutton();
		s.indiaPinCode();
		s.getPincode();
		s.getClickapply(); 
		
		
		
	

	 }

}

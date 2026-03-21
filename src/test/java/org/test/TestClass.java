package org.test;

import org.base.BaseClass;
import org.lanch.LanchBrowerser;
import org.pages.LoginWithPageFactory;
import org.pages.LoginWithoutPageFactory;

public class TestClass extends BaseClass {

	public static void main(String[] args) {
	
		LaunchBrowser("Chrome", "https://www.facebook.com/");
		
		
		LoginWithPageFactory l= new LoginWithPageFactory();
		l.logiWithCredential("Sonu Singh", "099988");
//		LoginWithoutPageFactory l = new LoginWithoutPageFactory();
//		l.logiWithCredential("Sonu", "87980");
	}



	

}

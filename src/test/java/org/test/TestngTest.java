package org.test;

import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Listeners;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestngTest {

	
//	@Test
//public void test1() {
//System.out.println("TestNG 1");
//}
//	@Test(description = "This is Description")
//public void test2() {
//System.out.println("TestNG 2");
//}
//	@Test
//public void test3() {
//System.out.println("TestNG 3");
//}
//	
//	@BeforeSuite
//	public void m1() {
//		System.out.println("@BeforeSuite");
//	
//	}
//	
//	@AfterSuite
//	public void m2() {
//		System.out.println("@AfterSuite");
//
//	}
//	
//	@BeforeTest
//	public void m3() {
//System.out.println("@BeforeTest");
//	}
//	
//	@AfterTest
//	public void m4() {
//		System.out.println("@AfterTest");
//
//	}
//	
//	@BeforeClass
//	public void m5() {
//		System.out.println("@BeforeClass");
//
//	}
//	
//	@AfterClass
//	public void m6() {
//		System.out.println("@AfterClass");
//
//	}
//	
//	@BeforeMethod
//	public void m7() {
//		System.out.println("@BeforeMethod");
//
//	}
//	
//	@AfterMethod
//	public void m8() {
//		System.out.println("@AfterMethod");
//
//	}
	
	////////////////////////////////
	
//	
//	@Test  
//	public void WebStudentLogin()  
//	{
//		Assert.assertTrue(false);
//	System.out.println("Student login through web");  
//	}  
//	@Test  
//	public void MobileStudentLogin()  
//	{  
//	System.out.println("Student login through mobile");  
//	}  
//	@Test(dependsOnMethods= {"WebStudentLogin"})  
//	public void APIStudentLogin()  
//	{  
//	System.out.println("Student login through API");  
//	}  
	
	////////////////////////////////////////
	
//	 @Test(dependsOnMethods= {"testcase3","testcase2"})  
//	 public void testcase1()  
//	 {  
//	     System.out.println("This is test case1");  
//	 }  
//	 @Test  
//	 public void testcase2()  
//	 {  
//	     System.out.println("This is test case2");  
//	 }  
//	 @Test  
//	 public void testcase3()  
//	 {  
//		 Assert.assertTrue(false);
//	     System.out.println("This is test case3");  
//	 }  
	
	///////////////////////////////////////////
	
//	@Test(timeOut=200)  
//	public void testcase1() throws InterruptedException  
//	{  
//	Thread.sleep(100);  
//	System.out.println("This is testcase1");  
//	}  
//	@Test  (invocationCount = 4)  
//	public void testcaes2()  
//	{  
//	System.out.println("This is testcase2");  
//	    }  
//	@Test  
//	public void testcase3()  
//	{  
//	System.out.println("This is testcase3");  
//	}  
	
	//////////////////////////////////////////////
	
	
//	@Test  
//	@Parameters({"a","b"})  
//	public void add(int c, int d)  
//	{  
//	int sum=c+d;  
//	System.out.println("Sum of two numbers : "+sum);  
//	}  

	
	
	//////////////////////   Data provider //////
	
	
	  @DataProvider(name = "loginData")
	    public Object[][] getLoginData() {

	        return new Object[][] {
	            {"testuser1@gmail.com", "password123"},
	            {"testuser2@gmail.com", "password456"},
	            {"admin@gmail.com", "admin123"}
	        };
	    }
	  
	  @Test(dataProvider =   "loginData", enabled = false)
	  public void loginTest(String user, String pass) {
		  
		  System.out.println(user+"------->" +pass);

	}
	  
	  @Test(retryAnalyzer = RetryAnalyzer.class)
	
	  public void m1() {
		  Assert.assertTrue(false);

	}


}

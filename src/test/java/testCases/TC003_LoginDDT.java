package testCases;


import org.testng.Assert;
import org.testng.annotations.Test;

import pageObject.HomePage;
import pageObject.LoginPage;
import pageObject.Myaccount;
import testBase.BaseClass;
import utilities.DataProviders;

public class TC003_LoginDDT extends BaseClass {
	
	@Test(dataProvider="LoginData" ,dataProviderClass=DataProviders.class, groups="Dataproviders")
	
	public void verify_loginDDT(String email, String pwd, String exp) {
		
		HomePage hp=new HomePage(driver);
		hp.clickmyaccount();
		logger.info("clicked on myaccount link on the home page..");
		hp.clickLogin(); //Login link under MyAccount
		logger.info("clicked on login link under myaccount..");
		
		//Login page
		LoginPage lp=new LoginPage(driver);
		
		lp.setEmail(email);
		lp.setPassword(pwd);
		lp.clickLogin(); //Login button
	
		
		//My Account Page
		Myaccount macc=new Myaccount(driver);
				
		boolean targetPage=macc.isMyAccountPageExists();
		
		
		if(exp.equalsIgnoreCase("Valid")) {
			
			if(targetPage==true) {
				
				macc.clickLogout();
				
				Assert.assertTrue(true);
				
				
			}
			
			else {
				
				Assert.assertTrue(false);
			}
		}
		
		if(exp.equalsIgnoreCase("Invalid")) {
			
			if(targetPage==true) {
				
				macc.clickLogout();
				
				Assert.assertTrue(false);
			}
			
			else {
				
				Assert.assertTrue(true);
			}
			
			
			
		}
	}
	
	

}

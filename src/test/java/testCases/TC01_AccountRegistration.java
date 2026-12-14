package testCases;

import static org.testng.Assert.assertTrue;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

import pageObject.AccountRegistration;
import pageObject.HomePage;
import testBase.BaseClass;

public class TC01_AccountRegistration extends BaseClass {
	
	
	//Make all methods public here so we can access accross the project
	
	
	
	
	@Test(groups= {"Regression","Master"})
	
	public void account_registration() {
		
		//first need to implement Homepage object class methods so creating object for that
		
		logger.info("Test case execution started.................");
		
		try {
		
		HomePage hp = new HomePage(driver);
		
		hp.clickmyaccount();
		
		logger.info("clicked on  my accountlink");
		hp.clickregister();
		logger.info("clicked on  my registerlink");
		
		
		//next create object for Account registration object class
		
		AccountRegistration ar = new AccountRegistration(driver);
		
		logger.info("started giving inputs to the fields");
		 
		ar.setFirstName(randomstring());
		ar.setLastName(randomstring());
		ar.setEmail(randomstring() + "@gmail.com");
		ar.setTelephone(randomnumber());
		
		//we cannot direclty pass method to password bcz both set and confirm pwd should be the same first we will create variable then we will pass the varaible
		String Password= AlphaNumeric();
		ar.setPassword(Password);
		ar.setConfirmPassword(Password);
		ar.setPrivacyPolicy();
		ar.clickContinue();
		String msg =ar.getConfirmationMsg();
		
		if
		(msg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else {
			

			logger.error("got the error");
			logger.debug("debug logssss");
			
			Assert.fail();
		}
			
			
		}
		
		catch(Exception e) {
			
			
			Assert.fail();
			
		}
	
		logger.info("testcase complted.............................");

		
	}
	
	
	

}

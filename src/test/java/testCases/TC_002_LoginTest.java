package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.Baseclass;

public class TC_002_LoginTest extends Baseclass{
	
	@Test(groups= {"Regression","Master"})
	public void verifyLogin()
	{
		logger.info("****Login Test starts*****");
		HomePage hp=new HomePage(driver);
		hp.clickMyAccount();
		hp.clickLogin();
		
		logger.info("clicked login...");
		LoginPage lp=new LoginPage(driver);
		lp.email(p.getProperty("email"));
		logger.info("clicked email...");
		lp.password(p.getProperty("password"));
		logger.info("clicked password...");
		lp.clickLogin();
		logger.info("clicked login button...");
		
		MyAccountPage map=new MyAccountPage(driver);
		boolean targetpage=map.IsMyAccount();
		
		Assert.assertTrue(targetpage);
		
		
		
		
		logger.info("***Login Test Finished*****");
		
		
	}
	 

	
	
	
	
	

}

package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.HomePage;
import pageObjects.LoginPage;
import pageObjects.MyAccountPage;
import testBase.Baseclass;
import utilities.DataProviders;

public class TC_003_LoginDDT extends Baseclass {
	
	
@Test(dataProvider="loginData",dataProviderClass=DataProviders.class)	
public void	Verify_Login_DDT(String email,String pwd,String exp)
	{
	try
	{
		
	logger.info("****DDT test Starts*****");
	HomePage hp=new HomePage(driver);
	hp.clickMyAccount();
	hp.clickLogin();
	logger.info("clicked login...");
	LoginPage lp=new LoginPage(driver);
	lp.email(email);
	logger.info("clicked email...");
	lp.password(pwd);
	logger.info("clicked password...");
	lp.clickLogin();
	logger.info("clicked login button...");
	
	MyAccountPage map=new MyAccountPage(driver);
	boolean targetpage=map.IsMyAccount();
	if(exp.equalsIgnoreCase("valid"))
	{
		
	
	if(targetpage==true)
	{
		map.clickLogout();
		Assert.assertTrue(true);
	}
	else
	{
		Assert.assertTrue(false);
	}
	}
	if(exp.equalsIgnoreCase("invalid"))
	{
	if(targetpage==true)
	{
		map.clickLogout();
		Assert.assertTrue(false);
	}
	else
	{
	
		Assert.assertTrue(true);
	}
	
	}
	}
	catch(Exception e)
	{
		Assert.fail();
	}
	
	logger.info("***Finished DDT test*****");
	}
}

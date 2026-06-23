package testCases;

import org.testng.Assert;
import org.testng.annotations.Test;

import pageObjects.AccountRegistrationPage;
import pageObjects.HomePage;
import testBase.Baseclass;

public class TC_001_Registration_Page extends Baseclass{
	
	@Test(groups= {"Sanity","Master"})
	public void AccountRegistration()
	{
		logger.info("******Test is Start*******");
		HomePage hp=new HomePage(driver);
		try
		{
		hp.clickMyAccount();
		
		logger.info("My Account is Clicked....");
		hp.lnkMyRegister();
		
		logger.info("Register link clicked....");
		
		AccountRegistrationPage reg=new AccountRegistrationPage(driver);
		
		logger.info("Customer detail is provided....");
		reg.setfirstname(randomeStrings());
		reg.setlastname(randomeStrings());
		reg.setemail(randomeStrings()+"@Gmail.com");
		reg.telephone(randomeNumbers());
		String passcode=reg.setpassword(randomAlphaNumeric());
		
		reg.confmpassword(passcode);
		reg.tickbox();
		reg.submt();
		
		logger.info("Validating is started...");
		String finalmsg=reg.getcfmsg();
		if(finalmsg.equals("Your Account Has Been Created!"))
		{
			Assert.assertTrue(true);
		}
		else
		{
			logger.error("****Test is failed.....");
			logger.debug("Debug logs...");
			Assert.assertTrue(false);
		}
		//Assert.assertEquals(finalmsg, "Your Account Has Been Created!");
		
	
		}	
	
	catch(Exception e)
	{
		
		Assert.fail();
	}
		logger.info("***Test is Finished....");
		
}	
}		
	
	
	



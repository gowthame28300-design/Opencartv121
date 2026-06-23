package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class AccountRegistrationPage extends BasePage{
	
	public AccountRegistrationPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(id="input-firstname")
	WebElement fstname;
	
	@FindBy(id="input-lastname")
	WebElement lstname;
	
	@FindBy(id="input-email")
	WebElement eml;
	
	@FindBy(id="input-telephone")
	WebElement tlphone;
	
	@FindBy(id="input-password")
	WebElement pwd;
	
	@FindBy(id="input-confirm")
	WebElement cfmpwd;
	
	@FindBy(xpath="//input[@name='agree']")
	WebElement tickbx;
	
	@FindBy(xpath="//input[@type='submit']")
	WebElement submit;
	
	@FindBy(xpath="//h1[text()='Your Account Has Been Created!']")
	WebElement confirmmsg;
	
	
	public void setfirstname(String fname)
	{
		fstname.sendKeys(fname);
	}
	
	public void setlastname(String lname)
	{
		lstname.sendKeys(lname);
	}
	
	public void setemail(String email)
	{
		eml.sendKeys(email);
	}
	public void telephone(String num)
	{
		tlphone.sendKeys(num);
		
	}
	public String setpassword(String passwd)
	{
		pwd.sendKeys(passwd);
		return passwd;
	}
	
	public void confmpassword(String passwd)
	{
		cfmpwd.sendKeys(passwd);
	}
	
	public void tickbox()
	{
		tickbx.click();
	}
	
	public void submt()
	{
		submit.click();
	}
	
	public String getcfmsg()
	{
		try {
			
		
		return (confirmmsg.getText());
	}
	
	catch(Exception e)
	{
		return(e.getMessage());
	}
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

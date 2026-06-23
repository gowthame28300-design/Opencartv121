package pageObjects;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class LoginPage extends BasePage {
	
	public LoginPage(WebDriver driver)
	{
		super(driver);
	}
	
	@FindBy(id="input-email")
	WebElement lnkemail;
	
	@FindBy(id="input-password")
	WebElement lnkpassword;
	
	@FindBy(xpath="//input[@value='Login']")
	WebElement sumbit;
	
	public void email(String email)
	{
		lnkemail.sendKeys(email);
	}
	
	public void password(String passwd)
	{
		lnkpassword.sendKeys(passwd);
	}
	
	public void clickLogin()
	{
		sumbit.click();;
	}
	
	
	
	

}

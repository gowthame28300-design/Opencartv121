package testBase;

import java.io.FileReader;
import java.io.File;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import java.time.Duration;
import java.util.Properties;
import org.apache.commons.io.FileUtils;

import org.apache.commons.lang3.RandomStringUtils;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Optional;
import org.testng.annotations.Parameters;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Baseclass {
	

	public static WebDriver driver;
	public Logger logger;
	public Properties p;
	
	@SuppressWarnings("deprecation")
	
	@BeforeClass(groups={"Sanity","Regression","Master"})
	@Parameters({"os","browser"})
	public void setup(
	        @Optional("windows") String os,
	        @Optional("chrome") String br) throws IOException
	{
		
		FileReader file=new FileReader(".//src//test//resources//config.properties");
		p=new Properties();
		p.load(file);
		 logger=LogManager.getLogger(this.getClass());
		 
		 if(p.getProperty("execution_env").equalsIgnoreCase("remote"))
		 {
			 DesiredCapabilities capabilities=new DesiredCapabilities();
			 
			 if(os.equalsIgnoreCase("windows"))
			 {
				 capabilities.setPlatform(Platform.WIN11);
				 
			}
			 else if(os.equalsIgnoreCase("Mac"))
			 {
				 capabilities.setPlatform(Platform.MAC);
			 }
			 else if(os.equalsIgnoreCase("linux"))
			 {
				 capabilities.setPlatform(Platform.LINUX);
			 }
			 else
			 {
				 System.out.println("No matching os");
				 return;
			 }
			 
			 switch(br.toLowerCase())
			 {
			 case "chrome": capabilities.setBrowserName("chrome");break;
			 case "edge":capabilities.setBrowserName("MicrosoftEdge");break;
			 case "linux":capabilities.setBrowserName("linux");break;
			 case "others":System.out.println("No matching browsers");return;
			 
			 
			 }
			 
			 driver=new RemoteWebDriver(new URL("http://10.86.150.67:4444/wd/hub"),capabilities);
			 
			 
			}
		 
		 
		 if(p.getProperty("execution_env").equalsIgnoreCase("local"))
		 {
			 
				switch(br.toLowerCase())
				{
				case "chrome":driver=new ChromeDriver();break;
				case "edge" : driver=new EdgeDriver();break;
				case "firefox": driver=new FirefoxDriver();break;
				default:System.out.println("no matching browsers...");return;
				}
				
				 
		 }
		 
		 
		 
		
		
		
		driver.get(p.getProperty("appurl"));
		driver.manage().deleteAllCookies();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().window().maximize();
	}
	@AfterClass(groups= {"Sanity","Regression","Master"})
	
	public void teardown()
	{
		
		driver.quit();
	}
	
	@SuppressWarnings("deprecation")
	public  String randomeStrings()
	{
		
		String randomWords=RandomStringUtils.randomAlphabetic(5);
		return randomWords;
	}
	
	@SuppressWarnings("deprecation")
	public String randomeNumbers()
	{
		String randomNumbers=RandomStringUtils.randomNumeric(10);
		return randomNumbers;
	}
	
	@SuppressWarnings("deprecation")
	public String randomAlphaNumeric()
	{
		String randomWords=RandomStringUtils.randomAlphabetic(3);
		String randomNumbers=RandomStringUtils.randomNumeric(3);
		return (randomWords+"@"+randomNumbers);
	}
	
	public String captureScreen(String tname) throws IOException {

	    String timeStamp =
	            new SimpleDateFormat("yyyyMMddhhmmss")
	            .format(new Date());

	    TakesScreenshot takesScreenshot =
	            (TakesScreenshot) driver;

	    File sourceFile =
	            takesScreenshot.getScreenshotAs(OutputType.FILE);

	    String targetFilePath =
	            System.getProperty("user.dir")
	            + "\\screenshots\\"
	            + tname + "_" + timeStamp + ".png";

	    File targetFile = new File(targetFilePath);

	    FileUtils.copyFile(sourceFile, targetFile);

	    return targetFilePath;
	}
	
	

}

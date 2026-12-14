package testBase;

import java.io.File;
import java.io.FileReader;
import java.io.IOException;
import java.net.URL;
import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Date;
import java.util.Properties;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.Platform;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

public class BaseClass {
	
  public Logger logger;
	
	public static WebDriver driver;
	public Properties p;

	
	@AfterClass(groups= {"Sanity", "Regression", "Master"})
	public void tearDown() {
		
		driver.quit();
		
		
		
	}
	
@BeforeClass(groups= {"Sanity", "Regression", "Master"})
@Parameters({"os","browser"})
	
	public void setup(String os ,String br) throws IOException {
	
	logger=LogManager.getLogger(this.getClass());
	
	FileReader file = new FileReader("./src//test//resources//config.properties");
	p= new Properties();
	p.load(file);
	
	//taking env from properties file and comparing,, next taking html parameter and os and browser
	
	if(p.getProperty("execution_env").equalsIgnoreCase("remote")) {
		
		DesiredCapabilities cap = new DesiredCapabilities();
		
		if(os.equalsIgnoreCase("windows")) {
			
			cap.setPlatform(Platform.WIN11);
			
			
		}
		
		else if (os.equalsIgnoreCase("Linux")) {
			
			cap.setPlatform(Platform.LINUX);
		}
		
		else {
			
			System.out.println("No matches operatin system found");
			return;
		}
		
		//next setting up the browser and parameter we have to take from the XML only
		
		switch(br.toLowerCase())
		
		{
		
		case "chrome" : cap.setBrowserName("chrome");break;
		case "edge" : cap.setBrowserName("MicrosoftEdge");break;
		default: System.out.println("invalid browser");return;
		}
	
		
		
		 driver = new RemoteWebDriver(new URL(" http://192.168.1.44:4444") ,cap);
			
		
		//we have intialize driver for remote machine earlier we used local machine
		
		
		}
	
	// if it is local we are using existing code only
	if(p.getProperty("execution_env").equalsIgnoreCase("local")){
		
		

		switch(br.toLowerCase()) {
		case "chrome" : driver = new ChromeDriver();break;
		case "edge" : driver= new EdgeDriver();break;
		case "firefox" : driver = new FirefoxDriver();break;
		default: {
			  System.out.println("invalid browser");return;
			  
			  
			 
		}
		
		}
		
		
		
		
		
	}
		
		
		
		
		
		driver.get(p.getProperty("URL"));
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.manage().deleteAllCookies();
		driver.manage().window().maximize();
		
		
		
	}

	


//first time it worked but when we run the second time it is throwing error as email already there,, so we need to pass email id dynamiclly for that we have java class and methods

public String randomstring() {
	
	
String RandomString=	RandomStringUtils.randomAlphabetic(5);

return RandomString;

//now we can pass this method instead of email id ,, it will everytime generate random values
}

//randomstring we can pass to fname and lname as well

//same way we can pass random alphabets..  phone number and password aswell.

//phone number

public String randomnumber() {
	
String RandomNumber=	RandomStringUtils.randomNumeric(10);

return RandomNumber;
	
}

public String AlphaNumeric() {
	
	//alphanumeric is comibation of number and string
	
	//as we have already written we can use here
	
	String RandomNumber=	RandomStringUtils.randomNumeric(5);
	String RandomString=	RandomStringUtils.randomAlphabetic(5);
	
	return(RandomNumber+"@"+RandomString);
	
}

//in this methods some are reusable for other testcases as well.,, those reuse methods we will separte in other Base class

//here setup and tear down and All RandomStringUtils methods are reusable


public String captureScreen(String tname) throws IOException {

	String timeStamp = new SimpleDateFormat("yyyyMMddhhmmss").format(new Date());
			
	TakesScreenshot takesScreenshot = (TakesScreenshot) driver;
	File sourceFile = takesScreenshot.getScreenshotAs(OutputType.FILE);
	
	String targetFilePath=System.getProperty("user.dir")+"\\screenshots\\" + tname + "_" + timeStamp + ".png";
	File targetFile=new File(targetFilePath);
	
	sourceFile.renameTo(targetFile);
		
	return targetFilePath;

}




}

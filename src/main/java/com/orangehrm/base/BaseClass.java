package com.orangehrm.base;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.utility.ExtentManager;
import com.orangehrm.utility.LoggerManager;

public class BaseClass {
	protected static Properties prop;
	private static ThreadLocal<WebDriver> driver = new ThreadLocal<>();
	private static ThreadLocal<ActionDriver> actiondriver = new ThreadLocal<>();
	public static final Logger logger=LoggerManager.getlogger(BaseClass.class);

	@BeforeSuite
	public void loadconfig() throws IOException {
		// below line will create an empty container where it will store data in the
		// form of key value
		prop = new Properties();
		FileInputStream fis = new FileInputStream("src/main/resources/config.properties");
		// loading the file in prop
		prop.load(fis);
		logger.info("properties file loaded");
		//ExtentManager.getReporter();
	}

	@BeforeMethod
	public synchronized void setup() throws IOException {

		launchbrowser();
		configurebrowser();
			logger.info("Webdriver initialized and browser maximized");
			logger.trace("This is a trace message");
			logger.error("This is a error message");
			logger.debug("This is a debug message");
			logger.fatal("This is a fatal message");
			logger.warn("This is a warn message");
		
		/*if(actiondriver==null) {
			actiondriver=new ActionDriver(driver);
		}*/
		actiondriver.set(new ActionDriver(getDriver()));
		logger.info("Action dirver initialized for Thread: "+ Thread.currentThread().getId());
		

	}

	public synchronized void launchbrowser() {
		String browser = prop.getProperty("browser");
		if (browser.equals("chrome")) {

			// WebDriverManager.chromedriver().setup();
			driver.set(new ChromeDriver());
			logger.info("chrome instance is created");
			ExtentManager.registerDriver(getDriver());
			
		} else if (browser.equals("firefox")) {
			driver.set(new FirefoxDriver());
			logger.info("firefox instance is created");
			ExtentManager.registerDriver(getDriver());
		} else {
			throw new IllegalArgumentException();
		}

	}

	public synchronized void configurebrowser() {
		getDriver().manage().window().maximize();
		int waitime = Integer.parseInt(prop.getProperty("implicitwait"));
		getDriver().manage().timeouts().implicitlyWait(Duration.ofSeconds(waitime));
		getDriver().get(prop.getProperty("url"));
	}

	public static Properties getprop() {
		return prop;
		
	}
	@AfterMethod
	public synchronized void browserquit() {
		if(getDriver()!=null) {
			try {
				getDriver().quit();
				driver.remove();
			}
			catch(Exception e) {
				logger.error("unable to quit the driver:" +e.getMessage());
			}
		}
		
		actiondriver.remove();
	//	ExtentManager.endTest();
		
		

	}

	public void staticwait(int seconds) {
		//Thread.sleep will wait for seocnds where as nano peak will wait for nanoseconds
		LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
		
	}
	public void setDriver(ThreadLocal<WebDriver> driver) {
		this.driver=driver;
	}
	
	public static WebDriver getDriver()  {
		
		if(driver.get()==null) {
			System.out.println("driver is not initialized");
			throw new IllegalStateException("Webdriver is not initialized");
		}
		return driver.get();
		
	}
	

public static ActionDriver getactionDriver()  {
	
	if(actiondriver.get()==null) {
		System.out.println("actiondriver is not initialized");
		throw new IllegalStateException("actiondriver is not initialized");
	}
	return actiondriver.get();
	
}
}



package com.orangehrm.actiondriver;

import java.time.Duration;
import java.util.Properties;

import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utility.ExtentManager;
import com.orangehrm.utility.LoggerManager;

public class ActionDriver {
	private WebDriver driver;
	private WebDriverWait wait;
	public static final Logger logger = LoggerManager.getlogger(ActionDriver.class);

	public ActionDriver(WebDriver driver) {
		this.driver = driver;
		int time = Integer.parseInt(BaseClass.getprop().getProperty("explicitwait"));
		wait = new WebDriverWait(driver, Duration.ofSeconds(time));
		logger.info("Webdriver instace is created in action class");
	}

	public void click(By by) {
		String getelementdescription=getElementDescription(by);
		
		try {
			applyBorder(by,"green");
			waitforelementtobeclickable(by);
			// getelementdescription=getElementDescription(by);
			driver.findElement(by).click();
			ExtentManager.logStep("clicked an element "+ getelementdescription);
			logger.info("element clicked is " +getelementdescription);
		} catch (Exception e) {
			applyBorder(by,"red");
			ExtentManager.logFailure(BaseClass.getDriver(), "unable to click",getelementdescription+"unable to click");
			logger.error("unable to click:" + e.getMessage());
		}
	}

	public void enterText(By by, String text) {
		try {
			waitforelementtobeVisible(by);
			applyBorder(by,"green");
			WebElement ele = driver.findElement(by);
			ele.clear();
			ele.sendKeys(text);
			logger.info("Text eneterd " + text);
		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("unable to enter text:" + e.getMessage());
		}

	}

	public String getText(By by) {
		try {
			waitforelementtobeVisible(by);
			applyBorder(by,"green");
			return driver.findElement(by).getText();
		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("unable to get text:" + e.getMessage());
			return "";
		}

	}

	public boolean comparevalues(By by, String expectedvalue) {
		try {
			waitforelementtobeVisible(by);
			applyBorder(by,"green");
			String actualValue = driver.findElement(by).getText();
			if (actualValue.equals(expectedvalue)) {
				ExtentManager.logStepWithScreenshot(BaseClass.getDriver(),"compare text","Texts are matching "+ actualValue +"equals"+expectedvalue);
				logger.info("Texts are matching:" + actualValue + "equals" + expectedvalue);
				return true;
			} else {
				ExtentManager.logFailure(BaseClass.getDriver(),"compare text","Texts are not matching "+ actualValue +"equals"+expectedvalue);
				logger.error("Texts are not matching:" + actualValue + "not equals to" + expectedvalue);
				return false;
			}
		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("unable to get text:" + e.getMessage());
			return false;
		}

	}

	public boolean isDisplayed(By by) {
		try {
			waitforelementtobeVisible(by);
			applyBorder(by,"green");
			logger.info("element is displayed" +getElementDescription(by));
			return driver.findElement(by).isDisplayed();

		} catch (Exception e) {
			applyBorder(by,"red");
			logger.error("unable to get text:" + e.getMessage());
			return false;
		}

	}
	

	private void waitforelementtobeclickable(By by) {
		try {
			wait.until(ExpectedConditions.elementToBeClickable(by));
			
		} catch (Exception e) {
			logger.error("element is not clickable:" + e.getMessage());

		}
	}

	private void waitforelementtobeVisible(By by) {
		try {
			wait.until(ExpectedConditions.visibilityOfElementLocated(by));
		} catch (Exception e) {
			logger.error("element is not visible:" + e.getMessage());

		}
	}

	// Method to get the description of an element using By locator
	public String getElementDescription(By locator) {
		// Check for null driver or locator to avoid NullPointerException
		if (driver == null) {
			return "Driver is not initialized.";
		}
		if (locator == null) {
			return "Locator is null.";
		}

		try {
			// Find the element using the locator
			WebElement element = driver.findElement(locator);

			// Get element attributes
			String name = element.getDomProperty("name");
			String id = element.getDomProperty("id");
			String text = element.getText();
			String className = element.getDomProperty("class");
			String placeholder = element.getDomProperty("placeholder");

			// Return a description based on available attributes
			if (isNotEmpty(name)) {
				return "Element with name: " + name;
			} else if (isNotEmpty(id)) {
				return "Element with ID: " + id;
			} else if (isNotEmpty(text)) {
				return "Element with text: " + truncate(text, 50);
			} else if (isNotEmpty(className)) {
				return "Element with class: " + className;
			} else if (isNotEmpty(placeholder)) {
				return "Element with placeholder: " + placeholder;
			} else {
				return "Element located using: " + locator.toString();
			}
		} catch (Exception e) {
			// Log exception for debugging
			e.printStackTrace(); // Replace with a logger in a real-world scenario
			return "Unable to describe element due to error: " + e.getMessage();
		}
	}

	// Utility method to check if a string is not null or empty
	private boolean isNotEmpty(String value) {
		return value != null && !value.isEmpty();
	}

	// Utility method to truncate long strings
	private String truncate(String value, int maxLength) {
		if (value == null || value.length() <= maxLength) {
			return value;
		}
		return value.substring(0, maxLength) + "...";
	}

	//Utility Method to Border an element
	public void applyBorder(By by,String color) {
		try {
			//Locate the element
			WebElement element = driver.findElement(by);
			//Apply the border
			String script = "arguments[0].style.border='3px solid "+color+"'";
			JavascriptExecutor js = (JavascriptExecutor) driver;
			js.executeScript(script, element);
			logger.info("Applied the border with color "+color+ " to element: "+getElementDescription(by));
		} catch (Exception e) {
			logger.warn("Failed to apply the border to an element: "+getElementDescription(by),e);
		}
	}
	
	// -----------------------------Java script
	// executor-----------------------------
	// Wait for the page to load
	public void waitForPageLoad(int timeOutInSec) {
		try {
			wait.withTimeout(Duration.ofSeconds(timeOutInSec)).until(WebDriver -> ((JavascriptExecutor) WebDriver)
					.executeScript("return document.readyState").equals("complete"));

		} catch (Exception e) {
			logger.error("Page not loaded" + e.getMessage());
		}
	}

	public void scrollToElement(By by) {
		try {

			JavascriptExecutor js = (JavascriptExecutor) driver;
			WebElement element = driver.findElement(by);
			js.executeScript("arguments[0].scrollIntoView(true);", element);
		} catch (Exception e) {
			logger.error("Unable to locate element:" + e.getMessage());
		}
	}

}

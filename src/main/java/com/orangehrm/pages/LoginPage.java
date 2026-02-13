package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class LoginPage{
	private ActionDriver actiondriver;
	
	private By usernamefield=By.name("username");
	private	By passwordfield=By.name("password");
	private	By submitbutton=By.cssSelector("button[type='submit']");
	private By error = By.xpath("//div[@class='oxd-alert-content oxd-alert-content--error']/p");
	public LoginPage() {
		this.actiondriver=BaseClass.getactionDriver();
		
	}
  
	public void login(String username,String password) {
		actiondriver.enterText(usernamefield, username);
		actiondriver.enterText(passwordfield, password);
		actiondriver.click(submitbutton);
		}
	public boolean iserrormessageDisplayed() {
		return actiondriver.isDisplayed(error);
	}
	public String geterrormeaage() {
		return actiondriver.getText(error);
	}
	public boolean verifyerrormessage(String expectederror) {
		return actiondriver.comparevalues(error, expectederror);
	}
}

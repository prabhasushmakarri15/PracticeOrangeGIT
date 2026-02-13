package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import com.orangehrm.actiondriver.ActionDriver;
import com.orangehrm.base.BaseClass;

public class HomePage {
	private ActionDriver actiondriver;
	private By admintab=By.xpath("//span[text()='Admin']");
	private By useridbutton=By.className("oxd-userdropdown-tab");
	private By logout=By.xpath("//a[text()='Logout']");
	private By ornageHRM=By.cssSelector(".oxd-brand-banner>img");

	public HomePage() {
		this.actiondriver = BaseClass.getactionDriver();;

	}
	public boolean admintabvisble() {
		return actiondriver.isDisplayed(admintab);
	}
	public boolean ornageHRMdisplayed() {
		return actiondriver.isDisplayed(ornageHRM);
	}
	
	public void logout() {
		actiondriver.click(useridbutton);
		actiondriver.click(logout);
	}
	
	
	
}

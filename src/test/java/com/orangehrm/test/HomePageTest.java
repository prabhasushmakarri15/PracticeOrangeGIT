package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utility.ExtentManager;

public class HomePageTest extends BaseClass {
	private LoginPage loginpage;
	private HomePage homepage;
	@BeforeMethod
	public void setUppages() {
		loginpage=new LoginPage();
		homepage=new HomePage();
		
	}
	
	@Test
	public void checkOrangelogo() {
		//ExtentManager.startTest("checkorange logo Test");
		loginpage.login("admin", "admin123");
		Assert.assertTrue(homepage.ornageHRMdisplayed(), "logo is not displayed");
		ExtentManager.logStep("Logo is available");
	}
	

}

package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.pages.HomePage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utility.DataProviders;
import com.orangehrm.utility.ExtentManager;

public class LoginTest extends BaseClass{
	private LoginPage loginpage;
	private HomePage homepage;
	
	@BeforeMethod
	public void setUppages() {
		loginpage=new LoginPage();
		homepage=new HomePage();
		
	}
	
	@Test(dataProvider="validLoginData", dataProviderClass = DataProviders.class)
	public void verifyvalidloginvalid(String username,String password) {
		//ExtentManager.startTest("valid login Test");
		loginpage.login(username, password);
		ExtentManager.logStep("Admin tab should visible");
		Assert.assertTrue(homepage.admintabvisble(),"Admin tab should be visible after login");
		staticwait(5);
		homepage.logout();
		ExtentManager.logStep("Logout successfull");
		staticwait(5);
	}
	@Test(dataProvider="inValidLoginData", dataProviderClass = DataProviders.class)
	public void verifinvalidlogin(String username,String password) {
	//	ExtentManager.startTest("In-valid login Test");
		loginpage.login(username, password);
		String errormessage="Invalid credentials";
		Assert.assertTrue(loginpage.verifyerrormessage(errormessage),"invalid credentials");
		ExtentManager.startTest("In-valid login Test successfull");
	}
	
	

}

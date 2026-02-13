package com.orangehrm.test;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.orangehrm.base.BaseClass;
import com.orangehrm.utility.ExtentManager;

public class Sampleclass2 extends BaseClass {
	
	@Test
	public void findtitle() {
	//	ExtentManager.startTest("Find title1");
		System.out.println(getDriver().getTitle());
		Assert.assertEquals(getDriver().getTitle(),"OrangeHRM" );
	}

}

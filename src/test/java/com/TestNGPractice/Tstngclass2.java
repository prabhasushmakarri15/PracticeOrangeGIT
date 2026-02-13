package com.TestNGPractice;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.Test;

public class Tstngclass2 {
	@BeforeClass
	public void beforesuite() {
		System.out.println("Before class2");
	}
@Test
public void Test1() {
	System.out.println("class2 test1");
}
}

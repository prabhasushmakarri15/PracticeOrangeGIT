package com.TestNGPractice;

import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Testngclass1 {
	
	@BeforeSuite
	public void cbeforesuite() {
		System.out.println("Before suite class1");
	}
	@BeforeTest
	public void beforeTest() {
		System.out.println("Before Test class1");
	}
	@BeforeMethod
	public void beforeMethod() {
		System.out.println("Before Method class1");
	}
	@BeforeClass
	public void beforeClass() {
		System.out.println("Before class class1");
	}
	@Test
	public void Test1() {
		System.out.println("Test1");
	}
	@Test
	public void Test2() {
		System.out.println("Test2");
	}

}

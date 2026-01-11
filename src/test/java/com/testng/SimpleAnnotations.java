package com.testng;

import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class SimpleAnnotations {
	
	@BeforeSuite
	private void propertySetting() {
		System.out.println("PROPERTY SETTING");
	}
	@BeforeTest
	private void launchBrowser() {
		System.out.println("BROWSER LAUNCHED");
	}
	@BeforeClass
	private void launchUrl() {
		System.out.println("URL LAUNCHED");
	}
	@BeforeMethod
	private void logIn() {
		System.out.println("LOGGED IN");
	}
	@Test
	private void userName() {
		System.out.println("USERNAME");
	}
	@Test
	private void passWord() {
		System.out.println("PASSWORD");
	}
	@Test
	private void click() {
		System.out.println("CLICK");
	}
	@AfterMethod
	private void logOut() {
		System.out.println("LOGGED OUT");
	}
	@AfterClass
	private void screenshot() {
		System.out.println("SCREENSHOT");
	}
	@AfterTest
	private void browserClose() {
		System.out.println("BROWSER CLOSED");
	}
	@AfterSuite
	private void browserTerminate() {
		System.out.println("BROWSER TERMINATED");
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	

}

package com.testng;

import org.testng.annotations.Test;

import com.baseclass.Base;

public class CrossBrowserTesting extends Base{
	
	@Test
	private void firefox() {
		launchBrowser("firefox");
		getUrl("https://www.google.com/");
		System.out.println("Browser ID ="+Thread.currentThread().getId());
	}
	
	@Test
	private void chrome() {
		launchBrowser("chrome");
		getUrl("https://www.google.com/");
		System.out.println("Browser ID ="+Thread.currentThread().getId());
	}
	
	@Test
	private void edge() {
		launchBrowser("edge");
		getUrl("https://www.google.com/");
		System.out.println("Browser ID ="+Thread.currentThread().getId());
	}
	
	

}

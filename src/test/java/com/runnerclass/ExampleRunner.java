package com.runnerclass;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

import com.utility.ReadExcelData;

public class ExampleRunner  extends ReadExcelData{
	
	public static void main(String[] args) {
		
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		String searchKey = ReadExcelData.getParticularData(4, 0);
	    driver.findElement(By.xpath("//input[@name='search_query']")).sendKeys(searchKey);
	    WebElement search = driver.findElement(By.xpath("//button[@aria-label='Search']"));
	    search.click(); 
		
		
		
		
		
		
		
		
	}
	
	
	

}

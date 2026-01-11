package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.SearchPageInterfaceElements;

public class SearchPage extends Base implements SearchPageInterfaceElements{
	
	@FindBy(linkText = laptop_linktext)
	private WebElement laptop;
	
	@FindBy(xpath = model_xpath)
	private WebElement model;
	
	@FindBy(xpath = addtocart_xpath)
	private WebElement addToCart;
	
	public SearchPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void addToCart() {
		
		
		clickElement(laptop);
		clickElement(model);
		clickElement(addToCart);
		alertExplicitWait(10);
		alertText();
		
		
		
		
		
		
		
		
		
		
		
		
		
		
		
	}

}

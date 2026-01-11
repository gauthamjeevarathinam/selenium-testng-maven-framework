package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.CheckoutInterfaceElements;

public class CheckOutPage extends Base implements CheckoutInterfaceElements{
	
	@FindBy(linkText = cart_linkText)
	private WebElement cart;
	
	@FindBy(xpath = placeOrder_xpath)
	private WebElement placeOrder;
	
	public CheckOutPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void checkOut() throws InterruptedException {
		implicitWait(30);
		explicitWait(cart, "visibilityof",30);
		clickElement(cart);
		Thread.sleep(10000);
		screenshot();
		clickElement(placeOrder);
		
	}
	

}

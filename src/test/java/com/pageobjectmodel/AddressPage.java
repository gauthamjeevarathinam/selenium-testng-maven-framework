package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.AddressPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class AddressPage extends Base implements AddressPageInterfaceElements {
	
	@FindBy(id = name_id)
	WebElement name;
	
	@FindBy(xpath = country_xpath)
	WebElement country;
	
	@FindBy(css = city_css)
	WebElement city;
	
	@FindBy(id = creditCard_id)
	WebElement creditCard;
	
	@FindBy(id = month_id)
	WebElement month;
	
	@FindBy(id = year_id)
	WebElement year;
	
	@FindBy(xpath = purchase_xpath)
	WebElement purchase;
	
	@FindBy(xpath = ok_xpath)
	WebElement ok;
	
	@FindBy(xpath = box_xpath)
	WebElement box;
	
	@FindBy(xpath = message_xpath)
	WebElement message;
	
	public AddressPage() {
		PageFactory.initElements(driver, this);
	}
	
	public void purchase() throws InterruptedException {
		implicitWait(30);
		passInput(name,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("name"));
		passInput(country,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("country"));
		passInput(city,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("city"));
		passInput(creditCard,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("creditcard"));
		passInput(month,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("month"));
		passInput(year,PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("year"));
		clickElement(purchase);
		screenshot();
		fetchText(message);
		fetchText(box);
		explicitWait(ok,"visibilityof",10);
		clickElement(ok);
		
		
	}
	
	
	

}

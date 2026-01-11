package com.pageobjectmodel;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.baseclass.Base;
import com.interfaceelements.LoginPageInterfaceElements;
import com.pageobjectmanager.PageObjectManager;

public class LoginPage extends Base implements LoginPageInterfaceElements{
	
	@FindBy(id = login_id)
	private WebElement login;
	
	@FindBy(xpath = userName_xpath)
	private WebElement username;  
	
	@FindBy(xpath = passWord_xpath)
	private WebElement password;
	
	@FindBy(xpath = logInButton_xpath)
	private WebElement loginbutton;
	
	@FindBy(id = userTitle_id)
	private WebElement usertitle;
	
	public LoginPage() {
		PageFactory.initElements(driver, this);
	}
	 public void validLogin() {
		 clickElement(login);
		 implicitWait(10);
		 passInput(username, PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("username"));
		 passInput(password, PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("password"));
		 clickElement(loginbutton);
		 explicitWait(usertitle,"visibilityof", 10);
		 fetchText(usertitle);
		 screenshot();
	 }
	
      //WebElement driver = driver.findelement(by.id"")
}

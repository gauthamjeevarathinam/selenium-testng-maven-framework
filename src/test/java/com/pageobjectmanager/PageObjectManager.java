package com.pageobjectmanager;

import com.pageobjectmodel.AddressPage;
import com.pageobjectmodel.CheckOutPage;
import com.pageobjectmodel.LoginPage;
import com.pageobjectmodel.SearchPage;
import com.utility.FileReaderManager;

public class PageObjectManager {
	
	private LoginPage loginPage;
	//LoginPage loginPage =new LoginPage();
	private FileReaderManager fileReaderManager;
	private SearchPage searchPage;
	private CheckOutPage checkOutPage;
	private AddressPage addressPage;
	private static PageObjectManager pageObjectManager;
	
	public AddressPage getAddressPage() {
		if(addressPage == null) {
			addressPage = new AddressPage();
		}
		return addressPage;
	}

	public CheckOutPage getCheckOutPage() {
		if(checkOutPage == null) {
			checkOutPage = new CheckOutPage();
		}
		return checkOutPage;
	}

	public SearchPage getSearchPage() {
		if(searchPage==null) {
			searchPage = new SearchPage();
		}
		return searchPage;
	}

	
	
	public LoginPage getLoginPage() {
		if (loginPage == null) {
			loginPage = new LoginPage();
		}
		return loginPage;
	}

	public FileReaderManager getFileReaderManager() {
		if(fileReaderManager == null) {
			fileReaderManager = new FileReaderManager();
		}
		return fileReaderManager;
	}

	
	public static PageObjectManager getPageObjectManager() {
		if(pageObjectManager == null) {
			pageObjectManager = new PageObjectManager();
		}
		return pageObjectManager;
	}

	}
	



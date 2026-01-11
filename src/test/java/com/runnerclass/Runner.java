package com.runnerclass;

import com.baseclass.Base;
import com.pageobjectmanager.PageObjectManager;

public class Runner extends Base{
	
	public static void main(String[] args) throws InterruptedException {
			launchBrowser(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("browser"));
			getUrl(PageObjectManager.getPageObjectManager().getFileReaderManager().getDataProperty("url"));
			PageObjectManager.getPageObjectManager().getLoginPage().validLogin();
			PageObjectManager.getPageObjectManager().getSearchPage().addToCart();
			PageObjectManager.getPageObjectManager().getCheckOutPage().checkOut();
			PageObjectManager.getPageObjectManager().getAddressPage().purchase();
			
		
		
		
	}

}

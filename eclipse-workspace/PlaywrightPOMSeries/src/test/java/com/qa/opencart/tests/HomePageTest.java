package com.qa.opencart.tests;

import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;
import org.testng.Assert;
import org.testng.annotations.AfterTest;
import com.microsoft.playwright.Page;
import com.qa.opencart.pages.HomePage;
import com.qateam.opencart.factory.PlaywrightFactory;

public class HomePageTest {
	PlaywrightFactory pf;
	Page page;
	HomePage homePage;
	@BeforeTest
		public void setup() {
		pf= new PlaywrightFactory();
		 page=pf.initBrowser("Chromium");
		 homePage= new HomePage(page);
	}
	
	@Test
	public void homePageTitleTest() {
	String actaulTitle=homePage.getHomePageTitle();
	Assert.assertEquals(actaulTitle, "Your Store");
	}
	
	@Test
	public void homePageURLTest() {
	String  actualURL =homePage.HomePageURL();
	Assert.assertEquals(actualURL, "https://naveenautomationlabs.com/opencart/");
	}
	
	@Test
	public void searchTest() {
		String actualSearchHeader=homePage.doSearch("iMac");
		Assert.assertEquals(actualSearchHeader, "Search - iMac");
		
	}
	@AfterTest
	public void teardown() {
		page.context().browser().close();
		
}
}

package com.qa.opencart.pages;

import com.microsoft.playwright.Page;

public class HomePage {
private	Page page;
	
	//1. String Locators-OR
	private String search ="input[name ='search']";
	private String searchIcon = "div#search button"; //css selector
	private String searchPageHeader ="div#content h1"; //this comes in next page..will check later.....
	
	//2. page constructor
	public  HomePage(Page page) {	
		this.page=page;
	}
		//3. page actions/methods:
		public String getHomePageTitle() {
		String	title= page.title();
		System.out.println("The page title is:" + title);
		return page.title();
		}
			public String HomePageURL() {
			String	url=page.url();
			
			System.out.println("The URL is:" + url);
				 return page.url();
			
			}
			public String doSearch(String productName) {
				
				page.fill(search,productName);
				
				page.click(searchIcon);
				
				String header=page.textContent(searchPageHeader);
				System.out.println("The Search header is:" + header);
				return header;
			}
		
	
}
 
package org.Test;

import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestExecution extends BasePage{
	
	@Parameters({"browser"})
	@BeforeMethod
	public void openBrowser(String browser) {
		setBrowser(browser);
	}
	
	@Parameters({"item","url"})
	@Test
	public void searchItem(String item,String url) {
		setChromeBrowser();
		launchURL(url);
		implicitWait(5000);
		maxWindow();
		OrderItem o=new OrderItem();
		sendText(o.getSearchBox(),item);
		clickOnElement(o.getSearchButton());
		switchWindow();
		o.quit();
	}
	
	@Test(invocationCount=2,dataProvider="data",dataProviderClass=DataProviding.class)
	public void selectItem(String item){	
	setChromeBrowser();
	launchURL("https://www.amazon.in/");
	implicitWait(5);
	maxWindow();
	OrderItem o=new OrderItem();
	sendText(o.getSearchBox(),item);
	clickOnElement(o.getSearchButton());
	switchWindow();
	implicitWait(5);
	quit();
	}
	
	@AfterMethod
	public void tearDown() {
		if(driver!=null) {
			driver.quit();
		}
	}
	

}

package org.Test;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;
import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class BasePage {

	public static WebDriver driver;
	
	public static void sendText(WebElement element,String text) {
	element.sendKeys(text);	
	}
	
	public static void quit() {
		driver.quit();
	}
	public static void close() {
		driver.close();
	}
	public static void clickOnElement(WebElement element) {
		element.click();
	}
	public static void setChromeBrowser() {
		driver=new ChromeDriver();
	}
	
	public static void setFireFox() {
		driver=new FirefoxDriver();
	}
	
	public static void setEdgeBrowser() {
		driver=new EdgeDriver();
	}
	public static String getURL() {
		return driver.getCurrentUrl();
	}
	public static void launchURL(String text) {
		driver.get(text);
	}
	public static void maxWindow() {
		driver.manage().window().maximize();
	}
	public static void implicitWait(int time) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(time));
	}
	
	public static void sleep(int time) throws InterruptedException {
		Thread.sleep(Duration.ofSeconds(time));
	}
	public static String getTitle() {
		return driver.getTitle();
	}
	
	public static WebElement getElementById(String xpathString) {
		return driver.findElement(By.id(xpathString));
	}
	
	public static WebElement getElementByXpath(String xpath) {
		return driver.findElement(By.xpath(xpath));
	}
	
	public static WebElement getElementByName(String name) {
		return driver.findElement(By.name(name));
	}
	
	public static void switchHomeWindow() {
		String handle = driver.getWindowHandle();
		driver.switchTo().window(handle);
	}
	
	public static void switchWindow() {
		String handle = driver.getWindowHandle();
		Set<String> allWindowId = driver.getWindowHandles();
		for(String x :allWindowId) {
			if(!handle.equals(x)) {
				driver.switchTo().window(x);
			}
		}
	}
	
	public static void enterKeyPress() throws AWTException {
		Robot r= new Robot();
		r.keyPress(KeyEvent.VK_ENTER);		
	}
	
	public static void setBrowser(String browser) {
		if(browser.equals("chrome")) {
			BasePage.setChromeBrowser();
		}
		else if(browser.equals("firefox")) {
			BasePage.setFireFox();
		}
		else if(browser.equals("edge")) {
			BasePage.setEdgeBrowser();
		}
	}
}

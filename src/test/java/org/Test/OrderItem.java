package org.Test;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrderItem extends BasePage {

	public OrderItem() {
		
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
	private static WebElement searchBox;
	
	@FindBy(xpath="//input[@id='nav-search-submit-button']")
	private static WebElement searchButton;

	@FindBy(xpath="(//*[@class='a-link-normal s-line-clamp-3 s-link-style a-text-normal']/h2)[1]")
	public static WebElement selectItem1;
	
	@FindBy(xpath="(//input[@id='add-to-cart-button'])[2]")
	private static WebElement addToCart;
	
	
	public static WebElement getAddToCart() {
		return addToCart;
	}

	public static void setAddToCart(WebElement addToCart) {
		OrderItem.addToCart = addToCart;
	}

	public static WebElement getSelectItem1() {
		return selectItem1;
	}

	public static void setSelectItem1(WebElement selectItem1) {
		OrderItem.selectItem1 = selectItem1;
	}

	public static WebElement getSearchBox() {
		return searchBox;
	}

	public static void setSearchBox(WebElement searchBox) {
		OrderItem.searchBox = searchBox;
	}

	public static WebElement getSearchButton() {
		return searchButton;
	}

	public static void setSearchButton(WebElement searchButton) {
		OrderItem.searchButton = searchButton;
	}
	
	
	
}

package org.Test;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class loginPojo extends BasePage{

	public loginPojo() {
		PageFactory.initElements(driver, this);
	}
//	@FindBy(xpath="//input[@id='twotabsearchtextbox']")
//	private WebElement ;
	
	@FindBy(id="Password")
	private WebElement txtPass;
	
	@FindBy(xpath="//input[@class='button-1 login-button']")
	private WebElement loginBtn;
	
	@FindBy(xpath="")
	private WebElement logOut;

//	public WebElement getTxtEmail() {
//		return txtEmail;
//	}
//
//	public void setTxtEmail(WebElement txtEmail) {
//		this.txtEmail = txtEmail;
//	}

	public WebElement getTxtPass() {
		return txtPass;
	}

	public void setTxtPass(WebElement txtPass) {
		this.txtPass = txtPass;
	}

	public WebElement getLoginBtn() {
		return loginBtn;
	}

	public void setLoginBtn(WebElement loginBtn) {
		this.loginBtn = loginBtn;
	}

	public WebElement getLogOut() {
		return logOut;
	}

	public void setLogOut(WebElement logOut) {
		this.logOut = logOut;
	}
}

package com.ninza.hrm.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
@FindBy(id = "username")
private WebElement usernameTextField;
@FindBy(id = "inputPassword")
private WebElement passwordTextField;
@FindBy(xpath = "//button[text()=\"Sign in\"]")
private WebElement singinButton;

public LoginPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getUsernameTextField() {
	return usernameTextField;
}

public WebElement getPasswordTextField() {
	return passwordTextField;
}

public WebElement getSinginButton() {
	return singinButton;
}

public void login(String username,String password) {
	usernameTextField.sendKeys(username);
	passwordTextField.sendKeys(password);
	singinButton.click();
	
}
}

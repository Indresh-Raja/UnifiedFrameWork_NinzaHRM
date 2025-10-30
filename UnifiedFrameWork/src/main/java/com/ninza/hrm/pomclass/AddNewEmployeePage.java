package com.ninza.hrm.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddNewEmployeePage {
@FindBy(xpath = "//label[text()=\"Name*\"]/..//input")
private WebElement nameTextField;
@FindBy(xpath = "//label[text()=\"Email*\"]/..//input")
private WebElement emailTextField;
@FindBy(xpath = "//label[text()=\"Phone*\"]/..//input")
private WebElement phoneTextField;
@FindBy(xpath = "//label[text()=\"Username*\"]/..//input")
private WebElement usernameTextField;
@FindBy(xpath = "//label[text()=\"Designation*\"]/..//input")
private WebElement designationTextField;
@FindBy(xpath = "//label[text()=\"Experience*\"]/..//input")
private WebElement experienceTextField;
@FindBy(xpath = "//label[text()=\" Project*\"]")
private WebElement projectDropDown;
@FindBy(xpath = "//input[@value=\"Add\"]")
private WebElement addButton;

public AddNewEmployeePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getNameTextField() {
	return nameTextField;
}

public WebElement getEmailTextField() {
	return emailTextField;
}

public WebElement getPhoneTextField() {
	return phoneTextField;
}

public WebElement getUsernameTextField() {
	return usernameTextField;
}

public WebElement getDesignationTextField() {
	return designationTextField;
}

public WebElement getExperienceTextField() {
	return experienceTextField;
}

public WebElement getProjectDropDown() {
	return projectDropDown;
}

public WebElement getAddButton() {
	return addButton;
}


}

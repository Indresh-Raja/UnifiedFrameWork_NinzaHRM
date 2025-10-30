package com.ninza.hrm.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class EmployeePage {
@FindBy(xpath = "//span[text()=\"Add New Employee\"]")
private WebElement addNewEmployeeButton;

public EmployeePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getAddNewEmployeeButton() {
	return addNewEmployeeButton;
}


}

package com.ninza.hrm.pomclass;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


import com.ninza.hrm.generic.webdriverutility.WebDriverUtility;

public class CreateProjectPage {
@FindBy(name = "projectName")
private WebElement projectnametextfield;
@FindBy(name = "teamSize")
private WebElement teamSizetextfield;
@FindBy(name = "createdBy")
private WebElement createdBynametextfield;
@FindBy(xpath = "//label[text()='Project Status ']/..//select")
private WebElement statusdropdown;
@FindBy(xpath = "//input[@value=\"Add Project\"]")
private WebElement addProjectButton;
@FindBy(xpath = "//input[@value=\"Cancel\"]")
private WebElement cancelButton;


public CreateProjectPage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getProjectnametextfield() {
	return projectnametextfield;
}

public WebElement getTeamSizetextfield() {
	return teamSizetextfield;
}

public WebElement getCreatedBynametextfield() {
	return createdBynametextfield;
}

public WebElement getStatusdropdown() {
	return statusdropdown;
}

public WebElement getAddProjectButton() {
	return addProjectButton;
}

public WebElement getCancelButton() {
	return cancelButton;
}


}

package com.ninza.hrm.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage {
@FindBy(linkText = "Home")
private WebElement homemodule;
@FindBy(linkText = "Dashboard")
private WebElement Dashboardmodule;
@FindBy(linkText = "Projects")
private WebElement Projectsmodule;
@FindBy(linkText = "Employees")
private WebElement Employeesmodule;
@FindBy(linkText = "Status")
private WebElement Statusmodule;
@FindBy(linkText = "Manage")
private WebElement Managemodule;
@FindBy(linkText = "Settings")
private WebElement Settingsmodule;
@FindBy(linkText = "Resources")
private WebElement Resourcesmodule;
@FindBy(linkText = "About")
private WebElement Aboutmodule;
@FindBy(linkText = "Contact Admin")
private WebElement ContactAdminmodule;

public HomePage(WebDriver driver) {
	PageFactory.initElements(driver, this);
}

public WebElement getHomemodule() {
	return homemodule;
}

public WebElement getDashboardmodule() {
	return Dashboardmodule;
}

public WebElement getProjectsmodule() {
	return Projectsmodule;
}

public WebElement getEmployeesmodule() {
	return Employeesmodule;
}

public WebElement getStatusmodule() {
	return Statusmodule;
}

public WebElement getManagemodule() {
	return Managemodule;
}

public WebElement getSettingsmodule() {
	return Settingsmodule;
}

public WebElement getResourcesmodule() {
	return Resourcesmodule;
}

public WebElement getAboutmodule() {
	return Aboutmodule;
}

public WebElement getContactAdminmodule() {
	return ContactAdminmodule;
}

}

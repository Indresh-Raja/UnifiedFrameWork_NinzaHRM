package com.ninza.hrm.pomclass;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProjectPage {
	@FindBy(xpath = "//span[text()='Create Project']")
	private WebElement createProjectButton;
	@FindBy(xpath = "//div[@class='col-sm-6']/..//select[@class='form-control']")
	private WebElement dropdown;
	@FindBy(xpath = "//input[@placeholder='Search by Project Name']")
	private WebElement searchTextField;
	@FindBy(xpath = "//tr[@class='tr']/child::td[position()=1]")
	private WebElement projectID;
	
	public ProjectPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}

	public WebElement getCreateProjectButton() {
		return createProjectButton;
	}

	public WebElement getDropdown() {
		return dropdown;
	}

	public WebElement getSearchTextField() {
		return searchTextField;
	}

	public WebElement getProjectID() {
		return projectID;
	}
	
	
}

package com.ninzahrm.unified;

import java.io.IOException;
import java.sql.SQLException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;
import org.testng.annotations.Test;

import com.ninza.hrm.basetest.Baseclass;
import com.ninza.hrm.generic.webdriverutility.WebDriverUtility;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;
import com.ninza.hrm.pomclass.CreateProjectPage;
import com.ninza.hrm.pomclass.HomePage;
import com.ninza.hrm.pomclass.ProjectPage;

public class CreateProjectFE extends Baseclass{
	@Test
   public void createProject() throws SQLException, EncryptedDocumentException, IOException, InterruptedException {
	 HomePage hp=new HomePage(driver);
	 Thread.sleep(3000);
	 hp.getProjectsmodule().click();
	 ProjectPage pp=new ProjectPage(driver);
	 pp.getCreateProjectButton().click();
	 Thread.sleep(3000);
	 CreateProjectPage cpp=new CreateProjectPage(driver);
	 ExcelSheetUtility excel=new ExcelSheetUtility();
		String projectname=excel.getDataFromExcelSheet("project", 1, 0);
		String createdby=excel.getDataFromExcelSheet("project", 1, 2);
		String status=excel.getDataFromExcelSheet("project", 1, 3);
		String name=projectname+java.createRandomNumber();
		cpp.getProjectnametextfield().sendKeys(name);
		cpp.getCreatedBynametextfield().sendKeys(createdby);
		WebDriverUtility wd=new WebDriverUtility();
		Thread.sleep(3000);
		wd.selectDropDown(cpp.getStatusdropdown(), "Created");
		cpp.getAddProjectButton().click();
		
		Thread.sleep(8000);
		WebElement dropdown=driver.findElement(By.xpath("//div[@class='col-sm-6']/..//select[@class='form-control']"));
	  Select s=new Select(dropdown);
	   s.selectByVisibleText("Search by Project Name");
	   driver.findElement(By.xpath("//input[@placeholder='Search by Project Name']")).sendKeys(name);
	  String id = driver.findElement(By.xpath("//tr[@class='tr']/child::a//td")).getText();

		int lastrow = excel.getLastRow("Sheet1");
		excel.setDataInToExcelSheet("Sheet1", lastrow+1, 0, name);
		excel.setDataInToExcelSheet("Sheet1", lastrow+1, 1, id);
   } 
}


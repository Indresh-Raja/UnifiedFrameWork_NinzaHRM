package com.ninzahrm.unified;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.ninza.hrm.basetest.Baseclass;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;
import com.ninza.hrm.pomclass.HomePage;
import com.ninza.hrm.pomclass.ProjectPage;

public class DeleteProjectInFE extends Baseclass{
	@Test
	public void delete() throws EncryptedDocumentException, IOException, InterruptedException {
		ExcelSheetUtility excel = new ExcelSheetUtility();
		String projectid = excel.getDataFromExcelSheet("Sheet1", excel.getLastRow("Sheet1"), 1);
		
		Thread.sleep(5000);
		HomePage hp=new HomePage(driver);
		hp.getProjectsmodule().click();
		Thread.sleep(2000);
		ProjectPage pp=new ProjectPage(driver);
		Thread.sleep(3000);
		pp.getSearchTextField().sendKeys(projectid);
//		driver.findElement(By.xpath("//div/descendant::input[@placeholder='Search by Project Id']")).sendKeys(projectid);
		Thread.sleep(3000);
	}
}

package com.ninzahrm.unified;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.ninza.hrm.basetest.Baseclass;
import com.ninza.hrm.genericUtility.DatabaseUtility;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;

public class ValidateProjectInDB{
	@Test
	public void validateproject() throws SQLException, IOException {
		ExcelSheetUtility excel = new ExcelSheetUtility();
		String projectid = excel.getDataFromExcelSheet("Sheet1", excel.getLastRow("Sheet1"), 1);
		DatabaseUtility database = new DatabaseUtility();
		String expected = database.getDataFromDataBase(projectid);
		System.out.println(expected);
//		Assert.assertEquals(expected, projectid);
	}

}

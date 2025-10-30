package com.ninzahrm.unified;

import java.io.IOException;
import java.sql.ResultSet;
import java.sql.SQLException;

import org.testng.annotations.Test;

import com.ninza.hrm.genericUtility.DatabaseUtility;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;

public class GetProjectInDB {
	@Test
	public void getProject() throws SQLException, IOException {
		ExcelSheetUtility excel = new ExcelSheetUtility();
		String projectid = excel.getDataFromExcelSheet("Sheet1", excel.getLastRow("Sheet1"), 1);
		
		DatabaseUtility database = new DatabaseUtility();
		String actual = database.getDataFromDataBase(projectid);
		System.out.println(actual);
		
	}
}

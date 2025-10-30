package com.ninzahrm.unified;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.Test;

import com.ninza.hrm.genericUtility.DatabaseUtility;

public class CreateProjectInDB {
	@Test
	public void create() throws SQLException, IOException {
		DatabaseUtility dUtil=new DatabaseUtility();
		int result = dUtil.executeNonSelectQuery("INSERT INTO project VALUES ('TY_PROJ_158','Indresh',	'01/09/2025','Tacos5256','Created',0);");
		System.out.println(result);
		
		String expected = dUtil.getDataFromDataBase("TabiHealthAutomation");
		System.out.println(expected);
	}
}

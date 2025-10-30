package com.ninzahrm.unified;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.ninza.hrm.ApibaseTest.APIBaseTest;
import com.ninza.hrm.IEndpoints.IEndPoints;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;

import static io.restassured.RestAssured.*;

public class UpdateProjectInBE extends APIBaseTest{
	@Test
	public void update() throws EncryptedDocumentException, IOException {
		ExcelSheetUtility excel = new ExcelSheetUtility();
		String projectid = excel.getDataFromExcelSheet("Sheet1", excel.getLastRow("Sheet1"), 1);
		
		given()
			.spec(reqSpec)
			.pathParam("projectId", projectid)
			.body("{\r\n"
					+ "  \"createdBy\": \"Raja\",\r\n"
					+ "  \"projectName\": \"Powerkutty11\",\r\n"
					+ "  \"status\": \"Created\",\r\n"
					+ "  \"teamSize\": 0\r\n"
					+ "}")
			.log().all()
		.when()
			.put(IEndPoints.GETPROJECT)
		.then()
			.log().all();
	}
}

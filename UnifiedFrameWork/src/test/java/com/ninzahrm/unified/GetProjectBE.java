package com.ninzahrm.unified;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

import com.ninza.hrm.ApibaseTest.APIBaseTest;
import com.ninza.hrm.IEndpoints.IEndPoints;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;

import io.restassured.http.ContentType;

import static io.restassured.RestAssured.*;

import java.io.IOException;

public class GetProjectBE extends APIBaseTest {
	@Test
	public void getProjectBE() throws EncryptedDocumentException, IOException {
		ExcelSheetUtility excel = new ExcelSheetUtility();
		String projectid = excel.getDataFromExcelSheet("Sheet1", excel.getLastRow("Sheet1"), 1);
		given()
			.spec(reqSpec)
			.pathParam("projectId", projectid)
		.when()
			.get(IEndPoints.GETPROJECT)
		.then()
			.log().all();
	}
}

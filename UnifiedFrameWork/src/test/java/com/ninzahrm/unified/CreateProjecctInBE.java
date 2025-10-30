package com.ninzahrm.unified;

import com.ninza.hrm.ApibaseTest.APIBaseTest;
import com.ninza.hrm.IEndpoints.IEndPoints;
import com.ninza.hrm.generic.webdriverutility.JavaUtility;
import com.ninza.hrm.genericUtility.ExcelSheetUtility;
import com.ninza.hrm.pojoUtility.CreateProject;

import io.restassured.response.Response;

import static io.restassured.RestAssured.*;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.annotations.Test;

public class CreateProjecctInBE extends APIBaseTest{
	@Test
	public void createProjectThrought() throws EncryptedDocumentException, IOException {
	JavaUtility java=new JavaUtility();
	int random = java.createRandomNumber();
		CreateProject obj=new CreateProject("Indresh", "Tacos"+random, "Created", 0);
        Response result = given()
          .spec(reqSpec)
          .body(obj)
        .when()
             .post(IEndPoints.ADDPROJECT);
        result.then()
        	.statusCode(201)
            .log().all();
		
        String projectName = result.jsonPath().getString("projectName");
        String projectId = result.jsonPath().getString("projectId");
        
        ExcelSheetUtility excel=new ExcelSheetUtility();
        int lastrow = excel.getLastRow("Sheet1");
		excel.setDataInToExcelSheet("Sheet1", lastrow+1, 0, projectName);
		excel.setDataInToExcelSheet("Sheet1", lastrow+1, 1, projectId);
	}

}

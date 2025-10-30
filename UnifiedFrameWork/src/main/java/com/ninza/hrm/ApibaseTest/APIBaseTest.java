package com.ninza.hrm.ApibaseTest;

import java.io.IOException;
import java.sql.SQLException;

import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

import com.ninza.hrm.genericUtility.DatabaseUtility;
import com.ninza.hrm.genericUtility.FileUtility;

import io.restassured.builder.RequestSpecBuilder;
import io.restassured.builder.ResponseSpecBuilder;
import io.restassured.http.ContentType;
import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;

public class APIBaseTest {

	DatabaseUtility database = new DatabaseUtility();
	FileUtility flib = new FileUtility();
	public RequestSpecification reqSpec;
	public ResponseSpecification resSpec;

	@BeforeSuite
	public void databaseconnection() throws SQLException, IOException {
		database.connectToDataBase();
		String baseUrl = flib.getDataFromPropertyFile("url");
		System.out.println(baseUrl);
		RequestSpecBuilder request = new RequestSpecBuilder();
		request.setBaseUri(baseUrl);
		request.setContentType(ContentType.JSON);
		reqSpec = request.build();
	}

	@AfterSuite
	public void disConnectDatabase() throws SQLException, IOException {
		database.closeDataBase();
		ResponseSpecBuilder response=new ResponseSpecBuilder();
		response.expectContentType(ContentType.JSON);
		resSpec=response.build();
	}
}

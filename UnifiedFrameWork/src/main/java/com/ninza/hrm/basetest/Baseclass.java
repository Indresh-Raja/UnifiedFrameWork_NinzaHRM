package com.ninza.hrm.basetest;

import java.io.IOException;
import java.sql.SQLException;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.remote.RemoteWebDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.ninza.hrm.generic.webdriverutility.JavaUtility;
import com.ninza.hrm.generic.webdriverutility.WebDriverUtility;
import com.ninza.hrm.genericUtility.DatabaseUtility;
import com.ninza.hrm.genericUtility.FileUtility;
import com.ninza.hrm.pomclass.LoginPage;

import io.restassured.specification.RequestSpecification;
import io.restassured.specification.ResponseSpecification;



public class Baseclass {
	public RemoteWebDriver driver=null;
    public DatabaseUtility db=new DatabaseUtility();
    public WebDriverUtility wd=new WebDriverUtility();
    public FileUtility flib=new FileUtility();
    public JavaUtility java=new JavaUtility();
    public RequestSpecification spec;
	public ResponseSpecification responsespec;
   
	//@BeforeSuite (groups = {"smokeTest","RegressionTest"})
	public void confiBS() throws SQLException, IOException {
		db.connectToDataBase();
		
	}
	
	@BeforeClass (groups = {"smokeTest","RegressionTest"})
	public void configBC() throws IOException {
		
		
	String browser=flib.getDataFromPropertyFile("browser");


		if(browser.contains("chrome"))
		{
			driver=new ChromeDriver();
		}	
		else if(browser.contains("firefox")) {
			 driver=new FirefoxDriver();
		}else if(browser.contains("edge"))
		{
			 driver=new EdgeDriver();
		}
	}
	
	
	@BeforeMethod (groups = {"smokeTest","RegressionTest"})
	public void configBM() throws IOException {
		
		String url = flib.getDataFromPropertyFile("url");
		driver.get(url);
		LoginPage login=new LoginPage(driver);
		login.login(flib.getDataFromPropertyFile("username"), flib.getDataFromPropertyFile("password"));
	}
	
	//@AfterMethod (groups = {"smokeTest","RegressionTest"})
	public void configAM() {
		
		
	}
	
	@AfterClass (groups = {"smokeTest","RegressionTest"})
	public void configAC() {
		
		driver.quit();
	}
	
	
	//@AfterSuite (groups = {"smokeTest","RegressionTest"})
	public void configAS() throws SQLException, IOException {
		db.closeDataBase();
	
	}
}

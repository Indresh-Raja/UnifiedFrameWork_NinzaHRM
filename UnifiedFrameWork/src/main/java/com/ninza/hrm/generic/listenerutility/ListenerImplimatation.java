package com.ninza.hrm.generic.listenerutility;

import java.io.File;
import java.time.LocalDateTime;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.support.events.EventFiringDecorator;
import org.testng.ISuite;
import org.testng.ISuiteListener;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentReporter;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import com.ninza.hrm.generic.webdriverutility.UtilityClassObject;

public class ListenerImplimatation  implements ITestListener ,ISuiteListener{
	public ExtentReports report;
	public static ExtentTest test ;
	
	@Override
	public void onStart(ISuite suite) {
		
		String timedate = LocalDateTime.now().toString().replace(":","-");
		ExtentSparkReporter spark=new ExtentSparkReporter("./Advencereport/report--"+timedate+".html");
		spark.config().setDocumentTitle("crm test suit");
		spark.config().setReportName("crm report");
		spark.config().setTheme(Theme.DARK);
		report=new ExtentReports();
		report.attachReporter(spark);
		report.setSystemInfo("os", "window-11");
	}

	

	@Override
	public void onFinish(ISuite suite) {
		report.flush();
	}
	
	@Override
	public void onTestStart(ITestResult result) {
		
		test = report.createTest(result.getMethod().getMethodName());
		UtilityClassObject.setTest(test);
		test.log(Status.INFO, result.getMethod().getMethodName()+"===>test get start===>");
	}
	
	@Override
	public void onTestSuccess(ITestResult result) {

		test.log(Status.PASS, result.getMethod().getMethodName()+"===>test get complited===>");
	}
	
	@Override
	public void onTestFailure(ITestResult result) {

		String testname = result.getMethod().getMethodName();
		String timedate = LocalDateTime.now().toString().replace(":","-");
		
		TakesScreenshot ts=(TakesScreenshot)UtilityClassObject.getDriver();		
		
		String filepath = ts.getScreenshotAs(OutputType.BASE64);
		test.addScreenCaptureFromBase64String(filepath,"Errorfile");
		
        //test.log(Status.FAIL, result.getThrowable().getMessage());
		test.log(Status.FAIL, result.getMethod().getMethodName()+"===>test get fail===>");
	}
	
	@Override
	public void onTestSkipped(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestSkipped(result);
	}
	
	@Override
	public void onTestFailedButWithinSuccessPercentage(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedButWithinSuccessPercentage(result);
	}
	
	@Override
	public void onTestFailedWithTimeout(ITestResult result) {
		// TODO Auto-generated method stub
		ITestListener.super.onTestFailedWithTimeout(result);
	}
	
	@Override
	public void onStart(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onStart(context);
	}
	
	@Override
	public void onFinish(ITestContext context) {
		// TODO Auto-generated method stub
		ITestListener.super.onFinish(context);
	}



}

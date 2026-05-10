package utils;

import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import base.BaseClass;

public class Listeners implements ITestListener {
	public ExtentSparkReporter spark;
	public ExtentReports extent;
	public ExtentTest test;

	String fileName = "";

	public void onStart(ITestContext context) {

		String time=new SimpleDateFormat("dd.MM.yyyy.hh.mm.ss").format(new Date());
		fileName="myReport"+time+Math.random()+".html";
		
		spark=new ExtentSparkReporter(System.getProperty("user.dir")+"\\reports\\"+fileName);
		spark.config().setDocumentTitle("QA Report");
		spark.config().setReportName("functional report");
		spark.config().setTheme(Theme.DARK);
		
		extent=new ExtentReports();
		extent.attachReporter(spark);
		extent.setSystemInfo("env", "dev");
		extent.setSystemInfo("browser", "chrome");
		extent.setSystemInfo("OS", "windows");
		
	}

	public void onSuccess(ITestResult result) {

		test=extent.createTest(result.getName());
		test.log(Status.PASS," passed"+ result.getName());
	}

	public void onFailure(ITestResult result) {

		test=extent.createTest(result.getName());
		test.log(Status.FAIL,"failed" +result.getName());
		test.log(Status.INFO," reason"+ result.getThrowable());
		try {
			String imgPath=new BaseClass().captureScreen(result.getName());
			test.addScreenCaptureFromPath(imgPath);
		}catch (IOException e) {
			throw new RuntimeException(e.getMessage());
		}
	}

	public void onSkipped(ITestResult result) {


		test=extent.createTest(result.getName());
		test.log(Status.SKIP,"Skipped" +result.getName());
		test.log(Status.INFO," reason"+ result.getThrowable());
	}

	public void onFinish(ITestContext context) {

		extent.flush();
	}

}

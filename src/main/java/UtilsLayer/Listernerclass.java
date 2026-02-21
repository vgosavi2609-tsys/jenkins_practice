package UtilsLayer;

import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import BaseLayer.Baseclass;



public class Listernerclass extends Baseclass implements ITestListener {

	ExtentReports extentreports;
	ExtentTest extentTest;

	public void onStart(ITestContext context) {
		String suitename = context.getSuite().getName();

		extentreports = new ExtentReports();

		String path = System.getProperty("user.dir") + "//ExtentHTMLReports//" + DateAndTime.year() + "//"
				+ DateAndTime.monthYear() + "//" + DateAndTime.date() + "//" + suitename + DateAndTime.dateTime()
				+ ".html";

		ExtentSparkReporter extentreporter = new ExtentSparkReporter(path);

		extentreports.attachReporter(extentreporter);

	}

	public void onTestStart(ITestResult result) {

		String tcname = result.getMethod().getMethodName();

		extentTest = extentreports.createTest(tcname);

	}

	public void onTestSuccess(ITestResult result) {

		String tcname = result.getMethod().getMethodName();

		extentTest.log(Status.PASS, tcname);

		String destPath = CaptureScreenshot.screenshot("PassScreenshot", tcname);
		extentTest.addScreenCaptureFromPath(destPath);
	}

	public void onTestFailure(ITestResult result) {

		String tcname = result.getMethod().getMethodName();

		extentTest.log(Status.FAIL, tcname);

		String destPath = CaptureScreenshot.screenshot("FailScreenshot", tcname);
		
		extentTest.addScreenCaptureFromPath(destPath);

	}

	public void onTestSkipped(ITestResult result) {
		String tcname = result.getMethod().getMethodName();
		extentTest.log(Status.SKIP, tcname);

	}

	public void onFinish(ITestContext context) {
		extentreports.flush();
	}

}

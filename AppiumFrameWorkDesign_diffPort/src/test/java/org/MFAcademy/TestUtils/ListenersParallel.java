package org.MFAcademy.TestUtils;

import java.io.IOException;

import org.MFAcademy.Utils.AppiumUtils;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;

import io.appium.java_client.AppiumDriver;


	public class ListenersParallel extends AndroidBaseParallelTest2 implements ITestListener {

	    private static ExtentReports extent =
	            ExtendReporterNG.getReporterObject();

	    private static ThreadLocal<ExtentTest> extentTest =
	            new ThreadLocal<>();

	    @Override
	    public void onTestStart(ITestResult result) {
	        ExtentTest test =
	                extent.createTest(result.getMethod().getMethodName());
	        extentTest.set(test);
	    }

	    @Override
	    public void onTestSuccess(ITestResult result) {
	        extentTest.get().log(Status.PASS, "Test Passed");
	    }

	    @Override
	    public void onTestFailure(ITestResult result) {

	        extentTest.get().fail(result.getThrowable());

	        try {
	            String screenshotPath =
	                    getScreenShot(
	                            result.getMethod().getMethodName(),
	                            getDriver()
	                    );

	            extentTest.get()
	                    .addScreenCaptureFromPath(screenshotPath);

	        } catch (Exception e) {
	            e.printStackTrace();
	        }
	    }

	    @Override
	    public void onTestSkipped(ITestResult result) {
	        extentTest.get().skip("Test Skipped");
	    }

	    @Override
	    public void onFinish(ITestContext context) {
	        extent.flush();
	    }
	}

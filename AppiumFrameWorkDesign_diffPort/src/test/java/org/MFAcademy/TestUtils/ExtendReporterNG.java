package org.MFAcademy.TestUtils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtendReporterNG {
	
	static ExtentReports extent;
	
	public static ExtentReports getReporterObject() {
		
		String pathproperty="C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\test\\resources\\Reports";
		//	String path=System.getProperty(pathproperty);
		ExtentSparkReporter reporter= new ExtentSparkReporter(pathproperty);
			reporter.config().setReportName("Mobile Automation Results");
			reporter.config().setDocumentTitle("Test Results");
		
			extent= new ExtentReports();
			extent.attachReporter(reporter);
			extent.setSystemInfo("Tester", "MF");
			
			return extent;
			
		}
		
	}



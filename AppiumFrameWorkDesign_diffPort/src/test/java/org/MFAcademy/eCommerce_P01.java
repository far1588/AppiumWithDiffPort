package org.MFAcademy;

import java.time.Duration;

import org.MFAcademy.PageObject.Android.FormPage;
import org.MFAcademy.TestUtils.AndroidBaseParallelTest2;
import org.MFAcademy.TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.logging.LogEntries;
import org.openqa.selenium.logging.LogEntry;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;

public class eCommerce_P01 extends AndroidBaseParallelTest2{

//General_Store- apk file change in basttest
	
	@BeforeMethod
	public void preSetup() throws InterruptedException {
		Thread.sleep(3000);
		Activity activity=new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
		((JavascriptExecutor)getDriver()).executeScript("mobile:startActivity",ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
	}
	
	@Test(groups= {"Smoke"})
	public void FillForm_ErrorValidation() throws InterruptedException {
		
		Thread.sleep(3000);
		FormPage formpage=new FormPage(getDriver());
		formpage.setCountrySelection("Austria");
		
		formpage.setNameField("mango");
		
		formpage.setGender("Female");
	
	 formpage.setletsShopBtn();
	 System.out.println("Driver in FormPage = " + getDriver());
	 
	 //to get logs
	LogEntries logEntries = getDriver().manage().logs().get("logcat");
	 for(LogEntry entry:logEntries) {
		 System.out.println(entry.getMessage());
	 }

	}
	
	@Test
	public void FillForm_PositiveFlow() throws InterruptedException {
		Thread.sleep(3000);
		
		FormPage formpage=new FormPage(getDriver());
		
		formpage.setCountrySelection("Austria");
		
	//	formpage.setNameField("mango");
		
		//formpage.setGender("Female");
	
		formpage.setletsShopBtn();
		
		Thread.sleep(1000);
		String ToastMsg = getDriver().findElement(By.xpath("(//android.widget.Toast)[1]")).getAttribute("Name");
		Assert.assertEquals(ToastMsg, "Please enter your name");
		
		
	}
	
	
	
	
	
	
}	
	

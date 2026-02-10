package org.MFAcademy.TestUtils;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;
import java.util.Properties;

import org.MFAcademy.PageObject.Android.FormPage;
import org.MFAcademy.Utils.AppiumUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AndroidBaseParallelTest2 extends AppiumUtils{

	//FOR PARALLEL EXECUTION USE THIS CODE

	    private static ThreadLocal<AndroidDriver> driver = new ThreadLocal<>();
	    protected UiAutomator2Options options;

	    public AndroidDriver getDriver() {
	        return driver.get();
	    }

	    @Parameters({"appiumPort", "deviceName", "udid", "systemPort"})
	    @BeforeMethod
	    public void ConfigureAppium(String appiumPort,
	                                String deviceName,
	                                String udid,
	                                int systemPort) throws MalformedURLException, URISyntaxException {

	        options = new UiAutomator2Options();
	        options.setPlatformName("Android");
	        options.setDeviceName(deviceName);
	        options.setUdid(udid);
	        options.setAutomationName("UiAutomator2");
	        options.setSystemPort(systemPort);
	        options.setAutoGrantPermissions(true);
	        options.setApp(
	            "C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\test\\resources\\General-Store.apk"
	        );

	        AndroidDriver localDriver = new AndroidDriver(
	                new URI("http://127.0.0.1:" + appiumPort).toURL(),
	                options
	        );

	        driver.set(localDriver);
	    }

	    @AfterClass
	    public void tearDown() {
	        if (getDriver() != null) {
	            getDriver().quit();
	            driver.remove();
	        }
	    }
	}

	
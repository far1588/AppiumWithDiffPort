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
import org.testng.annotations.Parameters;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import io.appium.java_client.service.local.AppiumDriverLocalService;

public class AndroidBaseTest extends AppiumUtils{


	//use below code for normal execution
	
	public AndroidDriver driver;
	public UiAutomator2Options options;
	FormPage formpage;
	
	@BeforeClass
	public void ConfigureAppium() throws URISyntaxException, IOException {
		
		  AppiumDriverLocalService service;
		
			
			  Properties p=new Properties();

				try {
				    FileInputStream fis = new FileInputStream(
				        "C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\main\\resources\\data.properties"
				    );
				    p.load(fis);
				} catch (FileNotFoundException e) {
				    e.printStackTrace();
				}
				String ipAddress= p.getProperty("ipAddress");
				String port=p.getProperty("port");
				 service=startAppiumServer(ipAddress,Integer.parseInt(port));
				 
				 DesiredCapabilities cap =  new DesiredCapabilities();
					cap.setCapability("platformName", "Android");
		
	 options= new UiAutomator2Options();
	// options.setChromedriverExecutiable("set the path of chromedriver"); need to set this to switch between native to web and viceversa
	//options.setDeviceName("Masiha");
	options.setDeviceName("GeneralStore");
//	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\Mcad\\Resource\\resources\\ApiDemos-debug.apk");
	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\test\\resources\\resources\\General-Store.apk");
	options.setAutoGrantPermissions(true);
	options.setCapability("adbLogcatEvents", true);
	 driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	 
	}
	
  
	
	/*
	@AfterClass
	public void TearDown() {
		 driver.quit();   
	}  */
	
	
}


package org.MFAcademy.TestUtils;

import java.net.MalformedURLException;
import java.net.URI;
import java.net.URISyntaxException;

import org.MFAcademy.PageObject.Android.FormPage;
import org.MFAcademy.Utils.AppiumUtils;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;

public class IOSBaseTest extends AppiumUtils{

	public AndroidDriver driver;
	public UiAutomator2Options options;
	FormPage formpage;
	
	@BeforeClass
	public void ConfigureAppium() throws MalformedURLException, URISyntaxException {
		
	 options= new UiAutomator2Options();
	// options.setChromedriverExecutiable("set the path of chromedriver"); need to set this to switch between native to web and viceversa
	//options.setDeviceName("Masiha");
	options.setDeviceName("GeneralStore");
//	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\Mcad\\Resource\\resources\\ApiDemos-debug.apk");
	options.setApp("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\test\\resources\\resources\\General-Store.apk");
	
	 driver=new AndroidDriver(new URI("http://127.0.0.1:4723").toURL(), options);
	// or  driver=new AndroidDriver(service.getUrl(),options);
	 
	 
	}
	
	
	
	/*@AfterClass
	public void TearDown() {
		 driver.quit();   
	}  */
}

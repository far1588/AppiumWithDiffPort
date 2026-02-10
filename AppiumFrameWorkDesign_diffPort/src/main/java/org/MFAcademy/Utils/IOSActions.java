package org.MFAcademy.Utils;

import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;

public class IOSActions {
	
	IOSDriver driver;
	
	public IOSActions(IOSDriver driver) {
		this.driver=driver;
	}

	public void LongPressAction(WebElement ele) {
		Map<String,Object> params= new HashMap<>();
		params.put("elementId", ((RemoteWebElement) ele).getId());
		params.put("duration",2000);
		
		((JavascriptExecutor) driver).executeScript("mobile:touchAndHold", params);
}
public void SwipActions(WebElement ele, String Direction) {
	Map<String,Object> params= new HashMap<>();
	params.put("elementId", ((RemoteWebElement) ele).getId());
	params.put("direction", Direction);
	params.put("percent", 0.25);
		((JavascriptExecutor) driver).executeScript("mobile: swipe",params);
	}
	
}

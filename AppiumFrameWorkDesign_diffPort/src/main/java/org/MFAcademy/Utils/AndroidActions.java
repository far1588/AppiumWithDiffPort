package org.MFAcademy.Utils;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.remote.RemoteWebElement;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;

public class AndroidActions {
	
public	AndroidDriver driver;
	
	public AndroidActions(AndroidDriver driver) {
		this.driver=driver;
	}
	
	public void LongPressAction(WebElement ele) {
		((JavascriptExecutor) driver).executeScript("mobile: longClickGesture", ImmutableMap.of(
			    "elementId", ((RemoteWebElement) ele).getId(), "duration",2000
			));
	}
	
	public void doubleClick(WebElement ele) {

		((JavascriptExecutor) driver).executeScript("mobile: doubleClickGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId()
		));
		
	}
	
	public void clickGesture(WebElement ele) {
	
		driver.executeScript("mobile: clickGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId()
		));
	}
	
	public void dragGesture(WebElement ele, int x, int y) {
		
		((JavascriptExecutor) driver).executeScript("mobile: dragGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId(),
		    "endX", x ,
		    "endY", y
		));
	}
	
	//direction-top,down,left,right
	public void flingGesture(WebElement ele, String direction, int speed) {
		boolean canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: flingGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId(),
		    "direction", "down",
		    "speed", 500
		));
	}
	
	public void pinchOpenGesture(WebElement ele, int percentage) {
		// Java
		((JavascriptExecutor) driver).executeScript("mobile: pinchOpenGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId(),
		    "percent", percentage
		));
	}
	
	public void pinchCloseGesture(WebElement ele, int percentage) {
		// Java
		((JavascriptExecutor) driver).executeScript("mobile: pinchCloseGesture", ImmutableMap.of(
		    "elementId", ((RemoteWebElement) ele).getId(),
		    "percent", percentage
		));
	}
	
	//direction - up,down,left,right
	public void SwipActions(WebElement ele, String Direction) {
		
		((JavascriptExecutor) driver).executeScript("mobile: swipeGesture", ImmutableMap.of(
				   "elementId",((RemoteWebElement) ele).getId(),
				    "direction", Direction,
				    "percent", 0.25
				));
	}
	
	public void scrollGesture(WebElement ele, String direction, int percentage) {
	
		boolean canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
				"elementId",((RemoteWebElement) ele).getId(),
		    "direction", direction,
		    "percent", percentage
		));
	}
	
	public void scrollToEnd() {
	boolean canScrollMore;
	do{
	 canScrollMore = (Boolean) ((JavascriptExecutor) driver).executeScript("mobile: scrollGesture", ImmutableMap.of(
		    "left", 100, "top", 100, "width", 200, "height", 200,
		    "direction", "down",
		    "percent", 1.0
		));
	}while(canScrollMore);
	}
	
	
	
	public void scrollToText(String text) {
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\""+text+"\"));"));
		
	}
	
	public double getformateAmount(String Amount){
		double price = Double.parseDouble(Amount.substring(1));
		return price;
	}
}

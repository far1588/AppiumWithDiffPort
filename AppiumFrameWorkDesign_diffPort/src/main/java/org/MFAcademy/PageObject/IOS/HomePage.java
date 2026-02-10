package org.MFAcademy.PageObject.IOS;

import org.MFAcademy.Utils.IOSActions;
import org.openqa.selenium.support.PageFactory;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.ios.IOSDriver;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class HomePage extends IOSActions {

	IOSDriver driver;
	
	public HomePage(IOSDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	
}

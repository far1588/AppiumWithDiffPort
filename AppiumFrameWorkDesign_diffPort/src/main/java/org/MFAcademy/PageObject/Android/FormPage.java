package org.MFAcademy.PageObject.Android;

import org.MFAcademy.Utils.AndroidActions;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.PageFactory;
import org.testng.annotations.BeforeMethod;

import com.google.common.collect.ImmutableMap;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.Activity;
import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.pagefactory.AndroidFindBy;
import io.appium.java_client.pagefactory.AppiumFieldDecorator;

public class FormPage extends AndroidActions{

	AndroidDriver driver;
	Activity activity;
	
	public FormPage(AndroidDriver driver) {
		super(driver);
		this.driver=driver;
		PageFactory.initElements(new AppiumFieldDecorator(driver), this);
	}
	//driver.findElement(By.id("com.androidsample.generalstore:id/nameField")).sendKeys("mango");
	@AndroidFindBy(id="com.androidsample.generalstore:id/nameField")
	private WebElement nameField;
	
	//driver.findElement(By.id("com.androidsample.generalstore:id/radioFemale")).click();
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioFemale")
	private WebElement femaleOption;
	
	@AndroidFindBy(id="com.androidsample.generalstore:id/radioMale")
	private WebElement MaleOption;
	
	@AndroidFindBy(id="android:id/text1")
	private WebElement CountrySelection;
	
	//	driver.findElement(By.id("com.androidsample.generalstore:id/btnLetsShop")).click();
	@AndroidFindBy(id="com.androidsample.generalstore:id/btnLetsShop")
	private WebElement letsShopBtn;
	
	public void setNameField(String name) {
		nameField.sendKeys(name);
		driver.hideKeyboard();
	}
	
	public void setGender(String gender) {
		if(gender.contains("female"))
			femaleOption.click();
		else
			MaleOption.click();
	}
	
	public void setCountrySelection(String countryName) throws InterruptedException {
	//	driver.findElement(By.id("android:id/text1")).click();
		//driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Austria\"));"));
	//	driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='Austria']")).click();
		Thread.sleep(2000);
		CountrySelection.click();
		Thread.sleep(2000);
		scrollToText(countryName);
		Thread.sleep(2000);
		driver.findElement(By.xpath("//android.widget.TextView[@resource-id='android:id/text1' and @text='"+countryName+"']")).click();	
	}
	
	public ProductCatalogue setletsShopBtn() {
		letsShopBtn.click();
	return	new ProductCatalogue(driver);
	}
	
	public void setActivity() {
			 activity=new Activity("com.androidsample.generalstore", "com.androidsample.generalstore.MainActivity");
			((JavascriptExecutor)driver).executeScript("mobile:startActivity",ImmutableMap.of("intent","com.androidsample.generalstore/com.androidsample.generalstore.MainActivity"));
		}
	}
	


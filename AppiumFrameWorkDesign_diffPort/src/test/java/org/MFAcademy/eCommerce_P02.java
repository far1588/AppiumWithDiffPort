package org.MFAcademy;

import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.MFAcademy.PageObject.Android.FormPage;
import org.MFAcademy.TestUtils.AndroidBaseTest;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import io.appium.java_client.AppiumBy;
import tools.jackson.core.type.TypeReference;

public class eCommerce_P02 extends AndroidBaseTest{
	FormPage formpage;
	
	@BeforeMethod
	public void preSetup() {
		formpage=new FormPage(driver);
		formpage.setActivity();
	}
	
	
//General_Store- apk file change in basttest
	@Test(dataProvider="getData2")
	public void TC_01(HashMap<String,String> input) throws InterruptedException {
		Thread.sleep(3000);
		FormPage formpage=new FormPage(driver);
		formpage.setCountrySelection(input.get("country"));
		
		formpage.setNameField(input.get("name"));
		
		formpage.setGender(input.get("gender"));
	
		formpage.setletsShopBtn();
	
		
		driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector()).scrollIntoView(text(\"Jordan 6 Rings\"));"));
		Thread.sleep(1000);
		int ProductCount= driver.findElements(By.id("com.androidsample.generalstore:id/productName")).size();
		Thread.sleep(1000);
		System.out.println(ProductCount);
		for(int i=0;i<=ProductCount;i++) {
			Thread.sleep(1000);
			String ProductName = driver.findElements(By.id("com.androidsample.generalstore:id/productName")).get(i).getText();
			Thread.sleep(1000);
			System.out.println(ProductName);
			if(ProductName.equalsIgnoreCase("Jordan 6 Rings")) {
				driver.findElements(By.id("com.androidsample.generalstore:id/productAddCart")).get(i).click();
				break;
			}
		}
		driver.findElement(By.id("com.androidsample.generalstore:id/appbar_btn_cart")).click();
		Thread.sleep(1000);
		WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(1000));
		wait.until(ExpectedConditions.attributeContains(driver.findElement(By.id("com.androidsample.generalstore:id/toolbar_title")), "text","Cart" ));
		Thread.sleep(1000);
		String lastProductName = driver.findElement(By.id("com.androidsample.generalstore:id/productName")).getText();
		Assert.assertEquals(lastProductName, "Jordan 6 Rings");
	}
	
	
	
	@DataProvider
	public Object[][] getData(){
		return new Object[][] {{"Masiha","female","Argentina"}};
	}
	
	@DataProvider
	public Object[][] getData1(){
		return new Object[][] {{"Masiha","female","Argentina"},{"Masiha","male","Argentina"}};
	}
	
	@DataProvider
	public Object[][] getData2() throws IOException{
List<HashMap<String,String>> data= getJSONData("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\main\\resources\\TestData.json");	
		return new Object[][] {{"Masiha","female","Argentina"},{"Masiha","male","Argentina"}};
	}
	
	
	
	
	
	
	
	
	
}

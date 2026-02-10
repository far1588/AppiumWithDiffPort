package org.MFAcademy.Utils;

import java.io.File;
import java.io.IOException;
import java.time.Duration;
import java.util.HashMap;
import java.util.List;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.service.local.AppiumDriverLocalService;
import io.appium.java_client.service.local.AppiumServiceBuilder;
import tools.jackson.core.type.TypeReference;
import tools.jackson.databind.ObjectMapper;

public abstract class AppiumUtils {
   public AppiumDriverLocalService service;
  
	//we have used AppiumDriver as the " waitForElementToAppear()" that we created  , the driver will get confused which driver
	//it has to use , as we can use these methods in both ios and android
	public AppiumDriverLocalService startAppiumServer(String ipAddress, int port) {
		//"C:\\Users\\User\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js","127.0.0.1"
		service=new AppiumServiceBuilder().withAppiumJS(new File("C:\\Users\\User\\AppData\\Roaming\\npm\\node_modules\\appium\\build\\lib\\main.js")).withIPAddress(ipAddress).usingPort(port).build();
		service.start();
		return service;
	}
	
	
	public double getformateAmount(String Amount){
		double price = Double.parseDouble(Amount.substring(1));
		return price;
	}
	
	public String getScreenShot(String testCaseName, AppiumDriver driver ) throws IOException {
		File Source= driver.getScreenshotAs(OutputType.FILE);
		  String destination =
		            System.getProperty("user.dir") +
		            "\\src\\test\\resouces\\Screenshots\\" +
		            testCaseName + ".png";
		    FileUtils.copyFile(Source, new File(destination));
		return destination;
	}
	
	
	public void waitForElementToAppear(WebElement ele,AppiumDriver driver) {
	WebDriverWait wait=new WebDriverWait(driver, Duration.ofSeconds(1000));
	wait.until(ExpectedConditions.attributeContains((ele), "text","Cart" ));
}
	
	public List<HashMap<String,String>> getJSONData(String jsonFilePath) throws IOException{
		//convert json file content to JSON string
		String jsonContext=FileUtils.readFileToString(new File("C:\\Users\\User\\Downloads\\eclipse-java-2024-06-R-win32-x86_64\\eclipse\\Appium\\AppiumFrameWorkDesign\\src\\main\\resources\\TestData.json"));
		
		ObjectMapper mapper=new ObjectMapper();
		List<HashMap<String,String>> data= mapper.readValue(jsonContext, new TypeReference<List<HashMap<String,String>>>(){
			
		});
		
		return data;
		
	}
	
}
package report;

import java.io.File;
import java.io.IOException;
import java.util.Base64;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.MediaEntityBuilder;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;

import driver.driverFactory;

public class ExtentFactory {
	
	ThreadLocal<ExtentTest> extent = new ThreadLocal<ExtentTest>();
	
      private ExtentFactory() {
    	  
      }
      
      private static ExtentFactory instance = new ExtentFactory();
      
      public static ExtentFactory getInstance() {
    	  return instance;
      }
      
      public void setExtent(ExtentTest obj) {
    	  extent.set(obj);
    	  
      }
      public ExtentTest getExtentTest() {
    	  return extent.get();
    	  
      }
      public void removeTest() {
    	  extent.remove();
      }
      
      public static String captureAppliactionScreenshot() {
    	  TakesScreenshot screenshot = (TakesScreenshot) driverFactory.getInstance().getDriver();
    	  File file =  screenshot.getScreenshotAs(OutputType.FILE);
    	  byte [] fileContent = null;
    	  try {
			fileContent =FileUtils.readFileToByteArray(file);
		} catch (IOException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
    return Base64.getEncoder().encodeToString(fileContent);  
    	  
      }
      
      public void buttonPass(String button) {
    	  getInstance().getExtentTest().pass(button+ "is clicked");
      }
      
      public void buttonFail(String button) {
    	  getInstance().getExtentTest().fail("Error occured while clicking the" +button);
      }
      public void sendkeysPass(String value, String elemName) {
    	  getInstance().getExtentTest().pass(value+"is entered in"+elemName);
      }
      public void sendkeysFail(String value, String elemName) {
    	  getInstance().getExtentTest().fail("Error occured while enetring" +value+ "in" +elemName);
      }
      
      public void passTest(String message) {
    	  getInstance().getExtentTest().log(Status.PASS, MarkupHelper.createLabel(message,ExtentColor.GREEN));
    	  
      }
      public void failTest(String message) {
    	  getInstance().getExtentTest().fail(message, MediaEntityBuilder.createScreenCaptureFromBase64String(captureAppliactionScreenshot()).build());
    	  
      }
      
}

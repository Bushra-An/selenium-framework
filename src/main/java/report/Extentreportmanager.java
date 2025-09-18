package report;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

import constants.Constantsdemo;

public class Extentreportmanager {
	
	public static ExtentReports setUpExtentReport() {
		
		ExtentSparkReporter reporter = new ExtentSparkReporter(Constantsdemo.EXECUTION_REPORT_PATH);
		ExtentReports extent = new ExtentReports();
		extent.attachReporter(reporter);
		return extent ;
		
	}

}

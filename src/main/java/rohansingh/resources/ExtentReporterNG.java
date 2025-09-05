package rohansingh.resources;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class ExtentReporterNG {
	
	public static ExtentReports getReporterObject()
	{
		String path = System.getProperty("user.dir")+"\\reports\\index.html";
		ExtentSparkReporter reporter = new ExtentSparkReporter(path);
		reporter.config().setReportName("Web Automation Results");
		reporter.config().setDocumentTitle("Test Results");
		
	ExtentReports extent = new ExtentReports(); // assigns to the class-level variable

		extent.attachReporter(reporter);
		extent.setSystemInfo("Tester","Rahul shetty");
		return extent;
		
	}

}

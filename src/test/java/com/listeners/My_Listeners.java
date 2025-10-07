package com.listeners;

import org.openqa.selenium.WebDriver;
import org.testng.ITestContext;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.annotations.Listeners;

import com.Base.Base_class;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.markuputils.ExtentColor;
import com.aventstack.extentreports.markuputils.MarkupHelper;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;


public class My_Listeners implements ITestListener{


	//result.getInstance() gives the object of the test class currently running (Login_app).

	//Since Login_app extends Base_class, you can safely cast it to Base_class and access the initialized driver.

	
	
	ExtentSparkReporter htmlreport;
    ExtentReports reports;
    ExtentTest test;

    
    // Initialize the report only once
    public void configure_report() {
        if (reports == null) {
            // Generate the report in project by name "Report.html"
            htmlreport = new ExtentSparkReporter("Report.html");

            // Initialize the report
            reports = new ExtentReports();

            // Attach the htmlreport to the report
            reports.attachReporter(htmlreport);

            // Add system environment details
            //take the browser data from the properties file using the ref of Readcnfig class 
            reports.setSystemInfo("Browser", "Chrome");
            reports.setSystemInfo("OS", "Windows 11");
            reports.setSystemInfo("User", "Anuradha");

            // Configure appearance
            //config is the method used to set the apperance of the report
            htmlreport.config().setDocumentTitle("Test Execution Report");
            htmlreport.config().setReportName("GTPL Bank Project");
            htmlreport.config().setTheme(Theme.DARK);
            
        }
        }
    
    @Override
    public void onStart(ITestContext context) {
        configure_report();
        System.out.println("Test Suite Started: " + context.getName());
    }

    @Override
    public void onFinish(ITestContext context) {
        System.out.println("Test Suite Finished: " + context.getName());
        if (reports != null) {
        	
        	//to save the report file we are using the flush method
            reports.flush();}
        }


	@Override
	public void onTestStart(ITestResult result) {
		
	System.out.println("Test Case start :"+ result.getName());
	test = reports.createTest(result.getName());
	}

	
	
	@Override
	public void onTestSuccess(ITestResult result) {

		Object testClass = result.getInstance();

		WebDriver driver = ((Base_class) testClass).driver;

		if(driver!=null) {
			((Base_class) testClass).capture_sc(result.getName());}
		
		else {System.out.println("Driver is null");}

		System.out.println("Test Case Passed :"+ result.getName());
        test.log(Status.PASS, MarkupHelper.createLabel("Success Test Case: " + result.getName(), ExtentColor.GREEN));
   
	
	}
	
	

	@Override
	public void onTestFailure(ITestResult result) {
		Object testClass = result.getInstance();

		WebDriver driver = ((Base_class) testClass).driver;

		if(driver!=null) {
			((Base_class) testClass).capture_sc(result.getName());}
		
		System.out.println("Test Case Failed :"+ result.getName());
        test.log(Status.FAIL, MarkupHelper.createLabel("Failed Test Case: " + result.getName(), ExtentColor.RED));


	}

	
	
	@Override
	public void onTestSkipped(ITestResult result) {
		Object testClass = result.getInstance();

		WebDriver driver = ((Base_class) testClass).driver;

		if(driver!=null) {
			
			((Base_class) testClass).capture_sc(result.getName());}
		
		System.out.println("Test Case Skipped :"+ result.getName());

        test.log(Status.SKIP, MarkupHelper.createLabel("Skipped Test Case: " + result.getName(), ExtentColor.YELLOW));

	}



}

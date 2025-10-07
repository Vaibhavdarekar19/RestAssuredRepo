package com.Base;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import io.github.bonigarcia.wdm.WebDriverManager;

public class Base_class {
	public  WebDriver driver;

	@BeforeClass 
	public void setup() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		driver.get("https://demo.guru99.com/V1/index.php");
		driver.manage().window().maximize();

	}
	
	
	 public void capture_sc(String testname) {
		 
		File src= ((TakesScreenshot)driver).getScreenshotAs(OutputType.FILE);
		SimpleDateFormat time = new SimpleDateFormat("yyyyMMdd_HHmmss");
		//format that into the string
                     String F_time = time.format(new Date());
		String path="./Screenshots/" + testname +"_"+F_time+".png"; 
		
		
		File des= new File(path);

		//this will save the screenshot file inside the Screenshots folder with a  name for each test run.
		try {
			FileUtils.copyFile(src, des);
			
			System.out.println("Sc saved to "+ path);
			
			
		} catch (IOException e) {
	
			System.out.println("Failed to save screenshot: " + e.getMessage());
		}


	}
	
	
	@AfterClass
	public void teardown() {
		driver.quit();
	}
}

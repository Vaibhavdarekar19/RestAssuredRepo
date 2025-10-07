package com.GTPL_Bank;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Base.Base_class;
import com.page.Login_Page;


@Listeners(com.listeners.My_Listeners.class)
public class Login_app extends Base_class{

Login_Page lg;
	
	@BeforeMethod
    public void initPage() {
        lg = new Login_Page(driver); 
    }
	
// Validating the message for bland username and password
	@Test(priority = 1)
	public void validate_errormsg_blank_username_Pass() throws InterruptedException {
	
		lg.enter_username_Password("", "");
		lg.click_on_submit_button();
        Thread.sleep(Duration.ofSeconds(10));
		Alert alert = driver.switchTo().alert();
		String alert_msg = alert.getText();
		System.out.println("Msg displaying is---> "+alert_msg);
		
		String Exp_msg="User is not valid";
		alert.accept();
		
		SoftAssert softAssert = new SoftAssert();
		
		softAssert.assertEquals(alert_msg, Exp_msg, "Pop-up message not Matched");
	
		softAssert.assertAll();
	
	}
	
	

// validating the message for the wrong username and password
	@Test(priority = 2)
	public void validate_errormsg_wrong_username_Pass() throws InterruptedException {

        lg.enter_username_Password("1234", "564");
		lg.click_on_submit_button();
		
 		Thread.sleep(Duration.ofSeconds(10));

		Alert alert = driver.switchTo().alert();
		String alert_msg = alert.getText();
		System.out.println("Msg displaying is---> "+alert_msg);
		
		String Exp_msg="User is not valid";
		alert.accept();
		
		SoftAssert softAssert = new SoftAssert();
		
		softAssert.assertEquals(alert_msg, Exp_msg, "Pop-up message not Matched");
	
		softAssert.assertAll();
	
	}
	
	
	
//validating that home page is open after entering the valid email address and password
	@Test(priority = 3)
	public void home_page() throws InterruptedException {
		lg.enter_username_Password("mngr628859", "Evydymu"); 
		lg.click_on_submit_button();
		
		Thread.sleep(Duration.ofSeconds(10));
		String actul_title=driver.getTitle();
        System.out.println("Title of the Home Page is----> "+actul_title);		
        
        String exp_title="GTPL Bank Manager HomePage";
        
         SoftAssert softAssert = new SoftAssert();
		
		softAssert.assertEquals(actul_title, exp_title, "Home Page is not open");
		
	
		softAssert.assertAll();
		
	}
	
}
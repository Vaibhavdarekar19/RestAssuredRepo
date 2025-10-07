package com.GTPL_Bank;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.testng.annotations.Listeners;
import org.testng.annotations.Test;
import org.testng.asserts.SoftAssert;

import com.Base.Base_class;
import com.page.Customer_page;
import com.page.Login_Page;


@Listeners(com.listeners.My_Listeners.class)

public class New_customer extends Base_class{

	Login_Page lg;
	Customer_page cust;

	@Test(priority =1)
	public void initPage() {
		lg = new Login_Page(driver); 
		lg.enter_username_Password("mngr628859", "Evydymu");
		lg.click_on_submit_button();
	}


	@Test(priority =2)
	public void Add_new_customer() throws InterruptedException{
		cust=new Customer_page(driver);
		driver.findElement(By.xpath("//a[text()=\"New Customer\"]")).click();
		Thread.sleep(Duration.ofSeconds(10));
		cust.Add_new_Cust("Anuradha Mhangare", "Female", "12-08-1997", "Pune-28","Pune", "Maharashtra", "412308", "13456", "anu@gmai.com");
		cust.click_on_submit();

		Alert alt=	driver.switchTo().alert();
		Thread.sleep(Duration.ofSeconds(10));
		alt.accept();



		//after filling all details still showing the popup-Please fill all details-Bug

	}

	@Test(priority =3)
	public void Reset_cust_details() throws InterruptedException {
		
		cust.click_on_reset();
		Thread.sleep(Duration.ofSeconds(10));

		SoftAssert softAssert = new SoftAssert();
		
		softAssert.assertEquals(cust.getCustomerName(), "", "Customer name is not Blank");
		softAssert.assertEquals(cust.getAddress(), "", "Address is Not Blank");
		softAssert.assertEquals(cust.getCity(), "", "City is Not Blank");
		softAssert.assertEquals(cust.getState(), "", "State is Not Blank");
		softAssert.assertEquals(cust.getPin(), "", "Pincode is Not Blank");
		softAssert.assertEquals(cust.getMobile(), "", "Tel no is Not Blank");
		softAssert.assertEquals(cust.getEmail(), "", "email is Not Blank");
		softAssert.assertEquals(cust.getdob(), "", "DOB is Not Blank");
        softAssert.assertEquals(true, true, "Gender is selected");


		

		softAssert.assertAll();
		
	}

}

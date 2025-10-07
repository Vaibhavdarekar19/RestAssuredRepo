package com.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Login_Page {

	
	WebDriver driver;
	
	
	public Login_Page(WebDriver ldriver) {
		
		this.driver = ldriver;
		PageFactory.initElements(driver, this);	
		}
	
	@FindBy(xpath="//input[@name='uid']")
	WebElement username;
	
	@FindBy(xpath="//input[@name='password']")
	WebElement password;
	
	@FindBy(xpath="//input[@name='btnLogin']")
	WebElement submit_button;
	
	
	
	public void enter_username_Password(String id,String pass) {
		username.sendKeys(id);
		password.sendKeys(pass);
	}
	

	
	public void click_on_submit_button() {
		
		submit_button.click();
	}
	
}

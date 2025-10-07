package com.page;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class Customer_page {
	
	WebDriver driver;
	
	
	public Customer_page(WebDriver ldriver) {
		
		
		this.driver=ldriver;
		
		PageFactory.initElements(ldriver, this);
	}

	@FindBy(xpath="//input[@Name=\"name\"]")
	WebElement cust_name;
	
	@FindBy(xpath="//td[text()='Gender']/following-sibling::td[1]/input[2]")
	WebElement gender;
	
	@FindBy(xpath="//input[@Name=\"dob\"]")
	WebElement dob;
	
	@FindBy(xpath="//textarea[@Name=\"addr\"]")
	WebElement add;
	
	@FindBy(xpath="//input[@Name=\"city\"]")
	WebElement city;
	
	@FindBy(xpath="//input[@Name=\"state\"]")
	WebElement state;
	
	@FindBy(xpath="//input[@Name=\"pinno\"]")
	WebElement pincode;
	
	@FindBy(xpath="//input[@Name=\"telephoneno\"]")
	WebElement tel_no;
	
	@FindBy(xpath="//input[@Name=\"emailid\"]")
	WebElement email_id;
	
	@FindBy(xpath="//input[@Name=\"sub\"]")
	WebElement click_submit;
	
	@FindBy(xpath="//input[@Name=\"res\"]")
	WebElement click_reset;
	
	
	
	public void Add_new_Cust(String Cust_name,String Gender,String DOB,String Address,String City,String State,String Pincode,String Tel_No,String Email) {
		
		cust_name.sendKeys(Cust_name);
		gender.click();
		dob.sendKeys(DOB);
		add.sendKeys(Address);
		city.sendKeys(City);
		state.sendKeys(State);
		pincode.sendKeys(Pincode);
		tel_no.sendKeys(Tel_No);
		email_id.sendKeys(Email);
		
	}
	
	public void click_on_submit() {
		click_submit.click();
	}
	
	public void click_on_reset() {
		click_reset.click();
	}
	
	public String getCustomerName() { return cust_name.getAttribute("value"); }
    public String getAddress() { return add.getAttribute("value"); }
    public String getCity() { return city.getAttribute("value"); }
    public String getState() { return state.getAttribute("value"); }
    public String getPin() { return pincode.getAttribute("value"); }
    public String getMobile() { return tel_no.getAttribute("value"); }
    public String getEmail() { return email_id.getAttribute("value"); }
    public String getdob() { return dob.getAttribute("value"); }
    
    public boolean getgender() { return gender.isSelected(); }
}

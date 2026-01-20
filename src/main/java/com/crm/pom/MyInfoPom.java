package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class MyInfoPom 
{
	@FindBy(xpath = "//a[@class='oxd-main-menu-item active']")
	private WebElement my_info;
	
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement emp_name;
	
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement full_name;
	
	@FindBy(xpath="//label[text()='Employee Id']")
	private WebElement emp_id;
	
	
	@FindBy(xpath = "//label[text()='Employee Id']")
	private WebElement other_id;
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement license_number;

	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement expiry_date;

	
	@FindBy(xpath="//label[text()='Nationality']")
	private WebElement nationality;
	
	@FindBy(xpath="//label[text()='Marital Status']")
	private WebElement marital_status;

	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement birth_date;
	
	@FindBy(xpath="//label[text()='Gender']")
	private WebElement gender;
	
	@FindBy(xpath="/button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space'][2]")
	private WebElement save;
	
	public MyInfoPom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement myinfo()
	{
		return my_info;
	}
	public WebElement empname()
	{
		return emp_name;
	}
	public WebElement fullname()
	{
		return full_name;
	}
	public WebElement empid()
	{
		return emp_id;
	}
	public WebElement otherid()
	{
		return other_id;
	}
	public WebElement licensenumber()
	{
		return license_number;
	}
	public WebElement expirydate()
	{
		return expiry_date;
	}
	public WebElement nationality()
	{
		return nationality;
	}
	public WebElement maritalstatus()
	{
		return marital_status;
	}
	public WebElement birthdate()
	{
		return birth_date;
	}
	public WebElement gender()
	{
		return gender;
	}
	public WebElement save()
	{
		return save;
	}
}

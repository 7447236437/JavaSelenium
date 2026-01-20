package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class PIMPom
{
	@FindBy(className="oxd-main-menu-item active")
	private WebElement pim;
	
	@FindBy(xpath = "//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add_plus;
	
	
	@FindBy(xpath = "//input[@name='firstName']")
	private WebElement first_name;
	
	@FindBy(className="oxd-input oxd-input--active orangehrm-middlename")
	private WebElement middle_name;
	
	@FindBy(className="oxd-input oxd-input--active orangehrm-lastname")
	private WebElement last_name;
	
	
	@FindBy(xpath = "//label[text()='Employee Id']")
	private WebElement emp_id;
	
	@FindBy(className="oxd-text oxd-text--p user-form-header-text")
	private WebElement login_details;
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement user_name;
	
	@FindBy(xpath="//label[text()='Status']")
	private WebElement status;
	
	@FindBy(xpath="//label[@class='oxd-label oxd-input-field-required'][3]")
	private WebElement password;
	
	@FindBy(className="oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space")
	private WebElement save;
	
	
	public PIMPom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement firstname()
	{
		return first_name;
	}
	public WebElement middlename()
	{
		return middle_name;
	}
	public WebElement lastname()
	{
		return last_name;
	}
	public WebElement empid()
	{
		return emp_id;
	}
	public WebElement logindetails()
	{
		return login_details;
	}
	public WebElement username()
	{
		return user_name;
	}
	public WebElement status()
	{
		return status;
	}
	public WebElement password()
	{
		return password;
	}
	public WebElement save()
	{
		return save;
	}
	
}

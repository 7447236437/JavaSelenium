package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LeavePom
{
	@FindBy(xpath="//a[@class='oxd-main-menu-item active']")
	private WebElement leave;
	
	@FindBy(xpath = "//label[text()='From Date']")
	private WebElement from_date;
	
	
	@FindBy(xpath="//div[@class='oxd-input-group__label-wrapper'][5]")
	private WebElement to_date;
	
	@FindBy(xpath="//label[@class='oxd-label oxd-input-field-required']")
	private WebElement status;
	
	@FindBy(xpath="//label[text()='Leave Type']")
	private WebElement leave_type;
	
	
	@FindBy(xpath = "//label[text()='Employee Name']")
	private WebElement emp_name;
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement unit;
	
	@FindBy(xpath="//p[@class='oxd-text oxd-text--p orangehrm-leave-filter-text']")
	private WebElement past_emp;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement search;
	
	
	public LeavePom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement leave()
	{
		return leave;
	}
	public WebElement fromdate()
	{
		return from_date;
	}
	public WebElement todate()
	{
		return to_date;
	}
	public WebElement empname()
	{
		return emp_name;
	}
	public WebElement unit()
	{
		return unit;
	}
	public WebElement pastemp()
	{
		return past_emp;
	}
	public WebElement search()
	{
		return search;
	}
	
}




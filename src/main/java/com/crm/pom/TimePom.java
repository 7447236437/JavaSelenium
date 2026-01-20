package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TimePom
{
	
	@FindBy(xpath = "//a[@class='oxd-main-menu-item active']")
	private WebElement time;
	
	
	@FindBy(xpath="//div[@class='oxd-input-group__label-wrapper']")
	private WebElement emp_name;
	
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement timesheet;
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement submit;
	
	
	@FindBy(xpath = "//div[@class='oxd-input-group__label-wrapper'][2]")
	private WebElement comment;
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--success orangehrm-left-space']")
	private WebElement approve;
	
	public TimePom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement time()
	{
		return time;
	}
	public WebElement empname()
	{
		return emp_name;
	}
	public WebElement timesheet()
	{
		return timesheet;
	}
	public WebElement submit()
	{
		return submit;
	}
	public WebElement comment()
	{
		return comment;
	}
	public WebElement approve()
	{
		return approve;
	}
	
	
}







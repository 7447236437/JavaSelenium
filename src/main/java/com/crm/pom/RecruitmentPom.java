package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class RecruitmentPom 
{
	@FindBy(xpath = "//a[@class='oxd-main-menu-item active']")
	private WebElement recruitment;
	
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary']")
	private WebElement add_plus;
	
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement full_name;
	
	@FindBy(xpath="//input[@name='firstName']")
	private WebElement first_name;
	
	
	@FindBy(xpath = "//input[@class='oxd-input oxd-input--active orangehrm-middlename']")
	private WebElement middle_name;
	
	@FindBy(xpath="//input[@class='oxd-input oxd-input--active orangehrm-lastname']")
	private WebElement last_name;
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement vacancy;
	
	@FindBy(className="oxd-input-group__label-wrapper")
	private WebElement email;
	
	@FindBy(xpath="//label[text()='Contact Number']")
	private WebElement contact_number;
	
	@FindBy(xpath="//div[@class='oxd-file-div oxd-file-div--active']")
	private WebElement resume;
	
	@FindBy(xpath="//label[text()='Date of Application']")
	private WebElement date_application;
	
	@FindBy(xpath="//label[text()='Notes']")
	private WebElement notes;
	
	@FindBy(className="oxd-input-group oxd-input-field-bottom-space")
	private WebElement consent ;
	
	@FindBy(xpath="//button[@class='oxd-button oxd-button--medium oxd-button--secondary orangehrm-left-space']")
	private WebElement save;
	
	public RecruitmentPom (WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement recruitment()
	{
		return recruitment;
	}
	public WebElement addplus()
	{
		return add_plus;
	}
	public WebElement fullname()
	{
		return full_name;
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
	public WebElement vacancy()
	{
		return vacancy;
	}
	public WebElement email()
	{
		return email;
	}
	public WebElement contactnumber()
	{
		return contact_number;
	}
	public WebElement resume()
	{
		return resume;
	}
	public WebElement dateapplication()
	{
		return date_application;
	}
	public WebElement notes()
	{
		return notes;
	}
	public WebElement consent()
	{
		return consent;
	}
	public WebElement save()
	{
		return save;
	}
}






package com.crm.pom;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class DashboardPom
{
	@FindBy(className="oxd-main-menu-item active")
	private WebElement dashboard;
	
	@FindBy(xpath = "//p[text()='Time at Work']")
	private WebElement time_work;
	
	@FindBy(xpath = "//p[text()='My Actions']")
	private WebElement actions;
	
	@FindBy(xpath = "//p[text()='Quick Launch']")
	private WebElement luanch;
	
	@FindBy(xpath = "//p[text()='Buzz Latest Posts']")
	private WebElement postes;
	
	
	@FindBy(xpath = "/p[text()='Employees on Leave Today']")
	private WebElement leave;
	
	@FindBy(className="oxd-text oxd-text--p")
	private WebElement distribution;
	
	@FindBy(className="className=oxd-text oxd-text--p")
	private WebElement location;
	
	
	
	public DashboardPom(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	public WebElement dashboard()
	{
		return dashboard;
	}
	public WebElement timework()
	{
		return time_work;
	}
	public WebElement actions()
	{
		return actions;
	}
	public WebElement luanch()
	{
		return luanch;
	}
	public WebElement postes()
	{
		return postes;
	}
	public WebElement leave()
	{
		return leave;
	}
	public WebElement distribution()
	{
		return distribution;
	}
	public WebElement location()
	{
		return location;
	}
	

}

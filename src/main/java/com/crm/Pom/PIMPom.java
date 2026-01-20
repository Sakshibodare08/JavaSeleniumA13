package com.crm.Pom;

import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class PIMPom {

	@FindBy(xpath = "//div[@class='orangehrm-header-container']")
	 private WebElement addEmpBtn;
	
	@FindBy(xpath = "//input[@name='firstName']")
	 private WebElement EmpFirstName;
	
	@FindBy(xpath = "//input[@name='middleName']")
	 private WebElement EmpMiddleName;
	
	@FindBy(xpath = "//input[@name='lastName']")
	 private WebElement EmpLastName;
	
	@FindBy(xpath = "(//input[@class='oxd-input oxd-input--active'])[2]")
	 private WebElement EmpId;
	
	 @FindBy(xpath = "//button[@type='submit']")
	    private WebElement saveBtn;

	   
	    public WebElement addEmployeeBtn() { 
	    	return addEmpBtn; 
	    	}
	    public WebElement firstName() { 
	    	return EmpFirstName; 
	    	}
	    public WebElement middleName() {
	    	return EmpMiddleName; 
	    	}
	    public WebElement lastName() {
	    	return EmpLastName;
	    	}
	    public WebElement saveBtn() {
	    	return saveBtn; 
	    	}
	}
	


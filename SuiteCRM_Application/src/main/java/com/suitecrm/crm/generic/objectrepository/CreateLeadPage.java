package com.suitecrm.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;


public class CreateLeadPage {



	public WebDriver driver;
	public CreateLeadPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//a[.='Sales']")
	private WebElement sales;

	@FindBy(xpath = "//a[.='Sales']/parent::span/descendant::li/a[.='Leads']")
	private WebElement lead;

	@FindBy(xpath = "//div[.='Create Lead']")
	private WebElement createlead;

	@FindBy(id = "first_name")
	private WebElement firstname;

	@FindBy(id = "last_name")
	private WebElement lastname;

	@FindBy(id = "Leads0emailAddress0")
	private WebElement emailbox;

	@FindBy(xpath = "//input[@title='Save']")
	private WebElement savebutton;

	@FindBy(xpath = "//input[@title='Save']")
	private WebElement cnfsave;


	public WebElement getSales() {
		return sales;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getEmailbox() {
		return emailbox;
	}

	public WebElement getSavebutton() {
		return savebutton;
	}

	public WebElement getLead() {
		return lead;
	}

	public WebElement getCreatelead() {
		return createlead;
	}

	public WebElement getCnfsave() {
		return cnfsave;
	}
	ExcelUtility eLib = new ExcelUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	JavaUtility jLib = new JavaUtility();
	public String LASTNAME;
	public String FIRSTNAME;
	public void createLead() throws Throwable {
		sales.click();
		lead.click();
		createlead.click();

		FIRSTNAME = eLib.getDataFromExcelFile("CreateLead",1,1);
		firstname.sendKeys(FIRSTNAME);
		String GetLastName = eLib.getDataFromExcelFile("CreateLead",1,2);

		LASTNAME = GetLastName+jLib.getRandomNumber();

	    lastname.sendKeys(LASTNAME);
		String EMAIL = eLib.getDataFromExcelFile("CreateLead",1,3);
		emailbox.sendKeys(EMAIL);
		wLib.javaScriptClick(driver, savebutton);
	    cnfsave.click();
//-------------------------------------------------


	}
}

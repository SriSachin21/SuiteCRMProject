package com.suitecrm.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class LeadConAccToOpportunityPage {
	public String verify;
	public WebDriver driver;
	public LeadConAccToOpportunityPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id = "grouptab_0")
	private WebElement salse;

	@FindBy(id = "moduleTab_6_Contacts")
	private WebElement contact;

	@FindBy(id = "first_name")
	private WebElement contactfirstname;

	@FindBy(id = "last_name")
	private WebElement contactlastname;

	@FindBy(id ="phone_work")
	private WebElement contactphnnum;

	@FindBy(id = "title")
	private WebElement jobtitle;

	@FindBy(id = "Contacts0emailAddress0")
	private WebElement email;

	@FindBy(xpath = "//input[@class='button primary']")
	private WebElement contactsavebtn;

	@FindBy(xpath = "//div[.='Create Contact']")
	private WebElement createcontact;

	@FindBy(id = "moduleTab_6_Opportunities")
	private WebElement opportunity;

	@FindBy(xpath = "//div[.='Create Opportunity']")
	private WebElement createopportunity;

	@FindBy(id="name")
	private WebElement opportunityname;

	@FindBy(id = "amount")
	private WebElement oppoamount;

	@FindBy(id = "date_closed")
	private WebElement closedate;

	@FindBy(id = "SAVE")
	private WebElement saveopportunity;

	public WebElement getSalse() {
		return salse;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getContactfirstname() {
		return contactfirstname;
	}

	public WebElement getContactlastname() {
		return contactlastname;
	}

	public WebElement getContactphnnum() {
		return contactphnnum;
	}

	public WebElement getJobtitle() {
		return jobtitle;
	}

	public WebElement getEmail() {
		return email;
	}


	public WebElement getCreatecontact() {
		return createcontact;
	}

	public WebElement getClosedate() {
		return closedate;
	}

	public WebElement getSavebtn() {
		return contactsavebtn;
	}


	public WebElement getOpportunity() {
		return opportunity;
	}

	public WebElement getCreateopportunity() {
		return createopportunity;
	}

	public WebElement getOpportunityname() {
		return opportunityname;
	}

	public WebElement getOppoamount() {
		return oppoamount;
	}

	public WebElement getClosedata() {
		return closedate;
	}

	public WebElement getSaveopportunity() {
		return saveopportunity;
	}
	ExcelUtility eLib = new ExcelUtility();
	JavaUtility jLib = new JavaUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	public void accountToOpportunity() throws Throwable {
		CreateLeadPage clp = new CreateLeadPage(driver);
		//CreateContactPage ccp = new CreateContactPage(driver);
		CreateAccountPage cap = new CreateAccountPage(driver);
		verify="6DEntertainment";

		clp.createLead();
		salse.click();
		contact.click();
		createcontact.click();
		contactfirstname.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 1));
		contactlastname.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 2)+jLib.getRandomNumber());
		contactphnnum.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 3));
		jobtitle.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1,4)+jLib.getRandomNumber());
		email.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1,5)+jLib.getRandomNumber());

		wLib.mouseHover(driver, contactsavebtn);
		contactsavebtn.click();

		cap.createAccount();

		salse.click();
		opportunity.click();
		createopportunity.click();
		opportunityname.sendKeys(eLib.getDataFromExcelFile("CreateOpportunity", 1, 1));
		oppoamount.sendKeys(eLib.getDataFromExcelFile("CreateOpportunity", 1, 2));
		closedate.sendKeys(jLib.getRequiredDate(10));
		wLib.eleToBeClickable(driver, closedate);
		closedate.click();
		wLib.mouseHover(driver, saveopportunity);
		saveopportunity.click();


	}
}

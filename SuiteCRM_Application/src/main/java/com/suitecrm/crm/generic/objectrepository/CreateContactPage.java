package com.suitecrm.crm.generic.objectrepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class CreateContactPage {
	public WebDriver driver;
	public CreateContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
	@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-contacts subpanel-icon']")
	private WebElement contact;

	@FindBy(id = "accounts_contacts_create_button")
	private WebElement createcontact;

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

	@FindBy(id = "Contacts_subpanel_save_button")
	private WebElement savebtn;

	public WebElement getContact() {
		return contact;
	}

	public WebElement getCreatecontact() {
		return createcontact;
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

	public WebElement getSavebtn() {
		return savebtn;
	}
	ExcelUtility eLib = new ExcelUtility();
	JavaUtility jLib = new JavaUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	public void createContact() throws EncryptedDocumentException, IOException, InterruptedException {

		contact.click();
		createcontact.click();
		contactfirstname.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 1));
		contactlastname.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 2)+jLib.getRandomNumber());
		contactphnnum.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 3));
		jobtitle.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1,4)+jLib.getRandomNumber());
		email.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1,5)+jLib.getRandomNumber());
		wLib.eleToBeClickable(driver, savebtn);
		wLib.visibilityOfElement(driver, savebtn);
		savebtn.click();
	}

}

package com.suitecrm.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
public class AccountToLinkContactPage {//integration 3
	public String accName ;
	public WebDriver driver;
	public AccountToLinkContactPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}


	@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-contacts subpanel-icon']")
	private WebElement contact;

	@FindBy(id = "accounts_contacts_create_button")
	private WebElement createcontact;

	@FindBy(id = "first_name")
	private WebElement firstname;

	@FindBy(id = "last_name")
	private WebElement lastname;

	@FindBy(id = "phone_work")
	private WebElement phnnumber;

	@FindBy(xpath = "//input[@title='Save']")
	private WebElement savebtn;

//	@FindBy(id = "//div[@class='col-xs-12 col-sm-8 detail-view-field inlineEdit' and @field='last_name']")
//	private WebElement firstname1;
//
//	@FindBy(id = "//div[@class='col-xs-12 col-sm-8 detail-view-field inlineEdit' and @field='last_name']")
//	private WebElement lastname1;

//	@FindBy(xpath = "//div[.='View Accounts']")
//	private WebElement viewaccount;
//
//	@FindBy(xpath = "//a[contains(text(),'6DEntertainment')]")
//	private WebElement openaccount;
//
//	@FindBy(id = "tab-actions")
//	private WebElement clickacction;
//
//	@FindBy(id = "delete_button")
//	private WebElement deletebtn;
//
//	@FindBy(id = "grouptab_0")
//	private WebElement sales;
//
//	@FindBy(id = "moduleTab_6_Contacts")
//	private WebElement contact1;

	public WebElement getContact() {
		return contact;
	}

	public WebElement getCreatecontact() {
		return createcontact;
	}

	public WebElement getFirstname() {
		return firstname;
	}

	public WebElement getLastname() {
		return lastname;
	}

	public WebElement getPhnnumber() {
		return phnnumber;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

//	public WebElement getFirstname1() {
//		return firstname1;
//	}
//
//	public WebElement getLastname1() {
//		return lastname1;
//	}
//
//	public WebElement getViewaccount() {
//		return viewaccount;
//	}
//
//	public WebElement getClickacction() {
//		return clickacction;
//	}
//
//	public WebElement getDeletebtn() {
//		return deletebtn;
//	}
//
//	public WebElement getOpenaccount() {
//		return openaccount;
//	}
//
//	public WebElement getSales() {
//		return sales;
//	}
//
//	public WebElement getContact1() {
//		return contact1;
//	}
//
	public void createAccAndContact() throws Throwable {
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		CreateAccountPage cap = new CreateAccountPage(driver);
		cap.createAccount();
		accName = cap.getAccountname().getText();
		//System.out.println(accName);

		contact.click();
		createcontact.click();
		firstname.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1, 1));
		lastname.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1,2)+jLib.getRandomNumber());
		phnnumber.sendKeys(eLib.getDataFromExcelFile("CreateContact", 1,3));
		savebtn.click();

//		String str = getFirstname1().getText() ;
//		String str1 =  getLastname1().getText();
//		System.out.println(str);
	//	viewaccount.click();
		//openaccount.click();
//	  	 WebElement openAccount = driver.findElement(By.xpath("//a[contains(text(),'"+accName+"')]"));
//	  	 openAccount.click();
//		clickacction.click();
//		deletebtn.click();
//		wLib.toAcceptAlert(driver);
//
//
	}

}

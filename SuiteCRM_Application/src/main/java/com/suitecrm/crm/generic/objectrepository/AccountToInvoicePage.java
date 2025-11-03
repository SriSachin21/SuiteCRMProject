package com.suitecrm.crm.generic.objectrepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class AccountToInvoicePage {
	public String accountName;
	public WebDriver driver;
	public AccountToInvoicePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-opportunities subpanel-icon']")
	private WebElement opportunity;

	@FindBy(id = "accounts_opportunities_create_button")
	private WebElement createopportunity;

	@FindBy(xpath = "//input[@id='name']")
	private WebElement opponame;

	@FindBy(id = "amount")
	private WebElement oppoamount;

	@FindBy(id = "date_closed")
	private WebElement closedate;

	@FindBy(id = "Opportunities_subpanel_save_button")
	private WebElement opposavebtn;

	@FindBy(xpath = "//span[@class ='suitepicon suitepicon-module-aos-quotes subpanel-icon']")
	private WebElement quote;

	@FindBy(id = "AOS_Quotes_create_button")
	private WebElement createquote;

	@FindBy(id = "name")
	private WebElement quotename;

	@FindBy(id = "opportunity")
	private WebElement linkopportunityname;

	@FindBy(id = "SAVE")
	private WebElement quotesave;

	@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-aos-invoices subpanel-icon']")
	private WebElement invoice;

	@FindBy(id = "AOS_Invoices_create_button")
	private WebElement createinvoice;

	@FindBy(id = "name")
	private WebElement invoicename;

	@FindBy(id = "due_date")
	private WebElement invoiceduedate;

	@FindBy(id = "SAVE")
	private WebElement invoicesave;

	@FindBy(id = "grouptab_5")
	private WebElement all;

	@FindBy(linkText = "Invoices")
	private WebElement clickinvoice;

	@FindBy(xpath = "//table[contains(@class,'list')]/tbody/tr[1]//td[@field='billing_account']")
	private WebElement clickaccount;

	@FindBy(id = "name")
	private WebElement accountname;

	public WebElement getOpportunity() {
		return opportunity;
	}

	public WebElement getCreateopportunity() {
		return createopportunity;
	}

	public WebElement getOpponame() {
		return opponame;
	}

	public WebElement getOppoamount() {
		return oppoamount;
	}

	public WebElement getClosedate() {
		return closedate;
	}

	public WebElement getOpposavebtn() {
		return opposavebtn;
	}

	public WebElement getQuote() {
		return quote;
	}

	public WebElement getCreatequote() {
		return createquote;
	}

	public WebElement getQuotename() {
		return quotename;
	}

	public WebElement getLinkopportunityname() {
		return linkopportunityname;
	}

	public WebElement getQuotesave() {
		return quotesave;
	}

	public WebElement getInvoice() {
		return invoice;
	}

	public WebElement getCreateinvoice() {
		return createinvoice;
	}

	public WebElement getInvoicename() {
		return invoicename;
	}

	public WebElement getInvoiceduedate() {
		return invoiceduedate;
	}

	public WebElement getInvoicesave() {
		return invoicesave;
	}

	public WebElement getAll() {
		return all;
	}

	public WebElement getClickinvoice() {
		return clickinvoice;
	}

	public WebElement getClickaccount() {
		return clickaccount;
	}

	public WebElement getAccountname() {
		return accountname;
	}
	JavaUtility jLib = new JavaUtility();
	ExcelUtility eLib = new ExcelUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	public void accountToInvoice() throws Throwable {

		CreateAccountPage ca = new CreateAccountPage(driver);
		CreateContactPage cc = new CreateContactPage(driver);
		ca.createAccount();
		cc.createContact();

		opportunity.click();
		createopportunity.click();
		wLib.visibilityOfElement(driver, opponame);
		wLib.eleToBeClickable(driver, opponame);
		opponame.sendKeys(eLib.getDataFromExcelFile("CreateOpportunity",1,1));
		oppoamount.sendKeys(eLib.getDataFromExcelFile("CreateOpportunity", 1, 2));
		closedate.sendKeys(jLib.getRequiredDate(10));
		opposavebtn.click();
		quote.click();
		createquote.click();
		quotename.sendKeys(eLib.getDataFromExcelFile("CreateQuote", 1, 1));
		linkopportunityname.click();
		quotesave.click();
		invoice.click();
		createinvoice.click();
		invoicename.sendKeys(eLib.getDataFromExcelFile("CreateInvoice", 1, 1));
		invoiceduedate.sendKeys(jLib.getRequiredDate(10));
		invoicesave.click();
		all.click();
//		Thread.sleep(4000);
		wLib.scrollDown(driver, clickinvoice);
		wLib.click(driver, clickinvoice);
		clickinvoice.click();
		clickaccount.click();
		accountname.getText();

		accountName = eLib.getDataFromExcelFile("CreateAccount", 1, 1);
	}
}

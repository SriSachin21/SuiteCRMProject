package com.suitecrm.crm.generic.objectrepository;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class LeadToInvoicePage {

	public String verify;

	public WebDriver driver;
	public LeadToInvoicePage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}
		@FindBy(id = "grouptab_0")
		private WebElement sales;

		@FindBy(id = "moduleTab_6_Opportunities")
		private WebElement opportunity;

		@FindBy(xpath = "//div[.='View Opportunities']")
		private WebElement viewopportunity;

		@FindBy(xpath = "//table[contains(@class,'list')]/tbody/tr[contains(@class,'oddListRowS1') or contains(@class,'evenListRowS1')][1]//td[@field='name']")
		private WebElement clickopp;


		@FindBy(id = "subpanel_title_opportunity_aos_quotes")
		private WebElement quote;

		@FindBy(id = "AOS_Quotes_create_button")
		private WebElement createquote;

		@FindBy(id = "name")
		private WebElement 	quotetitle;

		@FindBy(id = "addGroup")
		private WebElement addgroup;

		@FindBy(id = "group0name")
		private WebElement groupname;

		@FindBy(id = "SAVE")
		private WebElement savebtn;

		@FindBy(id = "grouptab_5")
		private WebElement all;

		@FindBy(id = "moduleTab_6_Quotes")
		private WebElement nowquote;

		@FindBy(xpath = "//table[contains(@class,'list')]/tbody/tr[1]//td[@field='name']")
		private WebElement openquote;

		@FindBy(xpath = "//div[.='View Quotes']")
		private WebElement viewquote;

		@FindBy(xpath = "//table[contains(@class,'list')]/tbody/tr[1]//td[@field='name']")
		private WebElement openexistingquote;

		@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-aos-invoices subpanel-icon']")
		private WebElement invoice;

		@FindBy(id= "AOS_Invoices_create_button")
		private WebElement createinvoice;

		@FindBy(id = "SAVE")
		private WebElement saveinvoice;

		@FindBy(id = "grouptab_5")
		private WebElement clickall;

		@FindBy(linkText = "Invoices")
		private WebElement clcikinvoice;

		@FindBy(xpath = "//table[contains(@class,'list')]/tbody/tr[1]//td[@field='billing_account']")
		private WebElement clickaccount;

		@FindBy(id = "name")
		private WebElement accname;


		public WebElement getSales() {
			return sales;
		}

		public WebElement getOpportunity() {
			return opportunity;
		}

		public WebElement getViewopportunity() {
			return viewopportunity;
		}

		public WebElement getClickopp() {
			return clickopp;
		}

		public WebElement getQuote() {
			return quote;
		}

		public WebElement getCreatequote() {
			return createquote;
		}

		public WebElement getQuotetitle() {
			return quotetitle;
		}

		public WebElement getAddgroup() {
			return addgroup;
		}

		public WebElement getGroupname() {
			return groupname;
		}

		public WebElement getSavebtn() {
			return savebtn;
		}

		public WebElement getAll() {
			return all;
		}

		public WebElement getNowquote() {
			return nowquote;
		}

		public WebElement getOpenquote() {
			return openquote;
		}

		public WebElement getViewquote() {
			return viewquote;
		}

		public WebElement getOpenexistingquote() {
			return openexistingquote;
		}

		public WebElement getInvoice() {
			return invoice;
		}
		public WebElement getCreateinvoice() {
			return createinvoice;
		}

		public WebElement getSaveinvoice() {
			return saveinvoice;
		}

		public WebElement getClickall() {
			return clickall;
		}

		public WebElement getClcikinvoice() {
			return clcikinvoice;
		}

		public WebElement getClickaccount() {
			return clickaccount;
		}

		public WebElement getAccname() {
			return accname;
		}
		ExcelUtility eLib = new ExcelUtility();
		JavaUtility jLib = new JavaUtility();
		WebDriverUtility wLib  = new WebDriverUtility();
	public void leadToInvoice () throws Throwable{
		LeadToOpportunityPage lto = new LeadToOpportunityPage(driver);
		lto.convertLead();

		sales.click();
		opportunity.click();
		viewopportunity.click();
		clickopp.click();
		quote.click();
		createquote.click();
		quotetitle.sendKeys(eLib.getDataFromExcelFile("CreateQuote", 1, 1));//excel la vanganu
		addgroup.click();
		groupname.sendKeys(eLib.getDataFromExcelFile("CreateQuote", 1, 2));
		
		wLib.mouseHover(driver, savebtn);
		wLib.doubleClick(driver,savebtn);
	
		wLib.mouseHover(driver, all);
		
		nowquote.click();
		wLib.visibilityOfElement(driver,openquote);
		openquote.click();
		viewquote.click();
		openexistingquote.click();
		wLib.eleToBeClickable(driver, quotetitle);
		invoice.click();
		createinvoice.click();
		wLib.mouseHover(driver, saveinvoice);
		saveinvoice.click();
		clickall.click();

		wLib.scrollDown(driver, clcikinvoice);
		wLib.click(driver, clcikinvoice);
		clcikinvoice.click();
		clickaccount.click();
		verify = accname.getText();

	}

}

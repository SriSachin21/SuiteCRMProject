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


public class OpportunityToAccountLinkPage {

	public WebDriver driver;
	public OpportunityToAccountLinkPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(id ="grouptab_0")
	private WebElement salse;

	@FindBy(xpath = "//a[@id='moduleTab_6_Opportunities']")
	private WebElement opportunity;

	@FindBy(xpath = "//div[.='Create Opportunity']")
	private WebElement createopportunity;

	@FindBy(id = "name")
	private WebElement opportunityname;

	@FindBy(id = "amount")
	private WebElement opportunityamt;

	@FindBy(id = "sales_stage")
	private WebElement salesstage;

	@FindBy(id = "account_name")
	private WebElement accountname;

	@FindBy(id = "date_closed")
	private WebElement date;

	@FindBy(xpath = "//input[@title='Save']")
	private WebElement save;

	@FindBy(id = "account_id")
	private WebElement accountid;

	@FindBy(xpath = "//div[@type='name']")
	private WebElement opportunityname2;

	@FindBy(xpath="//span[@id='name']")
	private WebElement accCnfname;

	@FindBy(xpath = "//span[@class='suitepicon suitepicon-module-opportunities subpanel-icon']")
	private WebElement checkOpportunity;

	public WebElement getSalse() {
		return salse;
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

	public WebElement getOpportunityamt() {
		return opportunityamt;
	}

	public WebElement getSalesstage() {
		return salesstage;
	}

	public WebElement getAccountname() {
		return accountname;
	}

	public WebElement getDate() {
		return date;
	}

	public WebElement getSave() {
		return save;
	}

//	public WebElement getCnfsave() {
//		return cnfsave;
//	}

	public WebElement getAccountid() {
		return accountid;
	}

	public WebElement getAccCnfname() {
		return accCnfname;
	}

	public WebElement getCheckOpportunity() {
		return checkOpportunity;
	}

	public WebElement getOpportunityname2() {
		return opportunityname2;
	}

	public void opportunityToAccount() throws EncryptedDocumentException, IOException, InterruptedException {
		ExcelUtility eLib = new ExcelUtility();
		WebDriverUtility wLib = new WebDriverUtility();
		JavaUtility jLib = new JavaUtility();
		salse.click();
		opportunity.click();
		createopportunity.click();
		opportunityname.sendKeys(eLib.getDataFromExcelFile("LinkAccToOppor", 1, 1)+jLib.getRandomNumber());
		opportunityamt.sendKeys(eLib.getDataFromExcelFile("LinkAccToOppor", 1, 2));
		salesstage.click();
		wLib.dropDown(salesstage,3);
		accountname.sendKeys(eLib.getDataFromExcelFile("LinkAccToOppor", 1,3));
		date.sendKeys(jLib.getRequiredDate(1));
		Thread.sleep(1000);
		wLib.javaScriptClick(driver,save);
		//String oppoName = opportunityname2.getText();
		accountid.click();
//		Thread.sleep(8000);
		checkOpportunity.click();
		//String str2 = driver.findElement(By.xpath("//a[.='"+oppoName+"']")).getText();
		//System.out.println(str2+"  hai");

	}

}

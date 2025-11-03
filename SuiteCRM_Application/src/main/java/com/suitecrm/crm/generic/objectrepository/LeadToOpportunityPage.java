package com.suitecrm.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class LeadToOpportunityPage {

	public String check;
	public WebDriver driver;
	public LeadToOpportunityPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//a[.='ACTIONS']")
	private WebElement actions;

	@FindBy(id = "convert_lead_button")
	private WebElement convertleadbtn;

	@FindBy(xpath = "//input[@name='Contactsfirst_name']")
	private WebElement  contact;

	@FindBy(id = "Accountsname")
	private WebElement accname;

	@FindBy(id = "Accountsphone_office")
	private WebElement phnnumber;

	@FindBy(id = "newOpportunities")
	private WebElement createopportunity;

	@FindBy(id = "Opportunitiesname")
	private WebElement opportunityname;

	@FindBy(id = "Opportunitiessales_stage")
	private WebElement salesestage;

	@FindBy(id = "Opportunitiesamount")
	private WebElement opportunityamt;

	@FindBy(id = "Opportunitiesdate_closed")
	private WebElement date;

	@FindBy(id = "SAVE_FOOTER")
	private WebElement savebtn;

	@FindBy(xpath = "//li[contains(., 'Created a new Opportunity')]")
	private WebElement verify;



	public WebElement getAcctoins() {
		return actions;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getConvertleadbtn() {
		return convertleadbtn;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getAccname() {
		return accname;
	}

	public WebElement getPhnnumber() {
		return phnnumber;
	}

	public WebElement getCreateopportunity() {
		return createopportunity;
	}

	public WebElement getOpportunityname() {
		return opportunityname;
	}

	public WebElement getSalesestage() {
		return salesestage;
	}
	public WebElement getDate() {
		return date;
	}
	public WebElement getOpportunityamt() {
		return opportunityamt;
	}

	public WebElement getVerify() {
		return verify;
	}

	public void convertLead() throws Throwable {
		ExcelUtility eLib = new ExcelUtility();
		WebDriverUtility wLib = new WebDriverUtility();
		JavaUtility jLib = new JavaUtility();
		CreateLeadPage clp = new CreateLeadPage(driver);
		clp.createLead();
		actions.click();
		convertleadbtn.click();
		contact.clear();                            //contact ithu
		contact.sendKeys(eLib.getDataFromExcelFile("CreateAccount", 5, 1)+jLib.getRandomNumber());
		accname.sendKeys(eLib.getDataFromExcelFile("CreateAccount", 1,1)+jLib.getRandomNumber());
		phnnumber.sendKeys(eLib.getDataFromExcelFile("CreateAccount", 1,4));
		createopportunity.click();
		opportunityname.sendKeys(eLib.getDataFromExcelFile("CreateOpportunity",1,1));
		wLib.dropDown(salesestage,3);
		date.sendKeys(jLib.getSystemDate());
		opportunityamt.sendKeys(eLib.getDataFromExcelFile("CreateOpportunity", 1, 2));
		savebtn.click();
		//Thread.sleep(4000);
		 check = verify.getText();
		//System.out.println(check);
		//Thread.sleep(4000);


	}
}

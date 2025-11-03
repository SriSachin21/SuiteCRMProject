package com.suitecrm.crm.generic.objectrepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.JavaUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class CreateAccountPage {
	public WebDriver driver;
	public CreateAccountPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//a[.='Sales']")
	private WebElement salse;

	@FindBy(linkText = "Accounts")
	private WebElement clickaccount;

	@FindBy(xpath = "//div[.='Create Account']")
	private  WebElement createaccount;

	@FindBy(id = "name")
	private WebElement accname;

	@FindBy(id = "website")
	private WebElement websitename;

	@FindBy(id = "Accounts0emailAddress0")
	private WebElement emailid;

	@FindBy(id = "SAVE")
	private WebElement savebtn;


	@FindBy(xpath = "//input[@title='Save']")
	private WebElement cnfsave;


	public WebElement getSales() {
		return salse;
	}

	public WebElement getAccount() {
		return clickaccount;
	}

	public WebElement getCreateaccount() {
		return createaccount;
	}

	public WebElement getAccname() {
		return accname;
	}

	public WebElement getWebsitename() {
		return websitename;
	}

	public WebElement getEmailid() {
		return emailid;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCnfsave() {
		return cnfsave;
	}

	@FindBy(xpath="//div[@type='name']")
	private WebElement accountname;

	public WebElement getAccountname() {
		return accountname;
	}

	ExcelUtility eLib = new ExcelUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	JavaUtility jLib = new JavaUtility();
	public void createAccount() throws Throwable {

		salse.click();
		wLib.eleToBeClickable(driver, clickaccount);
		clickaccount.click();
		createaccount.click();
		accname.sendKeys(eLib.getDataFromExcelFile("CreateAccount", 1, 1)+jLib.getRandomNumber());
		websitename.sendKeys(eLib.getDataFromExcelFile("CreateAccount", 1,2));
		emailid.sendKeys(eLib.getDataFromExcelFile("CreateAccount", 1, 3));
		savebtn.click();
//		String accName = accountname.getText();
//		System.out.println(accName);
		//cnfsave.click();
	}

}

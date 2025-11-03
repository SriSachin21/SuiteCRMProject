package com.suitecrm.crm.generic.objectrepository;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;

public class EditLeadPage {

	public WebDriver driver;

	public EditLeadPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
	}

	@FindBy(xpath = "//div[.='View Leads']")
	private WebElement viewlead;

	@FindBy(xpath = "//a[contains(text(),'Sri Sachin N')]/ancestor::td/preceding-sibling::td/a")
	private WebElement edit;

	@FindBy(id = "Leads0emailAddress0")
	private WebElement emailboxedit;


	public WebElement getViewlead() {
		return viewlead;
	}

	public WebElement getEdit() {
		return edit;
	}

	public WebElement getEmailboxedit() {
		return emailboxedit;
	}

	ExcelUtility eLib = new ExcelUtility();
	WebDriverUtility wLib = new WebDriverUtility();
	public void editLead() throws EncryptedDocumentException, IOException, InterruptedException {

		CreateLeadPage cp = new CreateLeadPage(driver);
		//edit
		viewlead.click();
		edit.click();
		String EDITEMAIL = eLib.getDataFromExcelFile("EditLead",1, 3);
		emailboxedit.clear();
		emailboxedit.sendKeys(EDITEMAIL);
		Thread.sleep(4000);
		wLib.javaScriptClick(driver,cp.getSavebutton());

	}

}

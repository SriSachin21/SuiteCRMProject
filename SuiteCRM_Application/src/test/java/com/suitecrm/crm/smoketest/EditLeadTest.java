package com.suitecrm.crm.smoketest;

import org.testng.Assert;
import org.openqa.selenium.By;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.CreateLeadPage;
import com.suitecrm.crm.generic.objectrepository.EditLeadPage;


public class EditLeadTest extends BaseClass{

	@Test(groups = "smoke")
	public void editLead() throws Throwable {
		CreateLeadPage cl = new CreateLeadPage(driver);
		cl.createLead();

		EditLeadPage ep = new EditLeadPage(driver);
		ep.editLead();
		ExcelUtility eLib = new ExcelUtility();
		String ExpectedData = eLib.getDataFromExcelFile("EditLead", 1, 3);
		String ActualResult = driver.findElement(By.xpath("//a[@class='email-link']")).getText();

		Assert.assertTrue(ExpectedData.equalsIgnoreCase(ActualResult));
		Reporter.log("Email Got Updated" ,true);


	}


}

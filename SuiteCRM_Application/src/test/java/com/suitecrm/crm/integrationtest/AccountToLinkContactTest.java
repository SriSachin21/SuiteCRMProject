package com.suitecrm.crm.integrationtest;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.AccountToLinkContactPage;

public class AccountToLinkContactTest extends BaseClass {

	@Test(groups = "Integration")
	public void linkContact() throws Throwable {  //becoz of random number assertion varala

		ExcelUtility eLib = new ExcelUtility();
		AccountToLinkContactPage cal = new AccountToLinkContactPage(driver);
		cal.createAccAndContact();
		//Assertion

		String ExpectedResult = eLib.getDataFromExcelFile("CreateAccount", 1, 1);
		String ActualResult = cal.accName;
		Assert.assertTrue(ActualResult.contains(ExpectedResult));
		Reporter.log("Contact is Created",true);
	}

}

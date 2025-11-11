package com.suitecrm.crm.systemtest;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.LeadToInvoicePage;

public class LeadToInvoiceTest extends BaseClass{
	ExcelUtility eLib = new ExcelUtility();
	@Test(groups = "System")
	public void leadUptoInvoice() throws Throwable {
		LeadToInvoicePage lti = new LeadToInvoicePage(driver);
		lti.leadToInvoice();
		String ExpectedResult = eLib.getDataFromExcelFile("CreateAccount", 1, 1);
		String ActualResult = lti.verify;

		Assert.assertTrue(ActualResult.contains(ExpectedResult));
		Reporter.log("Lead Converted to Invoice",true);
	}


}

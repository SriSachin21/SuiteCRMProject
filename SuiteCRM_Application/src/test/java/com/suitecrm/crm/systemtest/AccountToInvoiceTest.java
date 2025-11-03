package com.suitecrm.crm.systemtest;


import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.objectrepository.AccountToInvoicePage;

public class AccountToInvoiceTest extends BaseClass{

	@Test(groups = "System")
	public void account() throws Throwable {
		AccountToInvoicePage atc = new AccountToInvoicePage(driver);
		atc.accountToInvoice();

		String ExpectedResult = atc.accountName;

		String ActualValue = atc.getAccountname().getText();

		Assert.assertTrue(ActualValue.contains(ExpectedResult));
		Reporter.log("Account to Invoice Linked",true);
	}

}

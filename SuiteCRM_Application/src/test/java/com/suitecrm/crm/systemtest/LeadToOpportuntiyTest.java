package com.suitecrm.crm.systemtest;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.LeadConAccToOpportunityPage;

public class LeadToOpportuntiyTest extends BaseClass {
	ExcelUtility eLib = new ExcelUtility();
	@Test(groups = "System")
	public void leadToOpportunity() throws Throwable {
		LeadConAccToOpportunityPage ato = new LeadConAccToOpportunityPage(driver);
		ato.accountToOpportunity();

		String ExpectedResult = eLib.getDataFromExcelFile("CreateAccount", 1, 1);
		String ActualResult = ato.verify;

		Assert.assertTrue(ActualResult.contains(ExpectedResult));   //ithu chumma potan
		Reporter.log("Lead To Opportunity Linked",true);
	}

}

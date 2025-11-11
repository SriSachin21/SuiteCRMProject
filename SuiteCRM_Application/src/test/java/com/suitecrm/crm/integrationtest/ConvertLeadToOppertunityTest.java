package com.suitecrm.crm.integrationtest;

import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.LeadToOpportunityPage;

public class ConvertLeadToOppertunityTest extends BaseClass{
	ExcelUtility eLib = new ExcelUtility();
	@Test(groups = "Integration")
	public void leadConvertion() throws Throwable {
		LeadToOpportunityPage lp =  new LeadToOpportunityPage(driver);
		lp.convertLead();
		String ExpectedResult = eLib.getDataFromExcelFile("CreateAccount", 7, 1);
		String ActualResult = lp.check;
		Assert.assertTrue(ActualResult.contains(ExpectedResult));
		Reporter.log("Opportunity got Created",true);
	}


}

package com.suitecrm.crm.integrationtest;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.OpportunityToAccountLinkPage;

public class OpportunityTOAccountTest extends BaseClass {
	ExcelUtility eLib = new ExcelUtility();

	@Test(groups = "Integration")
	public void twoAccountLink() throws EncryptedDocumentException, IOException, InterruptedException {

		OpportunityToAccountLinkPage ota = new OpportunityToAccountLinkPage(driver);
		ota.opportunityToAccount();

		String ExpectedResult = eLib.getDataFromExcelFile("LinkAccToOppor", 1, 3);

		String ActualResult = ota.getAccCnfname().getText();
		Assert.assertTrue(ExpectedResult.equalsIgnoreCase(ActualResult));
		Reporter.log("In Opportunity Account Got Linked", true);

		//
//		String oppoName = ota.getOpportunityname2().getText();
//		String ExpectedResult1 = oppoName;
//		System.out.println(oppoName);
//		String str2 = driver.findElement(By.xpath("//a[.='"+oppoName+"']")).getText();
//		System.out.println(str2);
//		String ActualResult1 = str2;
//		Assert.assertTrue(ExpectedResult1.contains(ActualResult1));
//		Reporter.log("In Account Opportunity is linked", true);

	}

}

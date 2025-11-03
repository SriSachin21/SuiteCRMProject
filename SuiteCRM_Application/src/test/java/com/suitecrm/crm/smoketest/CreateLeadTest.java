package com.suitecrm.crm.smoketest;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.objectrepository.CreateLeadPage;

public class CreateLeadTest extends BaseClass {

	@Test(groups = "smoke")
	public void createLead() throws Throwable {
		CreateLeadPage cl = new CreateLeadPage(driver);
		cl.createLead();
		String FIRSTNAME2 = cl.FIRSTNAME;
		String lASTNAME2 = cl.LASTNAME;

		String ExpectedData = FIRSTNAME2 +" "+lASTNAME2;
		String ActualData = driver.findElement(By.xpath("//span[@id='full_name']")).getText();
		Assert.assertTrue(ExpectedData.equalsIgnoreCase(ActualData));
		Reporter.log("Lead Got Create",true);
	}
}


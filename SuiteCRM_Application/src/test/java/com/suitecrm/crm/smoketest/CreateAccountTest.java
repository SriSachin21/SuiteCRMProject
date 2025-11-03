package com.suitecrm.crm.smoketest;


import org.openqa.selenium.By;
import org.testng.Assert;
import org.testng.Reporter;
import org.testng.annotations.Test;

import com.suitecrm.crm.baseutility.BaseClass;
import com.suitecrm.crm.generic.fileutility.ExcelUtility;
import com.suitecrm.crm.generic.objectrepository.CreateAccountPage;

public class CreateAccountTest extends BaseClass {

	@Test(groups = "smoke")
	public void createAccount() throws Throwable {
		CreateAccountPage ca = new CreateAccountPage(driver);
		ca.createAccount();
		ExcelUtility eLib = new ExcelUtility();
		String ExpectedResult = eLib.getDataFromExcelFile("CreateAccount", 1, 1);

		String ActualResult = driver.findElement(By.id("name")).getText();

		Assert.assertTrue(ActualResult.contains(ExpectedResult));
		Reporter.log("Account Got Created" ,true);
	}

}

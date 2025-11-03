package com.suitecrm.crm.baseutility;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;

import com.suitecrm.crm.generic.fileutility.PropertyFile;
import com.suitecrm.crm.generic.objectrepository.LoginPage;
import com.suitecrm.crm.webdriverutility.WebDriverUtility;


public class BaseClass {

	public WebDriver driver = null;

	public PropertyFile pLib = new PropertyFile();
	public WebDriverUtility wLib = new WebDriverUtility();
	
	//ithu cross browser ku
//	@Parameters("browser")
//	@BeforeClass(groups = {"smoke","Integration","System"})
//	public void ConfigBC(String browser) throws IOException {
//		String BROWSER = browser; // pLib.getDataFromPropertyFile("browser");
		
	
		@BeforeClass(groups = {"smoke","Integration","System"})
		public void ConfigBC( ) throws IOException {
		String BROWSER =  pLib.getDataFromPropertyFile("browser");


//		ChromeOptions options = new ChromeOptions();
//		options.addArguments("--disable-save-password-bubble");
//		options.addArguments("--disable-notifications");
//		options.addArguments("--disable-infobars");
//
//		options.setExperimentalOption("prefs", new java.util.HashMap<String, Object>() {{
//		    put("credentials_enable_service", false);
//		    put("profile.password_manager_enabled", false);
//		    put("password_manager_enabled", false);
//		}});
//
		if(BROWSER.equals("chrome")){
			driver = new ChromeDriver();
		}else if(BROWSER.equals("edge")){
			driver = new EdgeDriver();
		}
		String URL = System.getProperty("url", pLib.getDataFromPropertyFile("url"));
		driver.get(URL);
		wLib.maximize(driver);
		wLib.waitForPageLoad(driver);
	}

	@BeforeMethod(groups = {"smoke","Integration","System"})
	public void ConfigBM() throws IOException {

		LoginPage lp = new LoginPage(driver);
		//lp.getLoginbutton().click();
		                 //System.getProperty - ithu ren time value pass pannan use paaniku;
		String USERNAME = System.getProperty("username", pLib.getDataFromPropertyFile("username"));
		String PASSWORD =System.getProperty("password", pLib.getDataFromPropertyFile("password"));
		lp.loginToApp(USERNAME, PASSWORD);

	}
	@AfterMethod(groups = {"smoke","Integration","System"})
	public void configAM() {
		//HomePage hp = new HomePage(driver);
	//	hp.logOut();

	}
	@AfterClass(groups = {"smoke","Integration","System"})
	public void configAC() {
	driver.quit();
	}

}

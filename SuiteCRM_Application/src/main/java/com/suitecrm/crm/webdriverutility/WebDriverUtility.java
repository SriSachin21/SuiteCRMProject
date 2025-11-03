package com.suitecrm.crm.webdriverutility;

import java.time.Duration;
import java.util.Random;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;


public class WebDriverUtility {

	public void maximize(WebDriver driver) {
		driver.manage().window().maximize();
	}

	public void click(WebDriver driver , WebElement element) {
		Actions action = new Actions(driver);
		action.click(element);
	}

	public void waitForPageLoad(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void doubleClick(WebDriver driver , WebElement element) {
		Actions action = new Actions(driver);
		action.doubleClick(element).perform();
	}

	public void visibilityOfElement(WebDriver driver,WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(12));
		wait.until(ExpectedConditions.visibilityOf(ele));
	}
	public void eleToBeClickable(WebDriver driver,WebElement ele) {
		WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(12));
		wait.until(ExpectedConditions.elementToBeClickable(ele));
	}
	public  void javaScriptClick(WebDriver driver ,WebElement element) {
		  ((JavascriptExecutor) driver).executeScript("arguments[0].click();", element);
	}
	public void dropDown(WebElement element,String text) {
		Select select = new Select(element);
		select.selectByVisibleText(text);
	}

	public void toAcceptAlert(WebDriver driver) {
		driver.switchTo().alert().accept();
	}

	public int random() {
		Random r = new Random();
		int random = r.nextInt(1000);
		return random;
	}

	public void mouseHover(WebDriver driver ,WebElement element) {
		Actions action = new Actions(driver);
		action.moveToElement(element).perform();
	}

	public void dropDown(WebElement element,int index) {
		Select select = new Select(element);
		select.selectByIndex(index);
	}

	public void scrollDown(WebDriver driver,WebElement element) {
		Actions action =  new Actions(driver);
		action.scrollToElement(element);
	}



}

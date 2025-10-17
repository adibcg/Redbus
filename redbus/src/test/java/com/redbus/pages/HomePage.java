package com.redbus.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class HomePage extends BasePage {

	ApsrtcPage apsrtcpage;
	@FindBy(xpath="//article[contains(@aria-label,'APSRTC')]")
	WebElement apsrtcButton;
	
	public HomePage(WebDriver driver) {
		super(driver);
	}
	
	public ApsrtcPage clickOnApsrtc() throws InterruptedException {
		tearDown();
		apsrtcButton.click();
		apsrtcpage = new ApsrtcPage(driver);
		return apsrtcpage;
	}
}

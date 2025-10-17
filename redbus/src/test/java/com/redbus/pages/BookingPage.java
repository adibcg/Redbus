package com.redbus.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BookingPage extends BasePage {

	@FindBy(xpath = "//button[text()='Select boarding & dropping points']")
	WebElement selectBoardingButton;

	@FindBy(xpath = "//div[@aria-label='Dropping points']//div[1]")
	WebElement droppoint;

	@FindBy(xpath = "//button[text()='Fill passenger details']")
	WebElement detailsbutton;

	@FindBy(xpath = "//input[@id='0_6']")
	WebElement phone;

	@FindBy(xpath = "//input[@id='0_5']")
	WebElement email;

	@FindBy(xpath = "//input[@id='0_201']")
	WebElement selectStateButton;

	@FindBy(xpath = "//input[@placeholder='Enter your Name']")
	WebElement name;

	@FindBy(xpath = "//input[@placeholder='Enter Age']")
	WebElement age;

	@FindBy(xpath = "//label[text()='Male']")
	WebElement gender;

	@FindBy(id = "insuranceConfirmText")
	WebElement insurance;

	public BookingPage(WebDriver driver) {
		super(driver);
	}

	public void selectSeat() throws InterruptedException {
		tearDown();
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement selectseat = wait.until(ExpectedConditions.elementToBeClickable(By.id("LD4")));
		selectseat.click();

		tearDown();
		selectBoardingButton.click();
	}

	public void selectPoints() throws InterruptedException {
		droppoint.click();
		tearDown();
		detailsbutton.click();
	}

	public void fillValues(String phoneno, String emailId, String stateName, String names, String ages) throws InterruptedException {
		Thread.sleep(1000);
		phone.sendKeys(phoneno);
		email.sendKeys(emailId);
		selectStateButton.click();
		driver.findElement(By.xpath("//div[text()='" + stateName + "']")).click();
		name.sendKeys(names);
		age.sendKeys(ages);
		gender.click();
		insurance.click();
	}
	
	public void finalbutton() {
		driver.findElement(By.xpath("//button[text()='Continue booking']")).click();
	}
}

package com.redbus.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class BusListPage extends BasePage{
	
	BookingPage bookingpage;

	public BusListPage(WebDriver driver) {
		super(driver);
	}

	
	/*
	 * In this i am taking values out from the user, and taking those values into the xpath, 
	 * so the values can be choosen dynamically by the user
	 */
	
	//filterNames: Departure time from source, Single window seater/sleeper
	public void selectFilters(String filterName, String filterValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement filter = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[text()='"+filterName+"']")));
		filter.click();
		
		filter.findElement(By.xpath("//div[contains(@aria-label,'"+filterValue+"')]")).click();
	}
	
	/*
	 * choosing the sorting value dynamically
	 */
	
	//sortValue=Ratings
	public void sortFilter(String sortValue) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement sort = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//div[@role='radio']//div[text()='"+sortValue+"']")));
		sort.click();
	}
	
	/*
	 * clicking after finding the first one of the list of the buses that you see
	 */
	public BookingPage findFirstOfList() {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		WebElement firstBus = wait.until(ExpectedConditions.elementToBeClickable(By.xpath("//ul[@data-autoid='exact']//li[1]")));
		firstBus.click();
		
		bookingpage = new BookingPage(driver);
		return bookingpage;
	}
}

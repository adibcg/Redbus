package com.redbus.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class ApsrtcPage extends BasePage {
	
	BusListPage busListPage;
	
	@FindBy(xpath="//input[@id='txtSource']")
	WebElement fromField;
	
	@FindBy(xpath="//input[@id='txtDestination']")
	WebElement toField;
	
	@FindBy(xpath="//input[@id='txtOnwardCalendar']")
	WebElement dateField;
	
	@FindBy(xpath="//button[@class='D120_search_btn_v2 searchBuses']")
	WebElement searchButton;

	public ApsrtcPage(WebDriver driver) {
		super(driver);
	}
	
	public void sendValuesToApsrtc(String from, String to, String date) throws InterruptedException {
		fromField.sendKeys(from);
		tearDown();
		fromField.sendKeys(Keys.ENTER);
		
		toField.sendKeys(to);
		tearDown();
		fromField.sendKeys(Keys.ENTER);
		
		dateField.sendKeys(date);
	}
	
	public BusListPage clickOnSearchButton() {
		
		searchButton.click();
		
		busListPage = new BusListPage(driver);
		
		return busListPage;
	}
	
	/*
	 * I am taking a whole list of all the elements having the data of the buses
	 * And then finding the element in which i have the required details
	 * Taking the link of the element to book the tickets of the particular path
	 * If the path is found, returning true
	 * Else returning false
	 */
	
	public WebDriver findTheRoute(String path) throws InterruptedException {
		List<WebElement> list = driver.findElements(By.xpath("//div[@class = 'route_details']"));
		
		for(WebElement i: list) {
			if(i.getText().contains(path)) {
				Actions actions = new Actions(driver);
				actions.scrollToElement(i).perform();
				tearDown();
				driver.get(i.findElement(By.tagName("a")).getAttribute("href"));
				return driver;
			}
		}
		return driver;
	}
	
	
	
}

package com.redbus.stepdefinitions.filters;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.redbus.pages.ApsrtcPage;
import com.redbus.pages.BusListPage;
import com.redbus.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FilterstepDef {
	WebDriver driver;
	HomePage homepage;
	ApsrtcPage apsrtcpage;
	BusListPage buslistpage;
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the browser is launched and the user navigates redbus
	 */
	
	@Given("the browser is launched and the user navigates redbus")
	public void the_browser_is_launched_and_the_user_navigates_redbus() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		homepage = new HomePage(driver);
		apsrtcpage = new ApsrtcPage(driver);
		driver = homepage.loadPage("https://www.redbus.in/");
		homepage.clickOnApsrtc();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the user enters {string} as source and {string} as destination and selects {string} as travel date
	 */
	
	@When("the user enters {string} as source and {string} as destination and selects {string} as travel date")
	public void the_user_enters_as_source_and_as_destination_and_selects_as_travel_date(String from, String to, String date) throws InterruptedException {
		apsrtcpage.sendValuesToApsrtc(from, to, date);
	}
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: clicks on Search Buses
	 */
	
	@When("clicks on Search Buses")
	public void clicks_on_search_buses() {
		apsrtcpage.clickOnSearchButton();
	}
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: applies filters as {string} and {string}
	 */
	
	@When("applies filters as {string} and {string}")
	public void applies_filters_as_and(String filter, String value) {
	    buslistpage =new BusListPage(driver);
	    buslistpage.selectFilters(filter, value);
	}
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: sorts the results by {string}
	 */
	
	@When("sorts the results by {string}")
	public void sorts_the_results_by(String sort) {
	    buslistpage.sortFilter(sort);
	}
	
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the user selects the first bus in the list
	 */
	
	@Then("the user selects the first bus in the list")
	public void the_user_selects_the_first_bus_in_the_list() throws InterruptedException {
	    buslistpage.findFirstOfList();
	    
	    buslistpage.tearDown();
	    buslistpage.tearDown();
	    driver.close();
	}




}

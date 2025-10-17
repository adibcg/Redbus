package com.redbus.stepdefinitions.booking;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.redbus.pages.ApsrtcPage;
import com.redbus.pages.BookingPage;
import com.redbus.pages.BusListPage;
import com.redbus.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class BookingStepDef {
	
	WebDriver driver;
	HomePage homepage;
	ApsrtcPage apsrtcpage;
	BusListPage buslistpage;
	BookingPage bookingpage;
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: To launch the bowser
	 */
	
	@Given("the browser is launched and the user navigates to the APSRTC booking website")
	public void the_browser_is_launched_and_the_user_navigates_to_the_apsrtc_booking_website() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		homepage = new HomePage(driver);
		apsrtcpage = new ApsrtcPage(driver);
		buslistpage = new BusListPage(driver);
		driver = homepage.loadPage("https://www.redbus.in/");
		homepage.clickOnApsrtc();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: To enter the details in the page
	 */
	
	@When("the user enters source, destination, and travel date")
	public void the_user_enters_source_destination_and_travel_date() throws InterruptedException {
		apsrtcpage.sendValuesToApsrtc("Anakapalle", "Visakhapatnam", "22-Oct-2025");
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: clicks on Search Buses and clicks on the first bus
	 */
	
	@When("clicks on Search Buses and clicks on the first bus")
	public void clicks_on_search_buses_and_clicks_on_the_first_bus() {
		apsrtcpage.clickOnSearchButton();
		buslistpage.findFirstOfList();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: selects a seat
	 */
	
	@When("selects a seat")
	public void selects_a_seat() throws InterruptedException {
	    bookingpage = new BookingPage(driver);
	    bookingpage.selectSeat();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: selects boarding point, and departure point
	 */
	
	@When("selects boarding point, and departure point")
	public void selects_boarding_point_and_departure_point() throws InterruptedException {
	    bookingpage.selectPoints();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: clicks on Fill Passenger Details
	 */
	
	@When("clicks on Fill Passenger Details")
	public void clicks_on_fill_passenger_details() {
	    System.out.println("hi");
	}
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: fills in passenger details
	 */
	
	@When("fills in passenger details")
	public void fills_in_passenger_details() throws InterruptedException {
	    bookingpage.fillValues("9876543210", "abc@gmail.com", "Andhra Pradesh", "Adi", "22");
	}
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the user clicks on Continue Booking
	 */
	
	@Then("the user clicks on Continue Booking")
	public void the_user_clicks_on() throws InterruptedException {
	    bookingpage.finalbutton();
	    
	    Thread.sleep(5000);
	    driver.close();
	}



}

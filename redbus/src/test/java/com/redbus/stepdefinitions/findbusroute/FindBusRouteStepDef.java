package com.redbus.stepdefinitions.findbusroute;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import com.redbus.pages.ApsrtcPage;
import com.redbus.pages.BusListPage;
import com.redbus.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

public class FindBusRouteStepDef {

	WebDriver driver;
	HomePage homepage;
	ApsrtcPage apsrtcpage;
	BusListPage buslistpage;
	Properties properties;
	
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the browser is launched to redbus
	 */
	
	@Given("the browser is launched to redbus")
	public void the_browser_is_launched_to_redbus() throws InterruptedException {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		homepage = new HomePage(driver);
		apsrtcpage = new ApsrtcPage(driver);
		driver = homepage.loadPage("https://www.redbus.in/");
		
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the user scrolls down to government buses and clicks on APSRTC")
	 */
	
	@When("the user scrolls down to government buses and clicks on APSRTC")
	public void the_user_scrolls_down_to_government_buses_and_clicks_on_apsrtc() throws InterruptedException {
		homepage.clickOnApsrtc();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: extracts all available routes and timings and from there searches for the route {string} from TestNG parameters
	 */

	@When("extracts all available routes and timings and from there searches for the route {string} from TestNG parameters")
	public void extracts_all_available_routes_and_timings_and_from_there_searches_for_the_route_from_test_ng_parameters(String string) throws InterruptedException, IOException {
	    properties = new Properties();
	    FileInputStream fis = new FileInputStream("src/test/resource/properties/busroutes.properties");
		properties.load(fis);
		
		String a = properties.getProperty("route1");
		driver = apsrtcpage.findTheRoute(a);
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the route should be found and logged
	 */

	@Then("the route should be found and logged")
	public void the_route_should_be_found_and_logged() {
	    System.out.println("successfully found");
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the user clicks on Book Now
	 */

	@Then("the user clicks on Book Now")
	public void the_user_clicks_on_book_now() throws InterruptedException {
	    	buslistpage = new BusListPage(driver);
	    	buslistpage.findFirstOfList();
	    	
	    	Thread.sleep(3000);
	    	driver.close();
	}

}

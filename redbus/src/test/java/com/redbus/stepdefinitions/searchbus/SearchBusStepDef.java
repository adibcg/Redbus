package com.redbus.stepdefinitions.searchbus;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;

import org.apache.commons.io.FileUtils;
import org.apache.poi.ss.usermodel.DataFormatter;
import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;

import com.redbus.pages.ApsrtcPage;
import com.redbus.pages.HomePage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import io.github.bonigarcia.wdm.WebDriverManager;

import java.text.SimpleDateFormat;
import java.util.Date;

public class SearchBusStepDef {

	WebDriver driver;
	HomePage homepage;
	ApsrtcPage apsrtcpage;
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the browser is launched and the user navigates to the redbus website
	 */

	@Given("the browser is launched and the user navigates to the redbus website")
	public void the_browser_is_launched_and_the_user_navigates_to_the_redbus_website() {
		WebDriverManager.chromedriver().setup();
		driver = new ChromeDriver();
		homepage = new HomePage(driver);
		apsrtcpage = new ApsrtcPage(driver);
		homepage.loadPage("https://www.redbus.in/");
	}

	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the user scrolls down to government buses and clicks on APSRTC
	 */
	
	@When("the user scrolls down to government buses and clicks on APSRTC")
	public void the_user_scrolls_down_to_government_buses_and_clicks_on_apsrtc() throws InterruptedException {
		homepage.clickOnApsrtc();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: enters source, destination and date from {int} and {int}
	 */
	
	@When("enters source, destination and date from {int} and {int}")
	public void enters_source_destination_and_date_from_and(int int1, int int2)
			throws IOException, InterruptedException {
		FileInputStream fis = new FileInputStream("C:\\Users\\badithya\\eclipse-workspace\\redbus\\src\\test\\resource\\Exceldata\\exel.xlsx");

		XSSFWorkbook wb = new XSSFWorkbook(fis); // excel

		XSSFSheet sheet = wb.getSheetAt(int2);// sheet

		XSSFRow row = sheet.getRow(int1);

		String[] data = new String[3];
		
		DataFormatter formatter = new DataFormatter();
		
		data[0] = formatter.formatCellValue(row.getCell(0));
		data[1] = formatter.formatCellValue(row.getCell(1));
		
		data[2] = formatter.formatCellValue(row.getCell(2));

		apsrtcpage.sendValuesToApsrtc(data[0], data[1], data[2]);

		wb.close();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: clicks on {string}
	 */

	@When("clicks on {string}")
	public void clicks_on(String string) {
		apsrtcpage.clickOnSearchButton();
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: the list of available buses should be displayed
	 */

	@Then("the list of available buses should be displayed")
	public void the_list_of_available_buses_should_be_displayed() throws InterruptedException {
		Thread.sleep(3000);
		if(driver.getTitle().contains("APSRTC")) System.out.println("Succesful");
		else {
			System.out.println("unsuccesful");
		}
	}
	
	/*
	 * Created By: BalaAdithya Pilla
	 * Reviewed By: Ravindher Kotte
	 * Motive: a screenshot is captured
	 */

	@Then("a screenshot is captured")
	public void a_screenshot_is_captured() throws InterruptedException, IOException {
		
		Thread.sleep(2000);
		TakesScreenshot screen = (TakesScreenshot) driver;
		File scr = screen.getScreenshotAs(OutputType.FILE);
		String timestamp = new SimpleDateFormat("yyyyMMdd_HHmmss").format(new Date());
		File dest = new File(
				"C:\\Users\\badithya\\eclipse-workspace\\redbus\\src\\test\\resource\\screenshots\\searchbus"
						+ timestamp + ".png");
		FileUtils.copyFile(scr, dest);

		driver.close();
	}

}

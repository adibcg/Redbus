package com.redbus.runner;

import org.junit.runner.RunWith;
import io.cucumber.junit.Cucumber;
import io.cucumber.junit.CucumberOptions;


@RunWith(Cucumber.class)
@CucumberOptions(features="src/test/resource/Features/FindBusRoute.feature",
glue={"com.redbus.stepdefinitions.findbusroute"},
plugin= {"pretty:target/cucumber-reports/pretty.txt", "json:target/cucumber-reports/cucumber.json",
		"junit:target/cucumber-reports/cucumber.xml", "usage:target/cucumber-reports/usage.json",
		"html:target/cucumber-reports/cucumber-html-report.html",
		"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)

public class FindBusRouteRunner {

}

package com.redbus.runner;

import io.cucumber.junit.CucumberOptions;

@CucumberOptions(
    features = "src/test/resources/features",
    glue = {"stepdefinitions", "hooks"},
    tags = "@filter",
    plugin = {"pretty:target/cucumber-reports/pretty.txt", "json:target/cucumber-reports/cucumber.json",
			"junit:target/cucumber-reports/cucumber.xml", "usage:target/cucumber-reports/usage.json",
			"html:target/cucumber-reports/cucumber-html-report.html",
			"com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"}
)

public class Testng {

	
}

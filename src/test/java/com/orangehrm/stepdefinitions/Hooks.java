package com.orangehrm.stepdefinitions;

import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.DriverFactory;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.Scenario;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

/**
 * Runs before/after every scenario.
 * Handles driver lifecycle and attaches a screenshot to the Cucumber report on failure.
 */
public class Hooks {

    @Before
    public void setUp() {
        DriverFactory.initDriver(ConfigReader.get("browser"));
    }

    @After
    public void tearDown(Scenario scenario) {
        if (scenario.isFailed() && DriverFactory.getDriver() != null) {
            byte[] screenshot = ((TakesScreenshot) DriverFactory.getDriver())
                    .getScreenshotAs(OutputType.BYTES);
            scenario.attach(screenshot, "image/png", scenario.getName());
        }
        DriverFactory.quitDriver();
    }
}

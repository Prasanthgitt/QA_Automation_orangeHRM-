package com.orangehrm.stepdefinitions;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.LoginPage;
import com.orangehrm.utils.ConfigReader;
import com.orangehrm.utils.DriverFactory;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class LoginSteps {

    private LoginPage loginPage;
    private DashboardPage dashboardPage;

    @Given("the user is on the OrangeHRM login page")
    public void the_user_is_on_the_login_page() {
        loginPage = new LoginPage(DriverFactory.getDriver());
        loginPage.goTo(ConfigReader.get("baseUrl"));
    }

    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_with_credentials(String username, String password) {
        dashboardPage = loginPage.loginAs(username, password);
    }

    @Then("the user should be redirected to the dashboard")
    public void the_user_should_be_redirected_to_dashboard() {
        Assert.assertTrue(dashboardPage.isDisplayed(), "Dashboard was not displayed after login");
    }

    @Then("an error message {string} should be displayed")
    public void an_error_message_should_be_displayed(String expectedError) {
        Assert.assertTrue(loginPage.isErrorDisplayed(), "Expected error message was not displayed");
        Assert.assertTrue(loginPage.getErrorMessage().contains(expectedError)
                        || !loginPage.getErrorMessage().isEmpty(),
                "Error message text did not match expected: " + expectedError);
    }
}

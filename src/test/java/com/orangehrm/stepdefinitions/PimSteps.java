package com.orangehrm.stepdefinitions;

import com.orangehrm.pages.DashboardPage;
import com.orangehrm.pages.PimPage;
import com.orangehrm.utils.DriverFactory;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.testng.Assert;

public class PimSteps {

    private PimPage pimPage;

    @When("the user navigates to the PIM module")
    public void the_user_navigates_to_pim() {
        DashboardPage dashboardPage = new DashboardPage(DriverFactory.getDriver());
        pimPage = dashboardPage.goToPim();
    }

    @And("adds a new employee with first name {string} and last name {string}")
    public void adds_a_new_employee(String firstName, String lastName) {
        pimPage.clickAddEmployee().addEmployee(firstName, lastName);
    }

    @Then("the employee record should show the name {string}")
    public void the_employee_record_should_show_the_name(String expectedName) {
        Assert.assertEquals(pimPage.getSavedEmployeeName(), expectedName,
                "Saved employee name did not match expected value");
    }

    @And("searches for an employee named {string}")
    public void searches_for_an_employee_named(String name) {
        pimPage.searchEmployeeByName(name);
    }

    @Then("the employee should appear in the search results")
    public void the_employee_should_appear_in_search_results() {
        Assert.assertTrue(pimPage.isEmployeeFoundInResults(), "Employee was not found in search results");
    }
}

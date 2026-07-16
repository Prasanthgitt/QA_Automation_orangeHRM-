package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class PimPage extends BasePage {

    private final By addEmployeeButton = By.xpath("//button[normalize-space()='Add']");
    private final By firstNameField = By.name("firstName");
    private final By lastNameField = By.name("lastName");
    private final By saveButton = By.xpath("//button[normalize-space()='Save']");
    private final By employeeFullNameHeader = By.cssSelector(".orangehrm-edit-employee-name h6");

    private final By employeeSearchNameInput = By.cssSelector(".oxd-autocomplete-wrapper input");
    private final By searchButton = By.xpath("//button[normalize-space()='Search']");
    private final By employeeTableRows = By.cssSelector(".oxd-table-card");

    public PimPage(WebDriver driver) {
        super(driver);
    }

    public PimPage clickAddEmployee() {
        click(addEmployeeButton);
        return this;
    }

    public PimPage addEmployee(String firstName, String lastName) {
        type(firstNameField, firstName);
        type(lastNameField, lastName);
        click(saveButton);
        return this;
    }

    public String getSavedEmployeeName() {
        return getText(employeeFullNameHeader);
    }

    public PimPage searchEmployeeByName(String fullName) {
        type(employeeSearchNameInput, fullName);
        click(searchButton);
        return this;
    }

    public boolean isEmployeeFoundInResults() {
        return isDisplayed(employeeTableRows);
    }
}

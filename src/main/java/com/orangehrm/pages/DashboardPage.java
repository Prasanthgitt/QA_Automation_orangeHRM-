package com.orangehrm.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class DashboardPage extends BasePage {

    private final By sidebarMenu = By.cssSelector(".oxd-sidepanel");
    private final By pimMenuItem = By.xpath("//span[text()='PIM']");
    private final By userDropdown = By.cssSelector(".oxd-userdropdown-tab");
    private final By logoutLink = By.xpath("//a[text()='Logout']");

    public DashboardPage(WebDriver driver) {
        super(driver);
    }

    public boolean isDisplayed() {
        return isDisplayed(sidebarMenu);
    }

    public PimPage goToPim() {
        click(pimMenuItem);
        return new PimPage(driver);
    }

    public LoginPage logout() {
        click(userDropdown);
        click(logoutLink);
        return new LoginPage(driver);
    }
}

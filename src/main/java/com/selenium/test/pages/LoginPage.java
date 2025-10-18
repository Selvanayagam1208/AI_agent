package com.selenium.test.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class LoginPage extends BasePage {
    // Locators
    private final By usernameField = By.id("username");
    private final By passwordField = By.id("password");
    private final By signInButton = By.id("signInBtn");
    private final By userDropdown = By.cssSelector("select.form-control");
    private final By termsCheckbox = By.id("terms");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void login(String username, String password) {
        type(usernameField, username);
        type(passwordField, password);
        selectUserType("Consultant");
        click(termsCheckbox);
        click(signInButton);
        // Wait for navigation
        wait.until(d -> !d.getCurrentUrl().contains("loginpagePractise"));
    }

    private void selectUserType(String userType) {
        Select dropdown = new Select(findElement(userDropdown));
        dropdown.selectByVisibleText(userType);
    }
}

package com.shopsphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class LoginPage {

    private final WebDriver driver;

    // Login page locators
    private final By emailField =
            By.cssSelector("input[data-qa='login-email']");

    private final By passwordField =
            By.cssSelector("input[data-qa='login-password']");

    private final By loginButton =
            By.cssSelector("button[data-qa='login-button']");

    private final By loginHeading =
            By.xpath("//h2[normalize-space()='Login to your account']");

    private final By loginErrorMessage =
            By.xpath("//form[@action='/login']//p");

    private final By loggedInUser =
            By.xpath("//a[contains(., 'Logged in as')]");

    private final By logoutLink =
            By.cssSelector("a[href='/logout']");

    public LoginPage() {
        this.driver = DriverFactory.getDriver();
    }

    // Open login page
    public void open() {

        driver.get(
                ConfigManager.getProperty("base.url") + "/login"
        );

        WaitUtils.waitForVisibility(loginHeading);
        WaitUtils.waitForVisibility(emailField);
    }

    // Enter email address
    public void enterEmail(String email) {

        WebElement emailElement =
                WaitUtils.waitForVisibility(emailField);

        emailElement.clear();
        emailElement.sendKeys(email);
    }

    // Enter password
    public void enterPassword(String password) {

        WebElement passwordElement =
                WaitUtils.waitForVisibility(passwordField);

        passwordElement.clear();
        passwordElement.sendKeys(password);
    }

    // Click login button
    public void clickLogin() {

        WaitUtils.waitForClickability(loginButton).click();
    }

    // Perform login
    public void login(String email, String password) {

        enterEmail(email);
        enterPassword(password);
        clickLogin();
    }

    // Get login error message
    public String getLoginErrorMessage() {

        return WaitUtils.waitForVisibility(loginErrorMessage)
                .getText()
                .trim();
    }

    // Verify login heading is displayed
    public boolean isLoginPageDisplayed() {

        return WaitUtils.waitForVisibility(loginHeading)
                .isDisplayed();
    }

    // Verify successful login indicator
    public boolean isLoggedIn() {

        return WaitUtils.waitForVisibility(loggedInUser)
                .isDisplayed();
    }

    // Verify logout link is displayed
    public boolean isLogoutLinkDisplayed() {

        return WaitUtils.waitForVisibility(logoutLink)
                .isDisplayed();
    }

    // Get current page URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

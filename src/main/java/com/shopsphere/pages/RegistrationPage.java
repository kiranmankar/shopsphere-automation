
package com.shopsphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.Select;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class RegistrationPage {

    private final WebDriver driver;

    // Signup form locators
    private final By signupName =
            By.cssSelector("input[data-qa='signup-name']");

    private final By signupEmail =
            By.cssSelector("input[data-qa='signup-email']");

    private final By signupButton =
            By.cssSelector("button[data-qa='signup-button']");

    private final By signupHeading =
            By.xpath("//h2[normalize-space()='New User Signup!']");

    // Account information locators
    private final By accountInformationHeading =
            By.xpath("//b[normalize-space()='Enter Account Information']");

    private final By titleMr = By.id("id_gender1");
    private final By titleMrs = By.id("id_gender2");

    private final By passwordField = By.id("password");
    private final By dayDropdown = By.id("days");
    private final By monthDropdown = By.id("months");
    private final By yearDropdown = By.id("years");

    private final By newsletterCheckbox = By.id("newsletter");
    private final By offersCheckbox = By.id("optin");

    // Address information locators
    private final By firstNameField = By.id("first_name");
    private final By lastNameField = By.id("last_name");
    private final By companyField = By.id("company");
    private final By addressField = By.id("address1");
    private final By address2Field = By.id("address2");
    private final By countryDropdown = By.id("country");
    private final By stateField = By.id("state");
    private final By cityField = By.id("city");
    private final By zipcodeField = By.id("zipcode");
    private final By mobileNumberField = By.id("mobile_number");

    private final By createAccountButton =
            By.cssSelector("button[data-qa='create-account']");

    private final By accountCreatedHeading =
            By.xpath("//b[normalize-space()='Account Created!']");

    private final By continueButton =
            By.cssSelector("a[data-qa='continue-button']");

    private final By accountExistsMessage =
            By.xpath("//form[@action='/signup']//p");

    public RegistrationPage() {
        this.driver = DriverFactory.getDriver();
    }

    // Open registration page
    public void open() {

        driver.get(
                ConfigManager.getProperty("base.url") + "/login"
        );

        WaitUtils.waitForVisibility(signupHeading);
        WaitUtils.waitForVisibility(signupName);
    }

    // Enter initial signup details
    public void enterSignupDetails(String name, String email) {

        WebElement nameElement =
                WaitUtils.waitForVisibility(signupName);

        nameElement.clear();
        nameElement.sendKeys(name);

        WebElement emailElement =
                WaitUtils.waitForVisibility(signupEmail);

        emailElement.clear();
        emailElement.sendKeys(email);
    }

    // Click signup button
    public void clickSignup() {
        WaitUtils.waitForClickability(signupButton).click();
    }

    // Submit initial signup form
    public void signup(String name, String email) {
        enterSignupDetails(name, email);
        clickSignup();
    }

    // Select account title
    public void selectTitle(String title) {

        if ("Mr".equalsIgnoreCase(title)) {
            WaitUtils.waitForClickability(titleMr).click();

        } else if ("Mrs".equalsIgnoreCase(title)) {
            WaitUtils.waitForClickability(titleMrs).click();

        } else {
            throw new IllegalArgumentException(
                    "Unsupported title: " + title
            );
        }
    }

    // Enter password
    public void enterPassword(String password) {

        WebElement element =
                WaitUtils.waitForVisibility(passwordField);

        element.clear();
        element.sendKeys(password);
    }

    // Select date of birth
    public void selectDateOfBirth(
            String day, String month, String year) {

        new Select(
                WaitUtils.waitForVisibility(dayDropdown)
        ).selectByValue(day);

        new Select(
                WaitUtils.waitForVisibility(monthDropdown)
        ).selectByValue(month);

        new Select(
                WaitUtils.waitForVisibility(yearDropdown)
        ).selectByValue(year);
    }

    // Subscribe to newsletter
    public void subscribeToNewsletter() {

        WebElement checkbox =
                WaitUtils.waitForVisibility(newsletterCheckbox);

        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    // Opt in for special offers
    public void optInForSpecialOffers() {

        WebElement checkbox =
                WaitUtils.waitForVisibility(offersCheckbox);

        if (!checkbox.isSelected()) {
            checkbox.click();
        }
    }

    // Enter address details
    public void enterAddressDetails(
            String firstName,
            String lastName,
            String company,
            String address,
            String address2,
            String country,
            String state,
            String city,
            String zipcode,
            String mobileNumber) {

        enterText(firstNameField, firstName);
        enterText(lastNameField, lastName);
        enterText(companyField, company);
        enterText(addressField, address);
        enterText(address2Field, address2);

        new Select(
                WaitUtils.waitForVisibility(countryDropdown)
        ).selectByVisibleText(country);

        enterText(stateField, state);
        enterText(cityField, city);
        enterText(zipcodeField, zipcode);
        enterText(mobileNumberField, mobileNumber);
    }

    // Reusable text entry method
    private void enterText(By locator, String value) {

        WebElement element =
                WaitUtils.waitForVisibility(locator);

        element.clear();
        element.sendKeys(value);
    }

    // Create account
    public void createAccount() {
        WaitUtils.waitForClickability(createAccountButton).click();
    }

    // Verify account information page
    public boolean isAccountInformationDisplayed() {

        return WaitUtils
                .waitForVisibility(accountInformationHeading)
                .isDisplayed();
    }

    // Verify successful account creation
    public boolean isAccountCreated() {

        return WaitUtils
                .waitForVisibility(accountCreatedHeading)
                .isDisplayed();
    }

    // Continue after registration
    public void continueAfterRegistration() {
        WaitUtils.waitForClickability(continueButton).click();
    }

    // Get duplicate account error
    public String getAccountExistsMessage() {

        return WaitUtils.waitForVisibility(accountExistsMessage)
                .getText()
                .trim();
    }

    // Get current page URL
    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}


package com.shopsphere.tests.authentication;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.base.BaseTest;
import com.shopsphere.pages.RegistrationPage;

public class RegistrationTest extends BaseTest {

    @Test
    public void verifySuccessfulUserRegistration() {

        RegistrationPage registrationPage =
                new RegistrationPage();

        // Generate a unique email for every execution
        String email = "shopsphere"
                + System.currentTimeMillis()
                + "@gmail.com";

        // Open registration page
        registrationPage.open();

        // Submit initial signup details
        registrationPage.signup(
                "ShopSphere Test",
                email
        );

        // Verify account information page
        Assert.assertTrue(
                registrationPage.isAccountInformationDisplayed(),
                "Account information page was not displayed."
        );

        // Select account title
        registrationPage.selectTitle("Mr");

        // Enter password
        registrationPage.enterPassword("ShopSphere@123");

        // Select date of birth
        registrationPage.selectDateOfBirth(
                "10",
                "5",
                "1995"
        );

        // Select optional subscriptions
        registrationPage.subscribeToNewsletter();
        registrationPage.optInForSpecialOffers();

        // Enter address information
        registrationPage.enterAddressDetails(
                "ShopSphere",
                "Automation",
                "ShopSphere Technologies",
                "123 Test Street",
                "Automation Avenue",
                "India",
                "Maharashtra",
                "Pune",
                "411001",
                "9876543210"
        );

        // Create account
        registrationPage.createAccount();

        // Verify successful account creation
        Assert.assertTrue(
                registrationPage.isAccountCreated(),
                "Account creation was unsuccessful."
        );

        // Continue after registration
        registrationPage.continueAfterRegistration();

        Assert.assertTrue(
                registrationPage.getCurrentUrl()
                        .contains("automationexercise.com"),
                "User was not redirected to the application homepage."
        );
    }
}

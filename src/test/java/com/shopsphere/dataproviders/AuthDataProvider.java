
package com.shopsphere.dataproviders;

import org.testng.annotations.DataProvider;

public class AuthDataProvider {

    @DataProvider(name = "invalidLoginData")
    public static Object[][] invalidLoginData() {

        return new Object[][] {

            // Invalid email and invalid password
            {
                "invalid_user@shopsphere.com",
                "WrongPassword123"
            },

            // Valid email format with incorrect password
            {
                "testuser@shopsphere.com",
                "IncorrectPassword456"
            },

            // Non-existent email with a password
            {
                "nonexistent@shopsphere.com",
                "Password789"
            }

        };
    }

    @DataProvider(name = "invalidRegistrationData")
    public static Object[][] invalidRegistrationData() {

        return new Object[][] {

            {
                "",
                "invalid_email@shopsphere.com"
            },

            {
                "Test User",
                "invalid-email"
            }

        };
    }
}

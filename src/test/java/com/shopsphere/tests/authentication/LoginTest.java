
package com.shopsphere.tests.authentication;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.base.BaseTest;
import com.shopsphere.dataproviders.AuthDataProvider;
import com.shopsphere.pages.LoginPage;

public class LoginTest extends BaseTest {

    @Test(
        dataProvider = "invalidLoginData",
        dataProviderClass = AuthDataProvider.class
    )
    public void verifyLoginWithInvalidCredentials(
            String email, String password) {

        LoginPage loginPage = new LoginPage();

        // Open login page
        loginPage.open();

        // Submit invalid credentials
        loginPage.login(email, password);

        // Verify application displays an error
        String errorMessage =
                loginPage.getLoginErrorMessage();

        Assert.assertTrue(
                errorMessage.toLowerCase()
                        .contains("incorrect"),
                "Expected invalid login error, but received: "
                        + errorMessage
        );
    }
}


package com.shopsphere.tests.smoke;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.base.BaseTest;
import com.shopsphere.pages.HomePage;

public class HomePageTest extends BaseTest {

    @Test
    public void verifyHomePageLoadsSuccessfully() {

        HomePage homePage = new HomePage();

        homePage.open();

        Assert.assertTrue(
                homePage.isHomePageLoaded(),
                "Home page did not load successfully."
        );

        Assert.assertTrue(
                homePage.getPageTitle().contains("Automation Exercise"),
                "Unexpected home page title: "
                        + homePage.getPageTitle()
        );

        Assert.assertTrue(
                homePage.getCurrentUrl().contains("automationexercise.com"),
                "Unexpected application URL: "
                        + homePage.getCurrentUrl()
        );
    }
}

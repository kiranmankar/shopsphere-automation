
package com.shopsphere.tests.configuration;

import org.testng.Assert;
import org.testng.annotations.Test;

import org.openqa.selenium.WebDriver;

import com.shopsphere.driver.DriverFactory;
import com.shopsphere.config.ConfigManager;

public class DriverFactoryTest {

    @Test
    public void verifyBrowserInitialization() {

        try {

            DriverFactory.initDriver();

            WebDriver driver = DriverFactory.getDriver();

            Assert.assertNotNull(
                    driver,
                    "WebDriver initialization failed");

            driver.get(ConfigManager.getProperty("base.url"));

            Assert.assertTrue(
                    driver.getCurrentUrl()
                          .contains("automationexercise.com"),
                    "Application URL verification failed");

        } finally {

            DriverFactory.quitDriver();
        }
    }
}

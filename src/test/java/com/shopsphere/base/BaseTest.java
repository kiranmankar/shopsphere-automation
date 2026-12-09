
package com.shopsphere.base;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Listeners;

import com.shopsphere.driver.DriverFactory;
import com.shopsphere.listeners.TestListener;

@Listeners(TestListener.class)
public class BaseTest {

    private static final Logger logger =
            LogManager.getLogger(BaseTest.class);

    @BeforeMethod(alwaysRun = true)
    public void setUp() {

        logger.info("Starting test execution");

        DriverFactory.initDriver();
    }

    @AfterMethod(alwaysRun = true)
    public void tearDown() {

        logger.info("Ending test execution");

        DriverFactory.quitDriver();
    }
}


package com.shopsphere.pages;

import org.openqa.selenium.WebDriver;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class HomePage {

    private final WebDriver driver;

    public HomePage() {
        this.driver = DriverFactory.getDriver();
    }

    public void open() {

        driver.get(ConfigManager.getProperty("base.url"));

        boolean titleLoaded =
                WaitUtils.waitForTitle("Automation Exercise");

        if (!titleLoaded) {
            throw new AssertionError(
                    "Automation Exercise homepage did not load.");
        }
    }

    public String getPageTitle() {
        return driver.getTitle();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }

    public boolean isHomePageLoaded() {

        return getPageTitle().contains("Automation Exercise")
                && getCurrentUrl().contains("automationexercise.com");
    }
}

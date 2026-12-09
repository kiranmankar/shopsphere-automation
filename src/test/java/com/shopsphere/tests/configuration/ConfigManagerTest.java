
package com.shopsphere.tests.configuration;

import java.util.List;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.config.ConfigManager;

public class ConfigManagerTest {

    @Test
    public void verifyConfigurationProperties() {

        String browser = ConfigManager
                .getProperty("browser")
                .toLowerCase();

        Assert.assertTrue(
                List.of("chrome", "firefox", "edge").contains(browser),
                "Invalid browser configured: " + browser
        );

        Assert.assertEquals(
                ConfigManager.getProperty("base.url"),
                "https://automationexercise.com",
                "Application URL configuration is incorrect"
        );

        Assert.assertTrue(
                ConfigManager.getInt("explicit.wait") > 0,
                "Explicit wait must be greater than zero."
        );

        Assert.assertTrue(
                ConfigManager.getInt("page.load.timeout") > 0,
                "Page load timeout must be greater than zero."
        );

        Assert.assertTrue(
                ConfigManager.getInt("implicit.wait") >= 0,
                "Implicit wait cannot be negative."
        );

        Assert.assertFalse(
                ConfigManager.getBoolean("headless"),
                "Headless mode should be disabled for the current configuration."
        );
    }
}


package com.shopsphere.utils;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;

public final class WaitUtils {

    private WaitUtils() {
        // Prevent object instantiation
    }

    private static WebDriver getDriver() {
        return DriverFactory.getDriver();
    }

    private static WebDriverWait getWait() {
        return new WebDriverWait(
                getDriver(),
                Duration.ofSeconds(
                        ConfigManager.getInt("explicit.wait")
                )
        );
    }

    // Wait until an element is visible
    public static WebElement waitForVisibility(By locator) {
        return getWait().until(
                ExpectedConditions.visibilityOfElementLocated(locator)
        );
    }

    // Wait until an element is clickable
    public static WebElement waitForClickability(By locator) {
        return getWait().until(
                ExpectedConditions.elementToBeClickable(locator)
        );
    }

    // Wait until an element is present in the DOM
    public static WebElement waitForPresence(By locator) {
        return getWait().until(
                ExpectedConditions.presenceOfElementLocated(locator)
        );
    }

    // Wait until an element becomes invisible
    public static boolean waitForInvisibility(By locator) {
        return getWait().until(
                ExpectedConditions.invisibilityOfElementLocated(locator)
        );
    }

    // Wait until the page title contains expected text
    public static boolean waitForTitle(String expectedTitle) {
        return getWait().until(
                ExpectedConditions.titleContains(expectedTitle)
        );
    }

    // Wait until the current URL contains expected text
    public static boolean waitForUrl(String expectedUrl) {
        return getWait().until(
                ExpectedConditions.urlContains(expectedUrl)
        );
    }

    // Wait until an alert is present
    public static void waitForAlert() {
        getWait().until(
                ExpectedConditions.alertIsPresent()
        );
    }

    // Wait until a specific text is visible in an element
    public static boolean waitForText(
            By locator, String expectedText) {

        return getWait().until(
                ExpectedConditions.textToBePresentInElementLocated(
                        locator, expectedText
                )
        );
    }
}

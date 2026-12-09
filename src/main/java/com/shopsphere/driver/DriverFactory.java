
package com.shopsphere.driver;

import java.time.Duration;
import java.util.Locale;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.PageLoadStrategy;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;

import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.firefox.FirefoxOptions;

import com.shopsphere.config.ConfigManager;

public final class DriverFactory {

    private static final Logger logger =
            LogManager.getLogger(DriverFactory.class);

    private static final ThreadLocal<WebDriver> DRIVER =
            new ThreadLocal<>();

    private DriverFactory() {
        // Prevent object instantiation
    }

    public static void initDriver() {

        // Close an existing driver before creating another one.
        quitDriver();

        String browser = ConfigManager.getProperty("browser")
                .trim()
                .toLowerCase(Locale.ROOT);

        boolean headless =
                ConfigManager.getBoolean("headless");

        logger.info("Initializing browser: {}", browser);

        try {

            WebDriver driver;

            switch (browser) {

                case "chrome":
                    driver = createChromeDriver(headless);
                    break;

                case "firefox":
                    driver = createFirefoxDriver(headless);
                    break;

                case "edge":
                    driver = createEdgeDriver(headless);
                    break;

                default:
                    throw new IllegalArgumentException(
                            "Unsupported browser: " + browser
                    );
            }

            DRIVER.set(driver);

            driver.manage().timeouts().implicitlyWait(
                    Duration.ofSeconds(
                            ConfigManager.getInt("implicit.wait")
                    )
            );

            driver.manage().timeouts().pageLoadTimeout(
                    Duration.ofSeconds(
                            ConfigManager.getInt("page.load.timeout")
                    )
            );

            if (!headless) {
                driver.manage().window().maximize();
            }

            logger.info(
                    "{} browser initialized successfully",
                    browser
            );

        } catch (RuntimeException e) {

            logger.error(
                    "Failed to initialize browser: {}",
                    browser,
                    e
            );

            quitDriver();

            throw e;
        }
    }

    // Chrome browser configuration
    private static WebDriver createChromeDriver(boolean headless) {

        ChromeOptions options = new ChromeOptions();

        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-notifications");

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        String driverPath = System.getenv("CHROMEDRIVER_PATH");

        if (driverPath != null && !driverPath.isBlank()) {

            java.io.File driverFile =
                    new java.io.File(driverPath);

            if (!driverFile.isFile()) {
                throw new IllegalStateException(
                        "Configured ChromeDriver not found: " + driverPath
                );
            }

            System.setProperty(
                    "webdriver.chrome.driver",
                    driverFile.getAbsolutePath()
            );

            logger.info(
                    "Using configured ChromeDriver: {}",
                    driverPath
            );

        } else {

            logger.info(
                    "CHROMEDRIVER_PATH not configured. Using Selenium Manager."
            );
        }

        return new ChromeDriver(options);
    }

    // Firefox browser configuration
    private static WebDriver createFirefoxDriver(boolean headless) {

        FirefoxOptions options = new FirefoxOptions();

        options.setPageLoadStrategy(PageLoadStrategy.EAGER);

        if (headless) {
            options.addArguments("-headless");
        }

        logger.info(
                "Initializing FirefoxDriver through Selenium Manager."
        );

        return new FirefoxDriver(options);
    }

    // Edge browser configuration
    private static WebDriver createEdgeDriver(boolean headless) {

        EdgeOptions options = new EdgeOptions();

        options.setPageLoadStrategy(PageLoadStrategy.EAGER);
        options.addArguments("--disable-notifications");

        if (headless) {
            options.addArguments("--headless=new");
            options.addArguments("--window-size=1920,1080");
        }

        logger.info(
                "Initializing EdgeDriver through Selenium Manager."
        );

        return new EdgeDriver(options);
    }

    public static WebDriver getDriver() {

        WebDriver driver = DRIVER.get();

        if (driver == null) {
            throw new IllegalStateException(
                    "WebDriver is not initialized. "
                    + "Call initDriver() before accessing it."
            );
        }

        return driver;
    }

    public static boolean hasDriver() {
        return DRIVER.get() != null;
    }

    public static void quitDriver() {

        WebDriver driver = DRIVER.get();

        if (driver != null) {

            try {
                driver.quit();

                logger.info("Browser closed successfully");

            } catch (Exception e) {

                logger.warn(
                        "Error while closing browser",
                        e
                );

            } finally {
                DRIVER.remove();
            }
        }
    }
}

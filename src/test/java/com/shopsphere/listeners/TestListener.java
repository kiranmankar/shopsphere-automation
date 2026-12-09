
package com.shopsphere.listeners;

import java.io.ByteArrayInputStream;
import java.io.PrintWriter;
import java.io.StringWriter;
import java.nio.charset.StandardCharsets;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import org.testng.ITestListener;
import org.testng.ITestResult;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;

import io.qameta.allure.Allure;

public class TestListener implements ITestListener {

    private static final Logger logger =
            LogManager.getLogger(TestListener.class);

    @Override
    public void onTestStart(ITestResult result) {

        logger.info("TEST STARTED: {}", getTestName(result));
    }

    @Override
    public void onTestSuccess(ITestResult result) {

        logger.info("TEST PASSED: {}", getTestName(result));

        addTextAttachment(
                "Test Result",
                "Test execution completed successfully."
        );
    }

    @Override
    public void onTestFailure(ITestResult result) {

        logger.error(
                "TEST FAILED: {}",
                getTestName(result),
                result.getThrowable()
        );

        attachFailureDetails(result);

        captureFailureScreenshot();
    }

    @Override
    public void onTestSkipped(ITestResult result) {

        logger.warn("TEST SKIPPED: {}", getTestName(result));

        attachFailureDetails(result);
    }

    private void attachFailureDetails(ITestResult result) {

        Throwable throwable = result.getThrowable();

        if (throwable == null) {
            logger.debug("No failure details available.");
            return;
        }

        StringWriter stringWriter = new StringWriter();

        throwable.printStackTrace(
                new PrintWriter(stringWriter)
        );

        addTextAttachment(
                "Failure Details",
                stringWriter.toString()
        );
    }

    private void captureFailureScreenshot() {

        try {

            boolean screenshotEnabled =
                    ConfigManager.getBoolean("screenshot.on.failure");

            if (!screenshotEnabled) {

                logger.info(
                        "Screenshot capture disabled in configuration."
                );

                return;
            }

            if (!DriverFactory.hasDriver()) {

                logger.info(
                        "Screenshot skipped: no active WebDriver session."
                );

                return;
            }

            WebDriver driver = DriverFactory.getDriver();

            if (!(driver instanceof TakesScreenshot)) {

                logger.warn(
                        "Current WebDriver does not support screenshots."
                );

                return;
            }

            byte[] screenshot =
                    ((TakesScreenshot) driver)
                            .getScreenshotAs(OutputType.BYTES);

            Allure.addAttachment(
                    "Failure Screenshot",
                    "image/png",
                    new ByteArrayInputStream(screenshot),
                    ".png"
            );

            logger.info(
                    "Failure screenshot attached to Allure report."
            );

        } catch (Exception e) {

            logger.warn(
                    "Unable to capture or attach failure screenshot.",
                    e
            );
        }
    }

    private void addTextAttachment(
            String attachmentName,
            String content) {

        try {

            Allure.addAttachment(
                    attachmentName,
                    "text/plain",
                    new ByteArrayInputStream(
                            content.getBytes(StandardCharsets.UTF_8)
                    ),
                    ".txt"
            );

        } catch (Exception e) {

            logger.warn(
                    "Unable to attach '{}' to Allure report.",
                    attachmentName,
                    e
            );
        }
    }

    private String getTestName(ITestResult result) {

        return result.getTestClass().getName()
                + "."
                + result.getMethod().getMethodName();
    }
}

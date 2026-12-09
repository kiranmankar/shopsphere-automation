
package com.shopsphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class PaymentPage {

    private final WebDriver driver;

    private final By nameOnCard =
            By.cssSelector("input[data-qa='name-on-card']");

    private final By cardNumber =
            By.cssSelector("input[data-qa='card-number']");

    private final By cvc =
            By.cssSelector("input[data-qa='cvc']");

    private final By expiryMonth =
            By.cssSelector("input[data-qa='expiry-month']");

    private final By expiryYear =
            By.cssSelector("input[data-qa='expiry-year']");

    private final By payButton =
            By.cssSelector("button[data-qa='pay-button']");

    private final By orderPlacedHeading =
            By.cssSelector("h2[data-qa='order-placed']");

    private final By orderConfirmationMessage =
            By.xpath(
                "//*[contains(normalize-space(),"
                + "'Congratulations! Your order has been confirmed!')]"
            );

    public PaymentPage() {
        this.driver = DriverFactory.getDriver();
    }

    public boolean isPaymentPageDisplayed() {
        return WaitUtils.waitForVisibility(nameOnCard).isDisplayed()
                && WaitUtils.waitForVisibility(cardNumber).isDisplayed();
    }

    public void enterPaymentDetails(
            String cardholderName,
            String cardNumberValue,
            String securityCode,
            String month,
            String year) {

        enterText(nameOnCard, cardholderName);
        enterText(cardNumber, cardNumberValue);
        enterText(cvc, securityCode);
        enterText(expiryMonth, month);
        enterText(expiryYear, year);
    }

    private void enterText(By locator, String value) {
        WebElement element = WaitUtils.waitForVisibility(locator);
        element.clear();
        element.sendKeys(value);
    }

    public void submitPayment() {
        WaitUtils.waitForClickability(payButton).click();
    }

    public boolean isOrderPlaced() {
        return WaitUtils.waitForVisibility(orderPlacedHeading)
                .isDisplayed();
    }

    public String getOrderConfirmationMessage() {
        return WaitUtils.waitForVisibility(orderConfirmationMessage)
                .getText().trim();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

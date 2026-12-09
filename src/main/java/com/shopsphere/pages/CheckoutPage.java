
package com.shopsphere.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class CheckoutPage {

    private final WebDriver driver;

    private final By deliveryAddress =
            By.id("address_delivery");

    private final By billingAddress =
            By.id("address_invoice");

    // Product-specific locator: excludes non-product summary rows.
    private final By orderProductNames =
            By.cssSelector("#cart_info .cart_description h4 a");

    private final By orderQuantities =
            By.cssSelector("#cart_info .cart_quantity button");

    private final By orderPrices =
            By.cssSelector("#cart_info .cart_price p");

    private final By orderTotals =
            By.cssSelector("#cart_info .cart_total p");

    private final By commentField =
            By.name("message");

    private final By placeOrderButton =
            By.cssSelector("a[href='/payment']");

    public CheckoutPage() {
        this.driver = DriverFactory.getDriver();
    }

    public boolean isCheckoutPageDisplayed() {
        return WaitUtils.waitForVisibility(deliveryAddress).isDisplayed()
                && WaitUtils.waitForVisibility(billingAddress).isDisplayed();
    }

    public String getDeliveryAddress() {
        return WaitUtils.waitForVisibility(deliveryAddress)
                .getText().trim();
    }

    public String getBillingAddress() {
        return WaitUtils.waitForVisibility(billingAddress)
                .getText().trim();
    }

    public int getOrderItemCount() {
        return driver.findElements(orderProductNames).size();
    }

    public List<String> getOrderProductNames() {
        return driver.findElements(orderProductNames)
                .stream()
                .map(WebElement::getText)
                .filter(name -> !name.isBlank())
                .toList();
    }

    public String getOrderQuantity(int index) {
        return getElementAt(orderQuantities, index).getText().trim();
    }

    public String getOrderPrice(int index) {
        return getElementAt(orderPrices, index).getText().trim();
    }

    public String getOrderTotal(int index) {
        return getElementAt(orderTotals, index).getText().trim();
    }

    public void enterComment(String comment) {
        WebElement field = WaitUtils.waitForVisibility(commentField);
        field.clear();
        field.sendKeys(comment);
    }

    public void placeOrder() {
        WaitUtils.waitForClickability(placeOrderButton).click();
    }

    private WebElement getElementAt(By locator, int index) {

        List<WebElement> elements =
                driver.findElements(locator);

        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundsException(
                    "Invalid order item index: " + index
            );
        }

        return elements.get(index);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

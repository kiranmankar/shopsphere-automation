
package com.shopsphere.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class CartPage {

    private final WebDriver driver;

    private final By cartTable =
            By.id("cart_info_table");

    private final By cartRows =
            By.cssSelector("#cart_info_table tbody tr");

    private final By productNames =
            By.cssSelector("#cart_info_table .cart_description h4 a");

    private final By productPrices =
            By.cssSelector("#cart_info_table .cart_price p");

    private final By productQuantities =
            By.cssSelector("#cart_info_table .cart_quantity button");

    private final By productTotals =
            By.cssSelector("#cart_info_table .cart_total p");

    private final By removeButtons =
            By.cssSelector("#cart_info_table .cart_quantity_delete");

    private final By checkoutButton =
            By.cssSelector("a.check_out");

    public CartPage() {
        this.driver = DriverFactory.getDriver();
    }

    public void open() {
        driver.get(
                ConfigManager.getProperty("base.url") + "/view_cart"
        );
    }

    public boolean isCartDisplayed() {
        return WaitUtils.waitForVisibility(cartTable).isDisplayed();
    }

    public int getCartItemCount() {
        return driver.findElements(cartRows).size();
    }

    public List<String> getProductNames() {
        return driver.findElements(productNames)
                .stream()
                .map(WebElement::getText)
                .filter(name -> !name.isBlank())
                .toList();
    }

    public String getProductPrice(int index) {
        return getElementAt(productPrices, index).getText().trim();
    }

    public String getProductQuantity(int index) {
        return getElementAt(productQuantities, index).getText().trim();
    }

    public String getProductTotal(int index) {
        return getElementAt(productTotals, index).getText().trim();
    }

    public void removeProduct(int index) {

        List<WebElement> buttons =
                driver.findElements(removeButtons);

        if (index < 0 || index >= buttons.size()) {
            throw new IndexOutOfBoundsException(
                    "Invalid cart item index: " + index
            );
        }

        By targetRow = By.cssSelector(
                "#cart_info_table tbody tr:nth-child("
                        + (index + 1) + ")"
        );

        buttons.get(index).click();

        WaitUtils.waitForInvisibility(targetRow);
    }

    public void proceedToCheckout() {
        WaitUtils.waitForClickability(checkoutButton).click();
    }

    private WebElement getElementAt(By locator, int index) {

        List<WebElement> elements =
                driver.findElements(locator);

        if (index < 0 || index >= elements.size()) {
            throw new IndexOutOfBoundsException(
                    "Invalid cart item index: " + index
            );
        }

        return elements.get(index);
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

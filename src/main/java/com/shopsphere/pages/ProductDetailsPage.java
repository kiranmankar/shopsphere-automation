
package com.shopsphere.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class ProductDetailsPage {

    private final WebDriver driver;

    private final By productName =
            By.cssSelector(".product-information h2");

    private final By productCategory =
            By.xpath("//div[contains(@class,'product-information')]//p[1]");

    private final By productPrice =
            By.xpath("//div[contains(@class,'product-information')]//span//span");

    private final By availability =
            By.xpath("//div[contains(@class,'product-information')]//p[contains(.,'Availability')]");

    private final By quantityField =
            By.id("quantity");

    private final By addToCartButton =
            By.cssSelector("button.cart");

    private final By addToCartConfirmation =
            By.xpath(
                "//div[contains(@class,'modal-content')]"
                + "//p[contains(.,'Your product has been added to cart')]"
            );

    private final By viewCartLink =
            By.cssSelector(
                ".modal-content a[href='/view_cart']"
            );

    public ProductDetailsPage() {
        this.driver = DriverFactory.getDriver();
    }

    public boolean isProductDetailsDisplayed() {
        return WaitUtils.waitForVisibility(productName).isDisplayed();
    }

    public String getProductName() {
        return WaitUtils.waitForVisibility(productName)
                .getText().trim();
    }

    public String getProductCategory() {
        return WaitUtils.waitForVisibility(productCategory)
                .getText().trim();
    }

    public String getProductPrice() {
        return WaitUtils.waitForVisibility(productPrice)
                .getText().trim();
    }

    public String getProductAvailability() {
        return WaitUtils.waitForVisibility(availability)
                .getText().trim();
    }

    public void setQuantity(int quantity) {

        if (quantity < 1) {
            throw new IllegalArgumentException(
                    "Product quantity must be at least 1."
            );
        }

        WebElement quantityElement =
                WaitUtils.waitForVisibility(quantityField);

        quantityElement.clear();
        quantityElement.sendKeys(String.valueOf(quantity));
    }

    public void addToCart() {

        WaitUtils.waitForClickability(addToCartButton).click();

        // Wait until the website confirms that the product was added.
        WaitUtils.waitForVisibility(addToCartConfirmation);

        // Open the cart only after the confirmation appears.
        WaitUtils.waitForClickability(viewCartLink).click();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

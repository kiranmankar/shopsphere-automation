
package com.shopsphere.pages;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.ElementClickInterceptedException;
import org.openqa.selenium.StaleElementReferenceException;

import com.shopsphere.config.ConfigManager;
import com.shopsphere.driver.DriverFactory;
import com.shopsphere.utils.WaitUtils;

public class ProductsPage {

    private final WebDriver driver;

    private final By productsHeading =
            By.xpath("//h2[normalize-space()='All Products']");

    private final By searchedProductsHeading =
            By.xpath("//h2[normalize-space()='Searched Products']");

    private final By searchInput =
            By.id("search_product");

    private final By searchButton =
            By.id("submit_search");

    private final By productCards =
            By.cssSelector(".features_items .product-image-wrapper");

    private final By viewProductLinks =
            By.cssSelector(".features_items a[href*='/product_details/']");

    private final By productNames =
            By.cssSelector(".features_items .productinfo p");

    public ProductsPage() {
        this.driver = DriverFactory.getDriver();
    }

    public void open() {
        driver.get(
                ConfigManager.getProperty("base.url") + "/products"
        );

        WaitUtils.waitForVisibility(productsHeading);
    }

    public boolean isProductsPageDisplayed() {
        return WaitUtils.waitForVisibility(productsHeading)
                .isDisplayed();
    }

    public int getProductCount() {
        return driver.findElements(productCards).size();
    }

    public void searchProduct(String productName) {

        WebElement searchElement =
                WaitUtils.waitForVisibility(searchInput);

        searchElement.clear();
        searchElement.sendKeys(productName);

        WaitUtils.waitForClickability(searchButton).click();

        WaitUtils.waitForVisibility(searchedProductsHeading);
    }

    public boolean areSearchResultsDisplayed() {
        return WaitUtils.waitForVisibility(searchedProductsHeading)
                .isDisplayed();
    }

    public List<String> getProductNames() {

        return driver.findElements(productNames)
                .stream()
                .map(WebElement::getText)
                .filter(name -> !name.isBlank())
                .toList();
    }

    public void openFirstProduct() {

        List<WebElement> links =
                driver.findElements(viewProductLinks);

        if (links.isEmpty()) {
            throw new IllegalStateException(
                    "No product detail links are available."
            );
        }

        WebElement productLink = links.get(0);

        try {

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].scrollIntoView({block:'center'});",
                    productLink
            );

            productLink =
                    WaitUtils.waitForClickability(viewProductLinks);

            productLink.click();

        } catch (ElementClickInterceptedException
                | StaleElementReferenceException e) {

            WebElement refreshedLink =
                    WaitUtils.waitForPresence(viewProductLinks);

            ((JavascriptExecutor) driver).executeScript(
                    "arguments[0].click();",
                    refreshedLink
            );
        }

        WaitUtils.waitForUrl("/product_details/");
    }

    public boolean areProductsDisplayed() {
        return !driver.findElements(productCards).isEmpty();
    }

    public String getCurrentUrl() {
        return driver.getCurrentUrl();
    }
}

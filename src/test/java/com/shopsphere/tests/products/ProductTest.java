
package com.shopsphere.tests.products;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.base.BaseTest;
import com.shopsphere.pages.ProductsPage;
import com.shopsphere.pages.ProductDetailsPage;

public class ProductTest extends BaseTest {

    @Test(priority = 1)
    public void verifyProductsCatalogueLoads() {

        ProductsPage productsPage = new ProductsPage();

        productsPage.open();

        Assert.assertTrue(
                productsPage.isProductsPageDisplayed(),
                "Products catalogue heading is not displayed."
        );

        Assert.assertTrue(
                productsPage.areProductsDisplayed(),
                "No products are displayed in the catalogue."
        );

        Assert.assertTrue(
                productsPage.getProductCount() > 0,
                "Product catalogue is empty."
        );
    }

    @Test(priority = 2)
    public void verifyProductSearch() {

        ProductsPage productsPage = new ProductsPage();

        productsPage.open();

        productsPage.searchProduct("Blue Top");

        Assert.assertTrue(
                productsPage.areSearchResultsDisplayed(),
                "Search results heading is not displayed."
        );

        Assert.assertTrue(
                productsPage.getProductNames()
                        .stream()
                        .anyMatch(name ->
                                name.toLowerCase().contains("blue top")),
                "Expected product 'Blue Top' was not found in search results."
        );
    }

    @Test(priority = 3)
    public void verifyProductDetails() {

        ProductsPage productsPage = new ProductsPage();

        productsPage.open();

        productsPage.openFirstProduct();

        ProductDetailsPage detailsPage =
                new ProductDetailsPage();

        Assert.assertTrue(
                detailsPage.isProductDetailsDisplayed(),
                "Product details page was not displayed."
        );

        Assert.assertFalse(
                detailsPage.getProductName().isBlank(),
                "Product name is empty."
        );

        Assert.assertFalse(
                detailsPage.getProductPrice().isBlank(),
                "Product price is empty."
        );

        Assert.assertTrue(
                detailsPage.getCurrentUrl()
                        .contains("/product_details/"),
                "Unexpected product details URL."
        );
    }
}

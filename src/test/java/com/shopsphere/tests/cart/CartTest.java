
package com.shopsphere.tests.cart;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.base.BaseTest;
import com.shopsphere.pages.CartPage;
import com.shopsphere.pages.ProductDetailsPage;
import com.shopsphere.pages.ProductsPage;

public class CartTest extends BaseTest {

    private CartPage addProductToCart(int quantity) {

        ProductsPage productsPage = new ProductsPage();
        productsPage.open();
        productsPage.openFirstProduct();

        ProductDetailsPage detailsPage =
                new ProductDetailsPage();

        Assert.assertTrue(
                detailsPage.isProductDetailsDisplayed(),
                "Product details page was not displayed."
        );

        detailsPage.setQuantity(quantity);
        detailsPage.addToCart();

        CartPage cartPage = new CartPage();

        Assert.assertTrue(
                cartPage.getCurrentUrl().contains("view_cart"),
                "User was not redirected to the cart page."
        );

        return cartPage;
    }

    @Test
    public void verifyProductCanBeAddedToCart() {

        CartPage cartPage = addProductToCart(1);

        Assert.assertTrue(
                cartPage.isCartDisplayed(),
                "Cart page was not displayed."
        );

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Expected exactly one product in the cart."
        );

        Assert.assertFalse(
                cartPage.getProductNames().get(0).isBlank(),
                "Product name is missing from the cart."
        );

        Assert.assertEquals(
                cartPage.getProductQuantity(0),
                "1",
                "Incorrect product quantity in the cart."
        );
    }

    @Test
    public void verifyProductQuantityInCart() {

        CartPage cartPage = addProductToCart(2);

        Assert.assertTrue(
                cartPage.isCartDisplayed(),
                "Cart page was not displayed."
        );

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Expected exactly one product in the cart."
        );

        Assert.assertEquals(
                cartPage.getProductQuantity(0),
                "2",
                "Cart did not reflect the selected product quantity."
        );
    }

    @Test
    public void verifyProductCanBeRemovedFromCart() {

        CartPage cartPage = addProductToCart(1);

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Product was not added before removal."
        );

        cartPage.removeProduct(0);

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                0,
                "Product was not removed successfully."
        );
    }
}

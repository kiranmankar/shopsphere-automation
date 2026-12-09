
package com.shopsphere.tests.checkout;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.shopsphere.base.BaseTest;
import com.shopsphere.pages.CartPage;
import com.shopsphere.pages.CheckoutPage;
import com.shopsphere.pages.PaymentPage;
import com.shopsphere.pages.ProductDetailsPage;
import com.shopsphere.pages.ProductsPage;
import com.shopsphere.pages.RegistrationPage;

public class CheckoutTest extends BaseTest {

    private void registerTestUser() {

        RegistrationPage registrationPage =
                new RegistrationPage();

        String email = "shopsphere.checkout."
                + System.currentTimeMillis()
                + "@gmail.com";

        registrationPage.open();

        registrationPage.signup("ShopSphere Checkout", email);

        Assert.assertTrue(
                registrationPage.isAccountInformationDisplayed(),
                "Account information page was not displayed."
        );

        registrationPage.selectTitle("Mr");
        registrationPage.enterPassword("ShopSphere@123");
        registrationPage.selectDateOfBirth("10", "5", "1995");

        registrationPage.enterAddressDetails(
                "ShopSphere",
                "Checkout",
                "ShopSphere Technologies",
                "123 Test Street",
                "Automation Avenue",
                "India",
                "Maharashtra",
                "Pune",
                "411001",
                "9876543210"
        );

        registrationPage.createAccount();

        Assert.assertTrue(
                registrationPage.isAccountCreated(),
                "Test account registration failed."
        );

        registrationPage.continueAfterRegistration();
    }

    private CartPage addProductToCart() {

        ProductsPage productsPage = new ProductsPage();

        productsPage.open();
        productsPage.openFirstProduct();

        ProductDetailsPage productDetailsPage =
                new ProductDetailsPage();

        Assert.assertTrue(
                productDetailsPage.isProductDetailsDisplayed(),
                "Product details page was not displayed."
        );

        productDetailsPage.setQuantity(1);
        productDetailsPage.addToCart();

        return new CartPage();
    }

    @Test
    public void verifyCompleteCheckoutAndOrderPlacement() {

        // Step 1: Register a new user and log in.
        registerTestUser();

        // Step 2: Add a product to the cart.
        CartPage cartPage = addProductToCart();

        Assert.assertTrue(
                cartPage.isCartDisplayed(),
                "Cart page was not displayed."
        );

        Assert.assertEquals(
                cartPage.getCartItemCount(),
                1,
                "Expected exactly one product in the cart."
        );

        // Step 3: Proceed to checkout.
        cartPage.proceedToCheckout();

        CheckoutPage checkoutPage =
                new CheckoutPage();

        Assert.assertTrue(
                checkoutPage.isCheckoutPageDisplayed(),
                "Checkout page or address sections were not displayed."
        );

        // Step 4: Verify delivery and billing addresses.
        String deliveryAddress =
                checkoutPage.getDeliveryAddress();

        String billingAddress =
                checkoutPage.getBillingAddress();

        Assert.assertTrue(
                deliveryAddress.contains("ShopSphere"),
                "Delivery address does not contain the registered name."
        );

        Assert.assertTrue(
                deliveryAddress.contains("123 Test Street"),
                "Delivery address is incorrect."
        );

        Assert.assertTrue(
                billingAddress.contains("ShopSphere"),
                "Billing address does not contain the registered name."
        );

        Assert.assertTrue(
                billingAddress.contains("123 Test Street"),
                "Billing address is incorrect."
        );

        // Step 5: Verify the order summary.
        Assert.assertEquals(
                checkoutPage.getOrderItemCount(),
                1,
                "Expected exactly one item in the order summary."
        );

        Assert.assertEquals(
                checkoutPage.getOrderQuantity(0),
                "1",
                "Incorrect product quantity in the order summary."
        );

        Assert.assertFalse(
                checkoutPage.getOrderProductNames().get(0).isBlank(),
                "Product name is missing from the order summary."
        );

        Assert.assertFalse(
                checkoutPage.getOrderPrice(0).isBlank(),
                "Product price is missing from the order summary."
        );

        Assert.assertFalse(
                checkoutPage.getOrderTotal(0).isBlank(),
                "Product total is missing from the order summary."
        );

        // Step 6: Add an order comment and place the order.
        checkoutPage.enterComment(
                "Please process this automated test order."
        );

        checkoutPage.placeOrder();

        PaymentPage paymentPage =
                new PaymentPage();

        Assert.assertTrue(
                paymentPage.isPaymentPageDisplayed(),
                "Payment page was not displayed."
        );

        // Step 7: Enter fictional test payment details.
        paymentPage.enterPaymentDetails(
                "ShopSphere Test User",
                "4111111111111111",
                "123",
                "12",
                "2030"
        );

        paymentPage.submitPayment();

        // Step 8: Verify successful order placement.
        Assert.assertTrue(
                paymentPage.isOrderPlaced(),
                "Order confirmation heading was not displayed."
        );

        Assert.assertTrue(
                paymentPage.getOrderConfirmationMessage()
                        .contains("Congratulations!"),
                "Order confirmation message was not as expected."
        );
    }
}

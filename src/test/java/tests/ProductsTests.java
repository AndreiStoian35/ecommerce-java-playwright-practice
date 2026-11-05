package tests;

import com.microsoft.playwright.Locator;
import io.qameta.allure.Allure;
import org.junit.jupiter.api.DisplayName;
import pages.*;
import utils.ConfigReader;
import data.ProductsTestData;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.params.ParameterizedTest;
import org.junit.jupiter.params.provider.ValueSource;

import java.util.Map;
import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;
import static org.junit.Assert.assertTrue;

public class ProductsTests extends BaseTest{

    LoginPage loginPage;
    ProductsPage productsPage;
    ShoppingCartPage shoppingCartPage;


    @ParameterizedTest
    @DisplayName("Verify that products can be added to the cart |")
    @ValueSource(
            strings = {
            "Sauce Labs Backpack",
            "Sauce Labs Bike Light",
            "Sauce Labs Bolt T-Shirt"}
    )
    public void addProductToCartByName(String productName)  {
        loginPage = new LoginPage(page);
        loginPage.goToLogin();
        productsPage = loginPage.loginWithCredentials(ConfigReader.getStandardUsername(), ConfigReader.getStandardPassword());

        shoppingCartPage = productsPage.goToShoppingCart();
        shoppingCartPage.cleanCart();

        productsPage = shoppingCartPage.goToProductsPage();
        productsPage.addProductToCart(productName);

        shoppingCartPage = productsPage.goToShoppingCart();

        Allure.step("Verify we're on the cart page");
        assertThat(page).hasURL(Pattern.compile(".*cart\\.html"));

        Allure.step("Verify product is in cart");
        assertThat(shoppingCartPage.findCartItem(productName)).isVisible();

        shoppingCartPage.deleteCartItem(productName);
    }

    @Test
    @DisplayName("Verify that all product prices match the expected price data |")
    public void verifyAllProductPrices(){

        loginPage = new LoginPage(page);
        loginPage.goToLogin();
        productsPage = loginPage.loginWithCredentials(ConfigReader.getStandardUsername(), ConfigReader.getStandardPassword());
        Map<String,String> productPrices = ProductsTestData.EXPECTED_PRICE;

        for (Map.Entry<String,String> entry:productPrices.entrySet()){
            String productPrice =  productsPage.getProductPrice(entry.getKey());
            Assertions.assertEquals(entry.getValue(), productPrice);
        }
    }

    @ParameterizedTest
    @DisplayName("Full checkout flow")
    @ValueSource(
            strings = {
                    "Sauce Labs Backpack",
                    "Sauce Labs Bike Light",
                    "Sauce Labs Bolt T-Shirt"}
    )
    public void checkOutProduct(String productName){
        loginPage = new LoginPage(page);
        loginPage.goToLogin();

        productsPage = loginPage.loginWithCredentials(ConfigReader.getStandardUsername(), ConfigReader.getStandardPassword());

        shoppingCartPage = productsPage.goToShoppingCart();
        shoppingCartPage.cleanCart();

        productsPage = shoppingCartPage.goToProductsPage();
        productsPage.addProductToCart(productName);

        shoppingCartPage = productsPage.goToShoppingCart();

        CheckoutStepOnePage checkoutPage = shoppingCartPage.clickCheckoutButton();

        Allure.step("Validating we're on the first checkout page");
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-one"));


        CheckoutStepTwoPage checkoutStepTwoPage = checkoutPage.fillCheckoutInfo();

        Allure.step("Validating we're on the second checkout page");
        assertThat(page).hasURL(Pattern.compile(".*checkout-step-two"));


        Locator checkoutProductPrice = checkoutStepTwoPage.getCheckedItemPrice(productName);

        assertThat(checkoutProductPrice).containsText(ProductsTestData.EXPECTED_PRICE.get(productName));

        CheckoutCompletePage checkoutCompletePage =  checkoutStepTwoPage.finishCheckout();

        Allure.step("Validating that order is complete");
        assertThat(checkoutCompletePage.getOrderCompleteHeader()).containsText("Thank you for your order!");

    }
}

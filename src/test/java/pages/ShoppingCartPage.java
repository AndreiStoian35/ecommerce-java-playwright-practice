package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

public class ShoppingCartPage extends BasePage{
    private final Locator cartItem;
    private final Locator checkoutButton;
    private final Locator continueShoppingBtn;

    public ShoppingCartPage(Page page){
        super(page);
        cartItem = page.getByTestId("inventory-item");
        checkoutButton = page.getByTestId("checkout");
        continueShoppingBtn = page.getByTestId("continue-shopping");
    }


    @Step("Finding an item in the cart by its name")
    public Locator findCartItem(String itemName) {
        return cartItem.filter(new Locator.FilterOptions().setHasText(itemName));
    }

    @Step("Deleting an item from the cart by its name")
    public void deleteCartItem(String itemName){
        cartItem.filter(new Locator.FilterOptions().setHasText(itemName))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove")).click();
    }

    @Step("Cleaning the whole cart")
    public void cleanCart(){

        Locator removeButtons = cartItem.getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Remove"));

        while (removeButtons.count() > 0) {
            removeButtons.first().click();
        }
    }

    @Step("Advancing to the first checkout page")
    public CheckoutStepOnePage clickCheckoutButton(){

        checkoutButton.click();
        Allure.step("Checkout Button clicked..");

        return new CheckoutStepOnePage(page);
    }

    @Step("Returning to the Products Page")
    public ProductsPage goToProductsPage(){

        continueShoppingBtn.click();
        Allure.step("Continue Shopping button clicked..");

        return new ProductsPage(page);
    }
}

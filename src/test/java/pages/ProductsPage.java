package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import com.microsoft.playwright.options.AriaRole;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;

public class ProductsPage extends BasePage{

    private final Locator inventoryItem;
    private final Locator shoppingCart;

    public ProductsPage(Page page) {
        super(page);
        inventoryItem = page.getByTestId("inventory-item");
        shoppingCart = page.getByTestId("shopping-cart-link");
    }

    @Step("Add product to cart")
    public void addProductToCart(String productName) {

        inventoryItem.filter(new Locator.FilterOptions().setHasText(productName))
                .getByRole(AriaRole.BUTTON, new Locator.GetByRoleOptions().setName("Add to cart"))
                .click();

    }

    @Step("Retreive the price of the product")

    public String getProductPrice(String productName){
       Locator item = inventoryItem.filter(new Locator.FilterOptions().setHasText(productName))
                .getByTestId("inventory-item-price");
       return item.innerText().trim().substring(1);
    }

    @Step("Navigate to Shopping Cart page from the products page")
    public ShoppingCartPage goToShoppingCart(){
        shoppingCart.click();
        Allure.step("Shopping cart icon clicked..");

        return new ShoppingCartPage(page);
    }
}

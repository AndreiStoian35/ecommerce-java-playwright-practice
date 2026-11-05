package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CheckoutStepTwoPage extends BasePage {

    private final Locator checkedItems;
    private final Locator finishCheckoutBtn;

    CheckoutStepTwoPage(Page page){
        super(page);
        checkedItems = page.getByTestId("inventory-item");
        finishCheckoutBtn = page.getByTestId("finish");
    }

    @Step("Extracting the price of the item displayed at checkout")
    public Locator getCheckedItemPrice(String itemName){

       return checkedItems.filter(new Locator.FilterOptions().setHasText(itemName)).getByTestId("inventory-item-price");
    }

    @Step("Clicking the Finish Chekout button")
    public CheckoutCompletePage finishCheckout(){
        finishCheckoutBtn.click();
        return new CheckoutCompletePage(page);
    }

}

package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CheckoutCompletePage extends BasePage{

    private Locator orderCompleteHeader;

    CheckoutCompletePage(Page page){
        super(page);
        orderCompleteHeader = page.getByTestId("complete-header");
    }

    public Locator getOrderCompleteHeader(){
        return orderCompleteHeader;
    }
}

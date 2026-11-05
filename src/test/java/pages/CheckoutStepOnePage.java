package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Step;

public class CheckoutStepOnePage extends BasePage{

    private final Locator firstNameField;
    private final Locator lastNameField;
    private final Locator zipCodeField;
    private final Locator continueCheckoutBtn;

    CheckoutStepOnePage(Page page){
        super(page);
        firstNameField = page.locator("[data-test=\"firstName\"]");
        lastNameField = page.locator("[data-test=\"lastName\"]");
        zipCodeField = page.locator("[data-test=\"postalCode\"]");
        continueCheckoutBtn = page.locator("[data-test=\"continue\"]");
    }

    @Step("Filling checkout form")
    public CheckoutStepTwoPage fillCheckoutInfo(){
        firstNameField.fill("testFirstNameCheckout");
        lastNameField.fill("testLastNameCheckout");
        zipCodeField.fill("12345");

        continueCheckoutBtn.click();
        return new CheckoutStepTwoPage(page);
    }


}

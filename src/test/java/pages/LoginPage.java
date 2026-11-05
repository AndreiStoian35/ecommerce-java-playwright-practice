package pages;

import com.microsoft.playwright.Locator;
import com.microsoft.playwright.Page;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import utils.ConfigReader;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

public class LoginPage extends  BasePage{
    private final Locator usernameInput;
    private final Locator passwordInput;
    private final Locator loginButton;
    private final Locator loginError;


    public LoginPage(Page page) {
        super(page);
        usernameInput = page.getByTestId("username");
        passwordInput = page.getByTestId("password");
        loginButton = page.getByTestId("login-button");
        loginError = page.getByTestId("error");
    }

    @Step("Navigate to the login page")
    public void goToLogin(){
        Allure.step("Opening " + ConfigReader.getBaseUrl());
        page.navigate(ConfigReader.getBaseUrl());

        Allure.step("Verifying correct page title");
        assertThat(page).hasTitle("Swag Labs");
    }

    @Step("Logging in...")
    public ProductsPage loginWithCredentials(String username, String password){
        usernameInput.fill(username);
        passwordInput.fill(password);
        loginButton.click();

        return new ProductsPage(page);
    }

    public Locator getLoginError(){
        return loginError;
    }

}

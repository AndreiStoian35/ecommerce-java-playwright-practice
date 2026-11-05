package tests;

import com.microsoft.playwright.assertions.PageAssertions;
import io.qameta.allure.Allure;
import io.qameta.allure.Step;
import org.junit.jupiter.api.DisplayName;
import utils.ConfigReader;
import org.junit.jupiter.api.Test;
import pages.LoginPage;

import java.util.regex.Pattern;

import static com.microsoft.playwright.assertions.PlaywrightAssertions.assertThat;

class CredentialsTests extends BaseTest {

    LoginPage loginpage;

    @Test
    @DisplayName("Log into SwagLabs using correct credentials")
    void loginWithCorrectCredentials() {

        loginpage = new LoginPage(page);
        loginpage.goToLogin();
        loginpage.loginWithCredentials(ConfigReader.getStandardUsername(), ConfigReader.getStandardPassword());

        Allure.step("Asserting the URl contains /inventory");
        assertThat(page).hasURL(Pattern.compile(".*/inventory"));
    }

    @Test
    void verifyLockedOutUserCredentials(){

        loginpage = new LoginPage(page);
        loginpage.goToLogin();
        loginpage.loginWithCredentials(ConfigReader.getLockedOutUsername(), ConfigReader.getStandardPassword());

        Allure.step("Asserting the user is still on the login page");
        assertThat(page).not().hasURL(Pattern.compile(".*/inventory"));

        assertThat(loginpage.getLoginError()).containsText("Epic sadface: Sorry, this user has been locked out.");


    }



}

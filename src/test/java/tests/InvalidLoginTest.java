package tests;

import org.selenium.base.BaseTest;
import org.selenium.pages.HomePage;
import org.selenium.pages.InvalidLogin;
import org.testng.annotations.Test;

public class InvalidLoginTest extends BaseTest {

    @Test
    public void invalidLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.verifyHomePageIsDisplayed();
        homePage.clickSignupLogin();
        InvalidLogin invalidLogin = new InvalidLogin(driver);
        invalidLogin.loginWithWrongEmail();
      
        assert invalidLogin.checkForErrorMessage() : "Error message not displayed for wrong email";
        invalidLogin.loginWithWrongPassword();
        assert invalidLogin.checkForErrorMessage() : "Error message not displayed for wrong password";
        invalidLogin.loginWithWrongEmailAndPassword();
        assert invalidLogin.checkForErrorMessage() : "Error message not displayed for wrong email and password";

    }

}

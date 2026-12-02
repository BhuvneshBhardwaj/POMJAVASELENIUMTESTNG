package tests;

import org.selenium.base.BaseTest;
import org.selenium.pages.HomePage;
import org.selenium.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ValidLoginTest extends BaseTest {

    @Test
    public void validLogin() {
        HomePage homePage = new HomePage(driver);
        homePage.verifyHomePageIsDisplayed();
        homePage.clickSignupLogin();
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login();
        Assert.assertTrue(
                loginPage.checkForLogoutLogo(),
                "Logout logo not displayed"
        );
    }


}

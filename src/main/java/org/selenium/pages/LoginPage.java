package org.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.selenium.utils.ConfigReader;

public class LoginPage extends BasePage {
    private final By emailField = By.xpath("//input[@data-qa='login-email']");
    private final By passwordField = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[normalize-space()='Login']");
    private final By logoutLogo = By.xpath("//a[normalize-space()='Logout']");

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    String email = ConfigReader.getProperty("email");
    String password = ConfigReader.getProperty("password");

    public void login() {
        actionUtils.enterText(emailField, email);
        actionUtils.enterText(passwordField, password);
        actionUtils.click(loginButton);
    }

    public boolean checkForLogoutLogo() {
        return actionUtils.isDisplayed(logoutLogo);
    }

}

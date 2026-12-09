package org.selenium.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.selenium.utils.ConfigReader;

public class InvalidLogin extends BasePage {

    private final By emailField = By.xpath("//input[@data-qa='login-email']");
    private final By passwordField = By.xpath("//input[@data-qa='login-password']");
    private final By loginButton = By.xpath("//button[normalize-space()='Login']");
    private final By errorMessage = By.xpath("//p[normalize-space()='Your email or password is incorrect!']");

    public InvalidLogin(WebDriver driver) {
        super(driver);
    }

    String wrongEmail = ConfigReader.getProperty("email");
    String rightPassword = ConfigReader.getProperty("password");
    String wrongPassword = ConfigReader.getProperty("wrongPassword");
    String rightEmail = ConfigReader.getProperty("rightEmail");

    public void loginWithWrongEmail() {
        actionUtils.enterText(emailField, wrongEmail);
        actionUtils.enterText(passwordField, rightPassword);
        actionUtils.click(loginButton);
    }

    public void loginWithWrongPassword() {
        actionUtils.enterText(emailField, rightEmail);
        actionUtils.enterText(passwordField, wrongPassword);
        actionUtils.click(loginButton);
    }

    public void loginWithWrongEmailAndPassword() {
        actionUtils.enterText(emailField, wrongEmail);
        actionUtils.enterText(passwordField, wrongPassword);
        actionUtils.click(loginButton);
    }

    public boolean checkForErrorMessage() {
        return actionUtils.isDisplayed(errorMessage);
    }

}



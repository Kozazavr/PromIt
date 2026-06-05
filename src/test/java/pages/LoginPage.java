package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {
    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public final By username = By.id("username");
    private final By password = By.id("password");
    private final By submitLogin = By.id("submit-login");
    private final By succesLoginText = By.cssSelector("#flash > b");
    private final By buttonLogout = By.cssSelector("[href='/logout']");

    public void enterUsername(String value) {
        type(username, value);
    }

    public void enterPassword(String value) {
        type(password, value);
    }

    public void clickLogin() {
        click(submitLogin);
    }

    public String successFlashMessage() {
        return getText(succesLoginText);
    }
    public boolean buttonDisplayed() {return isDisplayed(buttonLogout); }

}





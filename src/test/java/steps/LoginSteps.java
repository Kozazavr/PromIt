package steps;

import org.openqa.selenium.WebDriver;
import pages.LoginPage;

public class LoginSteps {
    private LoginPage loginPage;
    public LoginSteps(WebDriver driver) {
        this.loginPage = new LoginPage(driver);
    }
    public String loginAs(String login, String pass) {
        loginPage.getElementVisible(loginPage.username);
        loginPage.enterUsername(login);
        loginPage.enterPassword(pass);
        loginPage.clickLogin();
        return loginPage.successFlashMessage();
    }

    public boolean buttonIsDisplayedSuccessLogin() {
        return loginPage.buttonDisplayed();
    }

}

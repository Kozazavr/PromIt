package steps;

import org.openqa.selenium.WebDriver;
import pages.ForgotPasswordPage;


public class ForgotPasswordSteps {
    private ForgotPasswordPage forgotPasswordPage;


    public ForgotPasswordSteps(WebDriver driver) {
        this.forgotPasswordPage = new ForgotPasswordPage(driver);
    }

    public String typeValidEmail(String value) {
        forgotPasswordPage.enterEmail(value);
        forgotPasswordPage.clickRetrievePassword();
        return forgotPasswordPage.getTextWithValidEmail();
    }

    public String typeInvalidEmail(String value) {
        forgotPasswordPage.enterEmail(value);
        forgotPasswordPage.clickRetrievePassword();
        return forgotPasswordPage.getTextWithInvalidEmail();
    }

    public void cleanInput() {
        forgotPasswordPage.cleanInputPassword();
    }

}

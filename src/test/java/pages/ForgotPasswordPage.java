package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {
    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    private final By email = By.id("email");
    public final By buttonRetrievePassword = By.xpath("//button[contains(text(), 'Retrieve')]");
    private final By textInvalidEmail = By.className("invalid-feedback");
    private final By textValidEmail = By.xpath("//*[contains(text(), 'has been sent to you which explains')]");

    public void enterEmail(String value) {
        type(email, value);
    }

    public void clickRetrievePassword() {
        click(buttonRetrievePassword);
    }

    public String getTextWithInvalidEmail() {
        return getText(textInvalidEmail);
    }

    public String getTextWithValidEmail() {
        return getText(textValidEmail);
    }
    public void cleanInputPassword() {
        cleanInput(email);
    }

}

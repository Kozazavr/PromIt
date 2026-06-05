package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ForgotPasswordPage extends BasePage {
    public ForgotPasswordPage(WebDriver driver) {
        super(driver);
    }

    private final By email = By.id("email");
    private final By buttonRetrievePassword = By.xpath("//*[text()='Retrieve password']");
    private final By textInvalidEmail = By.className("invalid-feedback");
    private final By textValidEmail = By.cssSelector("#confirmation-alert > p");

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

}

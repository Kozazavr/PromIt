package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class InputsPage extends BasePage {
    public InputsPage(WebDriver driver) {
        super(driver);
    }

    private final By buttonDisplayInputs = By.id("btn-display-inputs");
    private final By buttonClearInputs = By.id("btn-clear-inputs");

    public final By inputNumber = By.id("input-number");
    private final By inputText = By.id("input-text");
    private final By inputPassword = By.id("input-password");
    private final By inputDate = By.id("input-date");

    private final By outputNumber = By.id("output-number");
    private final By outputText = By.id("output-text");
    private final By outputPassword = By.id("output-password");
    private final By outputDate = By.id("output-date");
    private final By outputsBlock = By.id("result");

    public void clickDisplayInputs() {
        click(buttonDisplayInputs);
    }

    public void clickClearInputs() {
        click(buttonClearInputs);
    }

    public void enterText(String value) {
        type(inputText, value);
    }

    public void enterNumber(String value) {
        type(inputNumber, value);
    }

    public void enterPassword(String value) {
        type(inputPassword, value);
    }

    public void enterDate(String value) {
        type(inputDate,value);
    }

    public String getOutputNumber() {
        return getText(outputNumber);
    }

    public String getInputText() {
        return getText(inputText);
    }

    public String getInputPassword() {
        return getText(inputPassword);
    }

    public String getInputDate() {
        return getText(inputDate);
    }

    public String getInputNumber() {
        return getText(inputNumber);
    }

    public String getOutputText() {
        return getText(outputText);
    }

    public String getOutputPassword() {
        return getText(outputPassword);
    }

    public String getOutputDate() {
        return getText(outputDate);
    }

    public boolean isOutputsBlockDisplayed() {
        return isDisplayed(outputNumber);
    }
}

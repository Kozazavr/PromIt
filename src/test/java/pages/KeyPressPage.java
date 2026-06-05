package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.KeysEnum;

public class KeyPressPage extends BasePage {
    public KeyPressPage(WebDriver driver) {
        super(driver);
    }

    private final By inputKeyPress = By.id("target");
    private final By textResult = By.id("result");

    public void pressKey(KeysEnum key) {
        pressKey(inputKeyPress, key);
    }

    public String getTextResult() {
        return getText(textResult);
    }
}

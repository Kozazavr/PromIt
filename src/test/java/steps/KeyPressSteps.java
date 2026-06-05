package steps;

import org.openqa.selenium.WebDriver;
import pages.KeyPressPage;
import utils.KeysEnum;

public class KeyPressSteps {

    private KeyPressPage keyPressPage;
    public KeyPressSteps(WebDriver driver) {
        this.keyPressPage = new KeyPressPage(driver);
    }

    public String pressKeyAndCheckResult(KeysEnum key) {
       keyPressPage.pressKey(key);
       return keyPressPage.getTextResult();
    }


}

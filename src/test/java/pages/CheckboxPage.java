package pages;

import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import utils.Checkboxes;

public class CheckboxPage extends BasePage {

    public CheckboxPage(WebDriver driver) {
        super(driver);
    }

    private final By checkboxFirst = By.id("checkbox1");
    private final By checkboxLabelFirst = By.cssSelector("[for='checkbox1']");
    private final By checkboxSecond = By.id("checkbox2");
    private final By checkboxLabelSecond = By.cssSelector("[for='checkbox2']");



    private By getCheckbox(Checkboxes checkbox) {
        return switch (checkbox) {
            case FIRST -> checkboxFirst;
            case SECOND -> checkboxSecond;
        };
    }

    private By getCheckboxLabel(Checkboxes checkbox) {
        return switch (checkbox) {
            case FIRST -> checkboxLabelFirst;
            case SECOND -> checkboxLabelSecond;
        };
    }
    public void clickCheckbox(Checkboxes checkbox) {
        click(getCheckbox(checkbox));
    }

    public void clickCheckboxLabel(Checkboxes checkbox) {
        click(getCheckboxLabel(checkbox));
    }

    public boolean isCheckboxChecked(Checkboxes checkbox) {
        return isSelected(getCheckbox(checkbox));
    }


}

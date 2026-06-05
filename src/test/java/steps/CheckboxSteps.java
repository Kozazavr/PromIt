package steps;

import org.openqa.selenium.WebDriver;
import pages.CheckboxPage;
import utils.Checkboxes;

import java.time.Duration;

public class CheckboxSteps {
    private CheckboxPage checkboxPage;
    public CheckboxSteps(WebDriver driver) {
        this.checkboxPage = new CheckboxPage(driver);
    }

    public boolean checkedCheckbox(Checkboxes checkbox) {
        checkboxPage.clickCheckbox(checkbox);
        return checkboxPage.isCheckboxChecked(checkbox);
    }

    public boolean checkedCheckboxLabel(Checkboxes checkbox) {
        checkboxPage.clickCheckboxLabel(checkbox);
        return checkboxPage.isCheckboxChecked(checkbox);
    }

    public boolean checkedCheckboxes(Checkboxes checkboxFirst, Checkboxes checkboxSecond) {
        return (checkedCheckbox(checkboxFirst) && checkedCheckbox(checkboxSecond));
    }
}

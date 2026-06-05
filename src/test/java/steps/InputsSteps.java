package steps;

import models.InputsDto;
import org.openqa.selenium.WebDriver;
import pages.InputsPage;

public class InputsSteps {
    private InputsPage inputsPage;
    public InputsSteps(WebDriver driver) {
        this.inputsPage = new InputsPage(driver);
    }

    public InputsDto fillInputsAndClickDisplay(String number, String text, String password, String date) {
        inputsPage.enterNumber(number);
        inputsPage.enterText(text);
        inputsPage.enterPassword(password);
        inputsPage.enterDate(date);
        inputsPage.clickDisplayInputs();
        return collectOutputValues();
    }



    public void clearInputs() {
        inputsPage.clickClearInputs();
    }

    public boolean isVisibleOutputBlock() {
       return inputsPage.isOutputsBlockDisplayed();
    }
    private InputsDto collectOutputValues() {
        return new InputsDto(
                inputsPage.getOutputNumber(),
                inputsPage.getOutputText(),
                inputsPage.getOutputPassword(),
                inputsPage.getOutputDate()
        );
    }

    public InputsDto collectInputValues() {
        return new InputsDto(
                inputsPage.getInputNumber(),
                inputsPage.getInputText(),
                inputsPage.getInputPassword(),
                inputsPage.getInputDate()
        );
    }
}

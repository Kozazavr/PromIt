package pages;


import base.BasePage;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class AutocompletePage extends BasePage {
    public AutocompletePage(WebDriver driver) {
        super(driver);
    }

    private final By countryInput = By.id("country");
    private final By buttonSubmitCountry = By.xpath("//*[text()='Submit']");
    private final By textResultCountry = By.id("result");
    private final By countryAutocompleteList = By.id("countryautocomplete-list");
    private final By choiceCanadaFromAutocompleteList = By.cssSelector("[value='Canada']"); //Ca

    public void enterCountry(String value) {
        type(countryInput, value); }

    public void clickbuttonSubmitCountry() {
        click(buttonSubmitCountry);
    }

    public String getTextResultCountry() {
        return getText(textResultCountry);
    }

    public boolean isCountryAutocompleteListDisplayed() {
        return isDisplayed(countryAutocompleteList);
    }

    public void clickCountryFromAutocompleteList() {
        click(choiceCanadaFromAutocompleteList);
    }
}

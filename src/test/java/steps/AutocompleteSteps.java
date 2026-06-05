package steps;

import org.openqa.selenium.WebDriver;
import pages.AutocompletePage;

public class AutocompleteSteps {
    private AutocompletePage autocompletePage;

    public  AutocompleteSteps(WebDriver driver) {
        this.autocompletePage = new AutocompletePage(driver);
    }

    public String searchCountry(String value) {
        autocompletePage.enterCountry(value);
        autocompletePage.clickbuttonSubmitCountry();
        return autocompletePage.getTextResultCountry();
    }

    public String choiceCountryFromSelect(String value) {
        autocompletePage.enterCountry(value);
        autocompletePage.isCountryAutocompleteListDisplayed();
        autocompletePage.clickCountryFromAutocompleteList();
        return autocompletePage.getTextResultCountry();
    }
}

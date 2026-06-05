package tests;

import base.BaseTest;
import dataProviders.LoginPageDataProvider;
import jdk.jfr.Description;
import models.InputsDto;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.InputsSteps;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;


public class InputsTests extends BaseTest {
    InputsSteps inputsSteps;

    @BeforeMethod
    public void openUrlPageLogin() {
        driver.navigate().to("https://practice.expandtesting.com/inputs");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button, .btn, [aria-label='close'], .close, .cookie-accept, .accept"))
            );
            closeBtn.click();
        } catch (Exception ignored) {}
        inputsSteps = new InputsSteps(driver);
    }

    @Test(dataProvider = "paramsFormProvider", dataProviderClass = LoginPageDataProvider.class)
    @Description("Заполнение формы валидными значениями - отображение введенных значений в блоке Output" )
    public void fillFormValidValuesTest(String number, String text, String password, String date) {
        InputsDto inputsDto = inputsSteps.fillInputsAndClickDisplay(number, text, password, date);

        DateTimeFormatter expectedFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter actualFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate expected = LocalDate.parse(inputsDto.getDate(), expectedFormat);
        LocalDate actual = LocalDate.parse(date, actualFormat);

        Assert.assertEquals(number, inputsDto.getNumber());
        Assert.assertEquals(text, inputsDto.getText());
        Assert.assertEquals(password, inputsDto.getPassword());
        Assert.assertEquals(actual, expected);
    }

    @Test(dataProvider = "paramsFormProvider", dataProviderClass = LoginPageDataProvider.class)
    @Description("Очистка всех полей кнопкой Clear Inputs" )
    public void clearFormInputsTest(String number, String text, String password, String date) {
        InputsDto inputsDto = inputsSteps.fillInputsAndClickDisplay(number, text, password, date);
        DateTimeFormatter expectedFormat = DateTimeFormatter.ofPattern("yyyy-MM-dd");
        DateTimeFormatter actualFormat = DateTimeFormatter.ofPattern("dd-MM-yyyy");

        LocalDate expected = LocalDate.parse(inputsDto.getDate(), expectedFormat);
        LocalDate actual = LocalDate.parse(date, actualFormat);

        Assert.assertEquals(number, inputsDto.getNumber());
        Assert.assertEquals(text, inputsDto.getText());
        Assert.assertEquals(password, inputsDto.getPassword());
        Assert.assertEquals(actual, expected);

        inputsSteps.clearInputs();
        InputsDto inputsDtoEmpty = inputsSteps.collectInputValues();

        Assert.assertFalse(inputsSteps.isVisibleOutputBlock());
        Assert.assertEquals("", inputsDtoEmpty.getNumber());
        Assert.assertEquals("", inputsDtoEmpty.getText());
        Assert.assertEquals("", inputsDtoEmpty.getPassword());
        Assert.assertEquals("", inputsDtoEmpty.getDate());

    }

    @Test(dataProvider = "invalidParamsFormProvider", dataProviderClass = LoginPageDataProvider.class)
    @Description("Заполнение формы неалидными значениями" )
    public void fillFormInValidValuesTest(String number, String text, String password, String date) {
        InputsDto inputsDto = inputsSteps.fillInputsAndClickDisplay(number, text, password, date);

        Assert.assertEquals("", inputsDto.getNumber());
        Assert.assertEquals(text, inputsDto.getText());
        Assert.assertEquals(password, inputsDto.getPassword());
        Assert.assertEquals("", inputsDto.getDate());
    }
}

package tests;

import base.BaseTest;
import dataProviders.ForgotPasswordDataProvider;
import jdk.jfr.Description;

import static org.openqa.selenium.Keys.ESCAPE;
import static utils.Constants.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import steps.ForgotPasswordSteps;

import java.time.Duration;
import java.time.LocalDate;
import java.time.format.DateTimeFormatter;

import static utils.Constants.MESSAGE_SUCCESS_CHANGE_PASSWORD;

public class ForgotPasswordTests extends BaseTest {

    ForgotPasswordSteps forgotPasswordSteps;

    @BeforeMethod
    public void openUrlPageLogin() {
        driver.manage().window().maximize();
        driver.navigate().to("https://practice.expandtesting.com/forgot-password");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button, .btn, [aria-label='close'], .close, .cookie-accept, .accept"))
            );
            closeBtn.click();
        } catch (Exception ignored) {}

        try {
            WebElement googlePopup = wait.until(ExpectedConditions.elementToBeClickable(
                    By.id("google-anno-sa")
            ));
            googlePopup.sendKeys(ESCAPE);
        } catch (Exception e) {}

        forgotPasswordSteps = new ForgotPasswordSteps(driver);
    }

    @Test(dataProvider = "validEmail", dataProviderClass = ForgotPasswordDataProvider.class)
    @Description("Заполнение поля email" )
    public void fillValidEmailTest(String email) {
        String actual = forgotPasswordSteps.typeValidEmail(email);
        Assert.assertTrue(actual.contains(MESSAGE_SUCCESS_CHANGE_PASSWORD));
    }

    @Test(dataProvider = "inVvalidEmail", dataProviderClass = ForgotPasswordDataProvider.class)
    @Description("Заполнение поля email" )
    public void fillInvalidEmailTest(String email) {
        String actual = forgotPasswordSteps.typeInvalidEmail(email);
        String actualUrl = driver.getCurrentUrl();
        Assert.assertEquals(FAIL_FORGOT_PASSWORD, actual);
        Assert.assertEquals(URL_FORGOT_PASSWORD, actualUrl);
    }



}

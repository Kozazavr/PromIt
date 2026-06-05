package tests;

import base.BaseTest;
import jdk.jfr.Description;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.*;
import steps.LoginSteps;

import java.time.Duration;

import static utils.Constants.*;

public class LoginTests extends BaseTest {

    LoginSteps loginSteps;

    @BeforeMethod
    public void openUrlPageLogin() {
        driver.navigate().to("https://practice.expandtesting.com/login");
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        try {
            WebElement closeBtn = wait.until(ExpectedConditions.elementToBeClickable(
                    By.cssSelector("button, .btn, [aria-label='close'], .close, .cookie-accept, .accept"))
            );
            closeBtn.click();
        } catch (Exception ignored) {}
        loginSteps = new LoginSteps(driver);
    }

    @Test
    @Description("Логин с валидными логином и паролем" )
    public void loginWithValidNameAndPasswordTest() {
        String actualResult = loginSteps.loginAs(LOGIN_VALID, PASSWORD);
        String actualUrl = driver.getCurrentUrl();
        boolean buttonDisplayed = loginSteps.buttonIsDisplayedSuccessLogin();
        Assert.assertEquals(SUCCESS_LOGIN_MESSAGE, actualResult);
        Assert.assertEquals(URL_SECURE_FOR_LOGIN, actualUrl);
        Assert.assertTrue(buttonDisplayed);
    }

    @Test
    @Description("Логин с невалидными логином и валидным паролем" )
    public void loginWithInValidNameAndValidPasswordTest() {
        String actualResult = loginSteps.loginAs(LOGIN_INVALID, PASSWORD);
        String actualUrl = driver.getCurrentUrl();
        boolean buttonDisplayed = loginSteps.buttonIsDisplayedSuccessLogin();
        Assert.assertEquals(FAILURE_USERNAME_MESSAGE, actualResult);
        Assert.assertEquals(URL_LOGIN, actualUrl);
        Assert.assertFalse(buttonDisplayed);
    }

    @Test
    @Description("Логин с валидными логином и невалидным паролем" )
    public void loginWithValidNameAndInvalidPasswordTest() {
        String actualResult = loginSteps.loginAs(LOGIN_VALID, PASSWORD_INVALID);
        String actualUrl = driver.getCurrentUrl();
        boolean buttonDisplayed = loginSteps.buttonIsDisplayedSuccessLogin();
        Assert.assertEquals(FAILURE_PASSWORD_MESSAGE, actualResult);
        Assert.assertEquals(URL_LOGIN, actualUrl);
        Assert.assertFalse(buttonDisplayed);
    }

    @Test
    @Description("Логин с пустыми полями логина и пароля" )
    public void loginWithEmptyNameAndPasswordTest() {
        String actualResult = loginSteps.loginAs("", "");
        String actualUrl = driver.getCurrentUrl();
        boolean buttonDisplayed = loginSteps.buttonIsDisplayedSuccessLogin();
        Assert.assertEquals(FAILURE_USERNAME_MESSAGE, actualResult);
        Assert.assertEquals(URL_LOGIN, actualUrl);
        Assert.assertFalse(buttonDisplayed);
    }
}

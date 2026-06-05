package base;

import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeSuite;

public class BaseTest {
    protected WebDriver driver;
    @BeforeSuite
    public void setup() {
        driver = WebDriverManager.chromedriver().create();
    }

    @AfterSuite
    public void tearDown() {
        driver.quit();
    }

}

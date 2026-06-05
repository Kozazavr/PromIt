package dataProviders;

import org.testng.annotations.DataProvider;

public class ForgotPasswordDataProvider {

    @DataProvider
    public Object[][] validEmail() {
        return new Object[][]{

                {"tester@mail.com"},
                {"test_3@mail.mu.com"},
                {"test.AP@mail.ru"},
                {"32435@mail.ru"}

        };
    }

    @DataProvider
    public Object[][] inVvalidEmail() {
        return new Object[][]{

                {"tester"},
                {"test_3mail.mu.com"},
                {"test.AP@"},
                {""}

        };
    }


}

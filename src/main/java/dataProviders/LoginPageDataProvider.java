package dataProviders;

import org.testng.annotations.DataProvider;

public class LoginPageDataProvider {
    @DataProvider
    public Object[][] paramsFormProvider() {
        return new Object[][]{

                {"123", "HelloWord!", "jhgbjHGGb!234", "12-12-2026"},
                {"", "", "", ""}
        };
    }

    @DataProvider
    public Object[][] invalidParamsFormProvider() {
        return new Object[][]{

                {"e", "HelloWord!", "jhgbjHGGb!234", "12"},
                {"1*!()", ",jb8971312Привет", "*)(_+_KJBKJ", "12"}
        };
    }
}

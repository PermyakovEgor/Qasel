package pages;

import com.codeborne.selenide.Condition;
import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selectors.shadowCss;
import static com.codeborne.selenide.Selenide.$;
import static com.codeborne.selenide.Selenide.open;

public class LoginPage extends BasePage{

    private final String EMAIL_LOCATOR = "[name=email]";
    private final String PASSWORD_LOCATOR = "[name=password]";

    public LoginPage openPage() {
        open("/login");
        $(shadowCss("#accept", "#usercentrics-cmp-ui")).click();
        return this;
    }

    public MainPage login(String email, String password) {
        $(EMAIL_LOCATOR).val(email);
        $(PASSWORD_LOCATOR).val(password);
        $(byText("Sign in")).click();
        return new MainPage();
    }
}

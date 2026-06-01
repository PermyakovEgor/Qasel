package tests;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.byText;
import static com.codeborne.selenide.Selenide.$;

public class LoginTest extends BaseTest {

    @DisplayName("Авторизация в TMS")
    @Test
    @Tag("smoke")
    public void checkCreateProject() {
        loginPage.openPage()
                .login(email, password);
        $(byText("Projects")).shouldBe(Condition.visible);
    }
}

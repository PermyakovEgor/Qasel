package tests;

import com.codeborne.selenide.Condition;
import org.junit.jupiter.api.DisplayName;
import org.junit.jupiter.api.Order;
import org.junit.jupiter.api.Tag;
import org.junit.jupiter.api.Test;

import static com.codeborne.selenide.Selectors.*;
import static com.codeborne.selenide.Selenide.*;


public class ProjectTest extends BaseTest{

    @DisplayName("Создание нового проекта")
    @Test
    @Tag("smoke")
    @Order(1)
    public void checkCreateNewProject() {
        loginPage.openPage()
                .login(email, password)
                .createNewProject("EgorTest", "123");
        $(byText("EgorTest")).shouldBe(Condition.visible);
    }

    @DisplayName("Удаление ранее созданного проекта")
    @Test
    @Tag("smoke")
    @Order(2)
    public void checkDeleteNewProject() {
        loginPage.openPage()
                .login(email, password)
                .deleteProject("EgorTest");
        $(byText("EgorTest")).shouldNotBe(Condition.visible);
    }
}

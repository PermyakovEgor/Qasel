package tests;

import io.qameta.allure.Description;
import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.openqa.selenium.chrome.ChromeOptions;
import com.codeborne.selenide.Configuration;
import pages.LoginPage;
import pages.MainPage;
import utils.PropertyReader;

import static com.codeborne.selenide.WebDriverRunner.getWebDriver;

public class BaseTest {

    protected String email = System.getProperty("email", PropertyReader.getProperty("user"));
    protected String password = System.getProperty("password", PropertyReader.getProperty("password"));
    LoginPage loginPage;
    MainPage mainPage;

    @Description("Настройка браузера")
    @BeforeEach
    public void setup() {
        Configuration.browser = "chrome";
        Configuration.timeout = 5000;
        Configuration.baseUrl = "https://app.qase.io";
        Configuration.clickViaJs = true;
        Configuration.headless = false;
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--start-maximized");
        Configuration.browserCapabilities = options;

        loginPage = new LoginPage();
        mainPage = new MainPage();
    }

    @Description("Завершение сессии")
    @AfterEach
    public void quit() {
        getWebDriver().quit();
    }
}
